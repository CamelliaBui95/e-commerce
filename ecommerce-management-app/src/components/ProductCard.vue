<script lang="ts" setup>
import type { Product } from '@/types/product'

defineProps<{
  product: Product
}>()
</script>
<template>
  <div class="product-card">
    <img />
    <div class="product-description">
      <h3>{{ product.name }}</h3>
      <p>Price: {{ product.price }} euros</p>
      <p>Stock: {{ product.stock }}</p>
      <p>Category: {{ product.category }}</p>
      <p>Created at: {{ product.created_at }}</p>
    </div>
  </div>
</template>

<style scoped>
img {
  width: 100px;
  height: 100px;
  background-color: rgb(189, 188, 188);
}

.product-card {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 1rem;
  padding: 1rem;
  border: 2px solid rgb(163, 161, 161);
  border-radius: 0.5rem;
}

.product-card p {
  margin: 0;
}

.product-card h3 {
  margin: 0.2rem 0;
}
</style>
