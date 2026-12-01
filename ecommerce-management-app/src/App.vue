<script setup lang="ts">
import CreateProductForm from './components/CreateProductForm.vue'
import ProductCard from './components/ProductCard.vue'
</script>

<template>
  <div class="container">
    <ul>
      <li>
        <ProductCard />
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
