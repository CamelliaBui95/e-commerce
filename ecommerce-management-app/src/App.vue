<script setup lang="ts">
import { ref } from 'vue'
import CreateProductForm from './components/CreateProductForm.vue'
import ProductCard from './components/ProductCard.vue'
import { Category, type Product } from './types/product.ts'

const products = ref<Product[]>([
  {
    id: '550e8400-e29b-41d4-a716-446655440001',
    name: 'Classic Cotton T-Shirt',
    price: 24.99,
    stock: 45,
    category: Category.CLOTHING,
    created_at: '2026-11-20T09:00:00+01:00',
  },
  {
    id: '550e8400-e29b-41d4-a716-446655440002',
    name: 'Wireless Headphones',
    price: 89.99,
    stock: 12,
    category: Category.ELECTRONICS,
    created_at: '2026-11-21T10:30:00+01:00',
  },
  {
    id: '550e8400-e29b-41d4-a716-446655440003',
    name: 'Woodland Bear Stacking Toy',
    price: 19.99,
    stock: 28,
    category: Category.TOYS,
    created_at: '2026-11-22T14:15:00+01:00',
  },
  {
    id: '550e8400-e29b-41d4-a716-446655440004',
    name: 'Speckled Ceramic Mug',
    price: 12.5,
    stock: 60,
    category: Category.HOME,
    created_at: '2026-11-23T08:45:00+01:00',
  },
  {
    id: '550e8400-e29b-41d4-a716-446655440005',
    name: 'Minimalist Leather Backpack',
    price: 74.9,
    stock: 8,
    category: Category.ACCESSORIES,
    created_at: '2026-11-24T11:00:00+01:00',
  },
  {
    id: '550e8400-e29b-41d4-a716-446655440006',
    name: 'Linen Summer Shirt',
    price: 39.99,
    stock: 0,
    category: Category.CLOTHING,
    created_at: '2026-11-25T16:20:00+01:00',
  },
  {
    id: '550e8400-e29b-41d4-a716-446655440007',
    name: 'Portable Bluetooth Speaker',
    price: 49.99,
    stock: 17,
    category: Category.ELECTRONICS,
    created_at: '2026-11-26T13:10:00+01:00',
  },
  {
    id: '550e8400-e29b-41d4-a716-446655440008',
    name: 'Sandalwood and Vanilla Candle',
    price: 18,
    stock: 35,
    category: Category.HOME,
    created_at: '2026-11-27T09:40:00+01:00',
  },
  {
    id: '550e8400-e29b-41d4-a716-446655440009',
    name: 'Wooden Animal Puzzle',
    price: 16.5,
    stock: 3,
    category: Category.TOYS,
    created_at: '2026-11-28T15:00:00+01:00',
  },
  {
    id: '550e8400-e29b-41d4-a716-446655440010',
    name: 'Recycled Paper Notebook',
    price: 7.99,
    stock: 100,
    category: Category.OTHER,
    created_at: '2026-11-29T10:25:00+01:00',
  },
])
</script>

<template>
  <div class="container">
    <ul>
      <li v-for="product in products" :key="product.id">
        <ProductCard :product="product" />
      </li>
    </ul>
    <CreateProductForm />
  </div>
</template>

<style scoped>
.container {
  max-height: 100vh;
  width: 100%;
  overflow-y: auto;
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

li {
  list-style: none;
}
</style>
