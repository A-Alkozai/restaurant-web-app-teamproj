<script setup>
import MenuList from '@/components/MenuList.vue';
import { ref } from 'vue';

let isWaiterCalled = ref(false);

let callWaiter = () => {
  isWaiterCalled.value = true;
  setTimeout(() => {
    isWaiterCalled.value = false;
  }, 5000);
};
</script>

<template>
  <div class="menu-view">
    <div class="waiter-section">
      <button @click="callWaiter" class="btn btn-waiter">
       Call Waiter
      </button>
      <p v-if="isWaiterCalled" class="waiter-message">
        Waiter is on the way!
      </p>
    </div>
    <MenuList />
  </div>
</template>

<style scoped>
.menu-view {
  padding: 2rem 0;
}

.waiter-section {
  text-align: center;
  margin-bottom: 2rem;
}

.btn-waiter {
  background-color: var(--accent);
  padding: 0.75rem 1.5rem;
  font-size: 1.1rem;
}

.btn-waiter:hover {
  background-color: #ff6b35;
}

.waiter-message {
  margin-top: 0.5rem;
  color: var(--secondary);
  font-weight: 500;
}
</style>