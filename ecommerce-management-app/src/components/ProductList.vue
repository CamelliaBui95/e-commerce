<script lang="ts" setup>
import type { Product } from '@/types/product'
import ProductCard from './ProductCard.vue'

defineProps<{
  products: Product[]
}>()
</script>
<template>
  <div class="product-list">
    <ul>
      <li v-for="product in products" :key="product.id">
        <ProductCard :product="product" />
      </li>
    </ul>
  </div>
</template>

<style scoped>
.product-list {
  display: grid;
  grid-template-rows: auto minmax(0, 1fr);
  min-height: 50%;
  max-height: 50%;
}

h2 {
  margin: 0 0 0.2rem 0;
}

ul {
  display: grid;
  grid-template-columns: auto auto;
  gap: 0.2rem;
  padding: 0;
  margin: 0;
  overflow: auto;
}
li {
  list-style: none;
}
</style>
