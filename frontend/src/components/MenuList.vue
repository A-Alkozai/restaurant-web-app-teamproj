<script setup>
import { ref, computed, onMounted } from 'vue';
import MenuItem from './MenuItem.vue';
import axios from 'axios';

const menuItems = ref([]);
const dietary = ref([]);
const filters = ref([]);
const categories = ref([]);
const openSections = ref([]);
const apiUrl = 'http://localhost:2800/api/menu';

const fetchMenuItems = async () => {
    try {
        const response = await axios.get(apiUrl);
        menuItems.value = response.data;
    } catch (error) {
        console.error('Error fetching menu items:', error);
    }
};

const fetchDietaryPreferences = async () => {
  try {
        const response = await axios.get(apiUrl + '/dietary');
        dietary.value = response.data;
    } catch (error) {
        console.error('Error fetching dietary preferences:', error);
    }
}

const fetchCategories = async () => {
  try {
    const response = await axios.get(apiUrl + "/categories");
    categories.value = response.data;
  } catch (error) {
    console.log("Error fetching categories:", error);
  }  
};

const toggleSection = (category) => {
  if (openSections.value.includes(category)) {
    openSections.value = openSections.value.filter(c => c !== category);
  } else {
    openSections.value.push(category);
  }
}

const filteredMenu = computed(() => {
  if(filters.value.length === 0) {
    return menuItems.value;
  }
  return menuItems.value.filter(item =>
    filters.value.every(filter => item.dietary.includes(filter))
  )
});

const groupedMenu = computed(() => {
  return filteredMenu.value.reduce((groups, item) => {
    if (!groups[item.category]) {
      groups[item.category] = [];
    }
    groups[item.category].push(item)
    return groups;
  }, {});
});

onMounted(() => {
  fetchMenuItems();
  fetchDietaryPreferences();
  fetchCategories();
});
</script>

<template>
  <div class="menu-container">
    <h1 class="menu-title">Our Menu</h1>
    <div  class="filter-container">
      <div v-for="preference in dietary" :key="preference">
        <input
          type="checkbox"
          :value="preference"
          v-model="filters"
        />
        <label>{{ preference }}</label>
      </div>
    </div>

    <div v-for="(items, category) in groupedMenu" :key="category">
      <h1 class="menu-title" @click="toggleSection(category)">
        {{ openSections.includes(category) ? category+ ' ▴' : category + ' ▾' }}
      </h1>
      <div class="card-container" v-show="openSections.includes(category)">
        <MenuItem 
          v-for="item in items" 
          :key="item.name"
          :id="item.id"
          :name="item.name"
          :description="item.description"
          :price="item.price"
          :image-url="item.imageUrl"
          :calories="item.calories"
          :protein="item.protein"
          :carbs="item.carbs"
          :fat="item.fat"
          :allergens="item.allergies"
          :dietary="item.dietary"
          :category="item.category"
        />
      </div>
    </div>
  </div>
</template>

<style scoped>
.menu-container {
  padding: 2rem 0;
}

.menu-title {
  text-align: center;
  margin-bottom: 2rem;
  color: var(--primary);
}

.filter-container {
  display: flex;
  gap: 1.5rem;
  justify-content: center;
  margin-bottom: 2rem;
}

.card-container {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 2rem;
  padding: 0 2rem;
  max-width: 1200px;
  margin: 0 auto;
}
</style>