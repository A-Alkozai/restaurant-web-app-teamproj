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
    nutritionInfo: { calories: 550, protein: 35, carbs: 60, fat: 20 },
    allergens: "Soy, may contain Gluten"
  },
  { 
    id: 2,
    name: "Enchiladas Verdes",
    description: "Three corn tortillas rolled with shredded chicken, covered in green tomatillo sauce, melted cheese, and sour cream. Served with rice and beans.",
    price: 14.99,
    isVegan: false,
    isGlutenFree: false,
    imageUrl: "https://placehold.co/300x300",
    nutritionInfo: { calories: 700, protein: 40, carbs: 75, fat: 30 },
    allergens: "Dairy, may contain Gluten"
  },
  { 
    id: 3,
    name: "Chilles Rellenos",
    description: "Poblano peppers stuffed with cheese, battered, and fried. Served with tomato sauce, rice, and beans.",
    price: 15.99,
    isVegan: true,
    isGlutenFree: false,
    imageUrl: "https://placehold.co/300x300",
    nutritionInfo: { calories: 650, protein: 25, carbs: 50, fat: 35 },
    allergens: "Dairy, Eggs, Gluten"
  },
  { 
    id: 4,
    name: "Carne Asada",
    description: "Grilled marinated steak, served with guacamole, rice, beans, and warm tortillas.",
    price: 18.99,
    isVegan: false,
    isGlutenFree: true,
    imageUrl: "https://placehold.co/300x300",
    nutritionInfo: { calories: 800, protein: 50, carbs: 70, fat: 40 },
    allergens: "Soy"
  },
  { 
    id: 5,
    name: "Tamales",
    description: "Two steamed corn masa tamales filled with chicken or pork, wrapped in corn husks. Served with salsa.",
    price: 10.99,
    isVegan: false,
    isGlutenFree: true,
    imageUrl: "https://placehold.co/300x300",
    nutritionInfo: { calories: 500, protein: 20, carbs: 60, fat: 15 },
    allergens: "Soy"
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
  <h1>Menu List</h1>
  <div class="filters">
    <label>
      <input type="checkbox" v-model="filters.vegan">
      Vegan
    </label>
    <label>
      <input type="checkbox" v-model="filters.glutenFree">
      Gluten-Free
    </label>
  </div>
  <div class="cardContainer">
    <MenuItem v-for="item in filteredMenu" :id="item.id" :name="item.name" :description="item.description"
      :price="item.price" :is-vegan="item.isVegan" :is-gluten-free="item.isGlutenFree" :image-url="item.imageUrl"
      :nutrition-info="item.nutritionInfo" />

  </div>
</template>

<style scoped>
.cardContainer {
  display: flex;
  flex-direction: row;
  flex-wrap: wrap;
}
</style>
