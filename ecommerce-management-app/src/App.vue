<script setup lang="ts">
import CreateProductForm from './components/CreateProductForm.vue'
</script>

<template>
  <CreateProductForm />
</template>

<style scoped>
body {
  margin: 0 auto;
}
.container {
  max-height: 100vh;
  overflow-y: auto;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}
</style>
