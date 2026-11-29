package camellia.ecommerce.inventory_service.dtos;

import camellia.ecommerce.inventory_service.enums.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateProductReq(@NotBlank String name, @NotNull @PositiveOrZero Long stock,
        @NotNull @PositiveOrZero Double price, @NotNull Category category) {

}
