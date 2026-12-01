<script setup lang="ts">
import { ref, watch } from 'vue'
import CreateProductForm from './components/CreateProductForm.vue'
import { Category, type ProductSearchQuery, type Product } from './types/product.ts'
import ProductList from './components/ProductList.vue'
import { searchProducts } from './api/inventoryApi.ts'

const categories: Category[] = [
  Category.ACCESSORIES,
  Category.CLOTHING,
  Category.ELECTRONICS,
  Category.HOME,
  Category.TOYS,
  Category.OTHER,
  Category.ALL,
]

const products = ref<Product[]>([])

const query = ref<ProductSearchQuery>({
  name: '',
  category: Category.ALL,
})

const error = ref<string>('')

watch(
  query,
  (newQuery) => {
    const searchQuery: ProductSearchQuery = {
      ...newQuery,
      category: newQuery.category === Category.ALL ? null : newQuery.category,
    }
    const search = async () => {
      try {
        const rs = await searchProducts(searchQuery)
        products.value = rs.content
      } catch (err) {
        error.value = err instanceof Error ? err.message : 'Unable to load products'
      }
    }

    search()
  },
  { deep: true, immediate: true },
)
</script>

<template>
  <div class="search-bar"></div>
  <div class="container">
    <div>
      <!-- TODO: add pagination and extract search bar into a component -->
      <fieldset>
        <div>
          <label for="search">Search</label>
          <input
            type="search"
            id="search"
            v-model="query.name"
            placeholder="Enter a product name"
          />
        </div>
        <div>
          <label for="search-category">Category</label>
          <select id="search-category" v-model="query.category">
            <option v-for="cat in categories" :key="cat" :value="cat">
              {{ cat }}
            </option>
          </select>
        </div>
      </fieldset>
      <ProductList :products="products" />
    </div>
    <CreateProductForm />
  </div>
</template>

<style scoped>
.container {
  min-height: 100vh;
  max-height: 100vh;
  width: 100%;
  overflow-y: auto;
  display: grid;
  grid-template-columns: auto auto;
  align-items: center;
  justify-content: center;
}

label {
  margin-right: 0.5rem;
}

fieldset {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr;
}
</style>
