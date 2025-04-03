<script setup>
import { ref, onMounted } from 'vue';

const props = defineProps({
  locations: {
    type: Array,
    required: true
  }
});

const emit = defineEmits(['locationSelected']);
const selectedLocation = ref(null);

const selectLocation = (location) => {
  selectedLocation.value = location;
  localStorage.setItem('selectedLocation', JSON.stringify(location));
  emit('locationSelected', location);
};

onMounted(() => {
  const savedLocation = localStorage.getItem('selectedLocation');
  if (savedLocation) {
    selectedLocation.value = JSON.parse(savedLocation);
    emit('locationSelected', selectedLocation.value);
  }
});
</script>

<template>
  <div class="location-selector">
    <h2>Select Your Location</h2>
    <p>Please select the restaurant location you want to order from:</p>
    
    <div class="locations-grid">
      <div 
        v-for="location in locations" 
        :key="location.id"
        class="location-card"
        :class="{ 'selected': selectedLocation && selectedLocation.id === location.id }"
        @click="selectLocation(location)"
      >
        <h3>{{ location.name }}</h3>
        <p>{{ location.address }}</p>
        <p v-if="location.openingHours">{{ location.openingHours }}</p>
      </div>
    </div>
  </div>
</template>

<style scoped>
.location-selector {
  max-width: 800px;
  margin: 0 auto;
  padding: 2rem;
  text-align: center;
}

h2 {
  margin-bottom: 1rem;
  color: var(--primary);
}

.locations-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 1.5rem;
  margin-top: 2rem;
}

.location-card {
  background-color: white;
  border-radius: var(--border-radius);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  padding: 1.5rem;
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}

.location-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.location-card.selected {
  border: 2px solid var(--primary);
  background-color: rgba(var(--primary-rgb), 0.05);
}

.location-card h3 {
  margin-bottom: 0.5rem;
}

.location-card p {
  color: #666;
  font-size: 0.9rem;
}
</style> 