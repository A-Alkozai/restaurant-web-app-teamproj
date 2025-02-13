<script setup>
import { ref, computed } from 'vue';
import MenuItem from './MenuItem.vue';

const filters = ref({
  vegan: false,
  glutenFree: false
});

const menuItems = ref([
  { 
    id: 1,
    name: "Tacos al Pastor",
    description: "Three corn tortillas filled with marinated pork, pineapple, onions, and cilantro. Served with salsa.",
    price: 12.99,
    isVegan: false,
    isGlutenFree: false,
    imageUrl: "https://placehold.co/300x300",
    nutritionInfo: { calories: 550, protein: 35, carbs: 60, fat: 20, allergens: "Soy, may contain Gluten" }
  },
  { 
    id: 2,
    name: "Enchiladas Verdes",
    description: "Three corn tortillas rolled with shredded chicken, covered in green tomatillo sauce, melted cheese, and sour cream. Served with rice and beans.",
    price: 14.99,
    isVegan: false,
    isGlutenFree: false,
    imageUrl: "https://placehold.co/300x300",
    nutritionInfo: { calories: 700, protein: 40, carbs: 75, fat: 30, allergens: "Dairy, may contain Gluten" }
  },
  { 
    id: 3,
    name: "Chilles Rellenos",
    description: "Poblano peppers stuffed with cheese, battered, and fried. Served with tomato sauce, rice, and beans.",
    price: 15.99,
    isVegan: true,
    isGlutenFree: false,
    imageUrl: "https://placehold.co/300x300",
    nutritionInfo: { calories: 650, protein: 25, carbs: 50, fat: 35, allergens: "Dairy, Eggs, Gluten" }
  },
  { 
    id: 4,
    name: "Carne Asada",
    description: "Grilled marinated steak, served with guacamole, rice, beans, and warm tortillas.",
    price: 18.99,
    isVegan: false,
    isGlutenFree: true,
    imageUrl: "https://placehold.co/300x300",
    nutritionInfo: { calories: 800, protein: 50, carbs: 70, fat: 40, allergens: "Soy" }
  },
  { 
    id: 5,
    name: "Tamales",
    description: "Two steamed corn masa tamales filled with chicken or pork, wrapped in corn husks. Served with salsa.",
    price: 10.99,
    isVegan: false,
    isGlutenFree: true,
    imageUrl: "https://placehold.co/300x300",
    nutritionInfo: { calories: 500, protein: 20, carbs: 60, fat: 15, allergens: "Soy" }
  }
]);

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
        :nutrition-info="item.nutritionInfo"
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