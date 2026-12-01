<script setup lang="ts">
import { ref, onUnmounted } from 'vue'
import { createProduct } from '../api/inventoryApi'
import { Category, type CreateProductReq } from '../types/product'

const categories: Category[] = [
  Category.ACCESSORIES,
  Category.CLOTHING,
  Category.ELECTRONICS,
  Category.HOME,
  Category.TOYS,
  Category.OTHER,
]

const name = ref<string>('')
const stock = ref<number>(0)
const price = ref<number>(0)
const category = ref<Category>(Category.OTHER)

const imageFile = ref<File | null>(null)
const imageUrl = ref<string>('')
const imageInput = ref<HTMLInputElement | null>(null)

const isSubmitting = ref(false)
const error = ref<string>('')
const success = ref<string>('')

function clearPreview() {
  if (imageUrl.value) {
    URL.revokeObjectURL(imageUrl.value)
    imageUrl.value = ''
  }
}

function removeImage() {
  clearPreview()
  imageFile.value = null
  if (imageInput.value) {
    imageInput.value.value = ''
  }
}

function selectImage(e: Event) {
  const input = e.target as HTMLInputElement
  const file = input.files?.[0]

  if (!file) return

  error.value = ''
  success.value = ''

  if (!file.type.startsWith('image/')) {
    removeImage()
    error.value = 'Please select an image.'
    return
  }
  clearPreview()
  imageFile.value = file
  imageUrl.value = URL.createObjectURL(file)
}

async function handleSubmit() {
  if (isSubmitting.value) return

  error.value = ''
  success.value = ''

  if (
    typeof stock.value !== 'number' ||
    !Number.isInteger(stock.value) ||
    stock.value < 0 ||
    typeof price.value !== 'number' ||
    price.value < 0
  ) {
    error.value = 'Enter a non-negative price and a whole-number stock.'
    return
  }

  isSubmitting.value = true

  try {
    const createProductReq: CreateProductReq = {
      name: name.value.trim(),
      stock: stock.value,
      price: price.value,
      category: category.value,
    }
    await createProduct(createProductReq, imageFile.value as File)

    resetProductFields()
    removeImage()
  } catch (err) {
    error.value = err instanceof Error ? err.message : 'Something went wrong.'
  } finally {
    isSubmitting.value = false
  }
}

function resetProductFields() {
  success.value = 'Product created!'
  name.value = ''
  stock.value = 0
  price.value = 0
  category.value = Category.OTHER
}

onUnmounted(clearPreview)
</script>
<template>
  <div>
    <h2>Create a product</h2>
    <form @submit.prevent="handleSubmit">
      <fieldset :disabled="isSubmitting">
        <label for="product-name">Name</label>
        <input id="product-name" v-model.trim="name" required />

        <label for="product-stock">Stock</label>
        <input id="product-stock" v-model.number="stock" type="number" min="0" step="1" required />

        <label for="product-price">Price</label>
        <input
          id="product-price"
          v-model.number="price"
          type="number"
          min="0"
          step="0.01"
          required
        />

        <label for="product-category">Category</label>
        <select id="product-category" v-model="category">
          <option v-for="cat in categories" :key="cat" :value="cat">
            {{ cat }}
          </option>
        </select>

        <label for="product-image">Image</label>
        <input
          id="product-image"
          ref="imageInput"
          type="file"
          accept="image/*"
          required
          @change="selectImage"
        />

        <img v-if="imageUrl" :src="imageUrl" alt="Product preview" />

        <button v-if="imageUrl" type="button" @click="removeImage">Remove image</button>

        <button type="submit">
          {{ isSubmitting ? 'Creating…' : 'Create product' }}
        </button>
      </fieldset>

      <p v-if="error" role="alert">{{ error }}</p>
      <p v-if="success" role="status">{{ success }}</p>
    </form>
  </div>
</template>

<style scoped>
div {
  max-height: 50%;
}

h2 {
  margin: 0 0 0.2rem 0;
}

fieldset {
  display: grid;
  gap: 12px;
  min-width: 400px;
  max-width: 800px;
}

img {
  max-width: 100%;
  max-height: 240px;
  object-fit: contain;
}
</style>
