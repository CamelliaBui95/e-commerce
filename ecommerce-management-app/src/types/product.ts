export enum Category {
  CLOTHING = 'CLOTHING',
  ELECTRONICS = 'ELECTRONICS',
  TOYS = 'TOYS',
  HOME = 'HOME',
  ACCESSORIES = 'ACCESSORIES',
  OTHER = 'OTHER',
  ALL = 'ALL',
}

export interface Product {
  id: string
  name: string | null
  stock: number | null
  price: number | null
  category: Category
  image_name?: string
  created_at?: string
}

export interface ProductSearchQuery {
  pageNumber?: number
  pageSize?: number
  name?: string
  category?: Category | null
}

export interface CreateProductReq {
  name: string
  stock: number
  price: number
  category: Category
}

export interface ProductSearchRes {
  content: Product[]
}
