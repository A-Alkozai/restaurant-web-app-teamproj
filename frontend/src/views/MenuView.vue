<script setup>
import MenuList from '@/components/MenuList.vue';
import { ref } from 'vue';

let isWaiterCalled = ref(false)

let callWaiter = () => {
  isWaiterCalled.value = true
  setTimeout(() => {
    isWaiterCalled.value = false
  }, 5000)
}
</script>

<template>
  <h1>Menu</h1>
  <div>
    <button @click="callWaiter">Call Waiter</button>
    <p v-if="isWaiterCalled">Waiter is on the way!</p>
  </div>
  <MenuList />
</template>

<style scoped></style>
