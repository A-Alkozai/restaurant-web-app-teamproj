<script setup>
import MenuList from '@/components/MenuList.vue';
import CallWaiterButton from '@/components/CallWaiterButton.vue';
import LocationSelector from '@/components/LocationSelector.vue';
import { ref, onMounted } from 'vue';

const tableNumber = ref('');
const showTableInput = ref(true);
const showLocationSelector = ref(false);
const locations = ref([
  { id: 1, name: 'Egham', address: '10, Egham High Street' },
  { id: 2, name: 'Windsor', address: '10, Windsor High Street' },
  { id: 3, name: 'Richmond', address: '10, Richmond High Street' }
]);
const selectedLocation = ref(null);

const handleTableNumberSubmit = () => {
  if (tableNumber.value) {
    showTableInput.value = false;
  }
};

const handleLocationSelected = (location) => {
  selectedLocation.value = location;
  showLocationSelector.value = false;
};

onMounted(() => {
  const savedLocation = localStorage.getItem('selectedLocation');
  if (savedLocation) {
    selectedLocation.value = JSON.parse(savedLocation);
  } else {
    showLocationSelector.value = true;
  }
});
</script>

<template>
  <div class="menu-view">
    <LocationSelector 
      v-if="showLocationSelector" 
      :locations="locations" 
      @locationSelected="handleLocationSelected"
    />
    
    <div v-else>
      <div class="location-display" v-if="selectedLocation">
        <p>Location: {{ selectedLocation.name }}</p>
      </div>
      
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

.location-display {
  text-align: center;
  margin-bottom: 1rem;
  font-weight: 500;
  color: var(--secondary);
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
  border: 1px solid black;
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