package camellia.ecommerce.inventory_service.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import camellia.ecommerce.inventory_service.dtos.CreateProductReq;
import camellia.ecommerce.inventory_service.dtos.ProductDto;
import camellia.ecommerce.inventory_service.dtos.ProductImageMetadata;
import camellia.ecommerce.inventory_service.dtos.ProductSearchQuery;
import camellia.ecommerce.inventory_service.entities.Product;
import camellia.ecommerce.inventory_service.mappers.ProductMapper;
import camellia.ecommerce.inventory_service.services.ProductService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    private final ProductMapper mapper;

    @GetMapping("search")
    public ResponseEntity<Page<ProductDto>> search(@Valid @ModelAttribute ProductSearchQuery query) {

        Page<ProductDto> products = productService.search(query).map(product -> mapper.toDto(product));

        return ResponseEntity.ok(products);
    }

    @GetMapping
    public ResponseEntity<ProductDto> findProduct(@RequestParam(name = "id") UUID publicId) {
        Product foundProduct = productService.findByPublicId(publicId);

        return ResponseEntity.ok(mapper.toDto(foundProduct));
    }

    // @PostMapping
    // public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto
    // productDto) {
    // Product newProduct = productService.create(productDto);

    // return ResponseEntity.ok(mapper.toDto(newProduct));
    // }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ProductDto> create(
            @Parameter(content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = CreateProductReq.class))) @RequestPart("product") CreateProductReq req,
            @RequestPart("image") MultipartFile image) {

        Product product;
        try {
            product = productService.create(req, image);
            return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDto(product));
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Cannot create product.");
        }

    }

}
