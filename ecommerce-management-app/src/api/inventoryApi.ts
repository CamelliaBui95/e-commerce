import type {
  CreateProductReq,
  Product,
  ProductSearchQuery,
  ProductSearchRes,
} from '@/types/product'

const API_BASE_URL = import.meta.env.VITE_INVENTORY_API_BASE_URL

const PRODUCTS_PATH = '/products'

export async function searchProducts(
  query: ProductSearchQuery = {
    pageNumber: 0,
    pageSize: 10,
  },
): Promise<ProductSearchRes> {
  const params = new URLSearchParams()

  for (const [key, value] of Object.entries(query)) {
    if (value !== undefined && value !== null && value !== '') {
      params.set(key, String(value))
    }
  }

  const queryString = params.toString()
  const url = `${API_BASE_URL}${PRODUCTS_PATH}/search?${queryString && queryString}`

  const res = await fetch(url)

  if (!res.ok) {
    throw new Error(`Unable to search products. Status code is ${res.status}`)
  }

  return res.json()
}

export async function createProduct(product: CreateProductReq, image: File): Promise<Product> {
  const body = new FormData()

  body.append('product', new Blob([JSON.stringify(product)], { type: 'application/json' }))
  body.append('image', image)

  const res = await fetch(`${API_BASE_URL}${PRODUCTS_PATH}`, { method: 'POST', body })

  if (!res.ok) {
    throw new Error(`Cannot create new product (${res.status})`)
  }
  return res.json()
}
