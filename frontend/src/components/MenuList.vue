<script setup>
import { ref, computed } from 'vue';
import MenuItem from './MenuItem.vue';

const filters = ref({
  vegan: false,
  glutenFree: false
});

const menuItems = ref([]);

const fetchData = async () => {
  try {
    const response = await fetch("http://localhost:2800/api/getMenu");
    const data = await response.json();
    menuItems.value = data;
  } catch (error) {
    console.error("Error fetching menu:", error);
  }
}

fetchData();

const filteredMenu = computed(() => {
  return menuItems.value.filter(item => {
    if (filters.value.vegan && !item.isVegan) return false;
    if (filters.value.glutenFree && !item.isGlutenFree) return false;
    return true;
  });
});
</script>

<template>
  <div class="menu-container">
    <h1 class="menu-title">Our Menu</h1>
    
    <div class="filter-container">
      <label class="filter-toggle">
        <input type="checkbox" v-model="filters.vegan">
        <span class="toggle-slider"></span>
        <span class="toggle-label">Vegan</span>
      </label>
      
      <label class="filter-toggle">
        <input type="checkbox" v-model="filters.glutenFree">
        <span class="toggle-slider"></span>
        <span class="toggle-label">Gluten Free</span>
      </label>
    </div>

    <div class="card-container">
      <MenuItem 
        v-for="item in filteredMenu" 
        :key="item.id"
        :id="item.id"
        :name="item.name"
        :description="item.description"
        :price="item.price"
        :is-vegan="item.isVegan"
        :is-gluten-free="item.isGlutenFree"
        :image-url="item.imageUrl"
        :calories="item.calories"
        :protein="item.protein"
        :carbs="item.carbs"
        :fat="item.fat"
        :allergens="item.allergies"
        :category="item.category"
      />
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