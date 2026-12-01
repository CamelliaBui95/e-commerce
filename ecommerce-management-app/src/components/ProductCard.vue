<script lang="ts" setup></script>
<template>
  <div class="product-card">
    <img />
    <div class="product-description">
      <h3>Product Name</h3>
      <p>Price: 29.99 euros</p>
      <p>Stock: 20</p>
      <p>Category: Toy</p>
      <p>Created at: 01/12/2026</p>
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
