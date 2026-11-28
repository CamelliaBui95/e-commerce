<script setup lang="ts">
import { onUnmounted, ref } from 'vue'

const imageUrl = ref<string>('')

const clearPreview = () => {
  if (imageUrl.value) {
    URL.revokeObjectURL(imageUrl.value)
    imageUrl.value = ''
  }
}

const selectImage = (event: Event) => {
  const input = event.target as HTMLInputElement
  const file = input.files?.[0]

  clearPreview()

  if (file && file.type.startsWith('image/')) {
    imageUrl.value = URL.createObjectURL(file)
  }
}

onUnmounted(clearPreview)
</script>

<template>
  <header>
    <div class="wrapper"></div>
  </header>

  <div class="container">
    <img v-if="imageUrl" :src="imageUrl" alt="Selected image preview" />
    <form @submit.prevent>
      <label for="image">Select an image: </label>
      <input type="file" accept="image/*" @change="selectImage" id="image" />
    </form>
    <button @click="clearPreview" v-if="imageUrl">Remove Image</button>
  </div>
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
