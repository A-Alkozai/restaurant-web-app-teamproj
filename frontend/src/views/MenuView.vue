<script setup>
import MenuList from '@/components/MenuList.vue';
import CallWaiterButton from '@/components/CallWaiterButton.vue';
import { ref } from 'vue';

const tableNumber = ref('');
const showTableInput = ref(true);

const handleTableNumberSubmit = () => {
  if (tableNumber.value) {
    showTableInput.value = false;
  }
};
</script>

<template>
  <div class="menu-view">
    <div class="waiter-section">
      <div v-if="showTableInput" class="table-input-container">
        <input 
          type="number" 
          v-model="tableNumber" 
          placeholder="Enter Table Number"
          min="1"
          class="table-input"
        />
        <button 
          @click="handleTableNumberSubmit"
          :disabled="!tableNumber"
          class="btn btn-primary"
        >
          Confirm Table
        </button>
      </div>
      <div v-else>
        <p class="table-display">Table {{ tableNumber }}</p>
        <CallWaiterButton :tableNumber="parseInt(tableNumber)" />
      </div>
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

.table-input-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 1rem;
  margin-bottom: 1rem;
}

.table-input {
  padding: 0.5rem;
  border: 1px solid var(--border-color);
  border-radius: 4px;
  width: 200px;
  font-size: 1rem;
}

.table-display {
  font-size: 1.1rem;
  font-weight: 500;
  margin-bottom: 1rem;
  color: var(--secondary);
}

.btn {
  background-color: var(--accent);
  padding: 0.75rem 1.5rem;
  font-size: 1.1rem;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn:hover {
  background-color: #ff6b35;
}

.btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}
</style>