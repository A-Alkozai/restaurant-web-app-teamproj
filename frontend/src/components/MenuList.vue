<script setup>
import { ref, computed } from 'vue';
import MenuItem from './MenuItem.vue';
const filters = ref({
  vegan: false,
  glutenFree: false
});

const menuItems = ref([
  { id: 1, name: "Margherita Pizza", description: "Classic pizza with fresh tomatoes and basil.", price: 12.99, isVegan: false, isGlutenFree: false, imageUrl: "https://placehold.co/300x300", nutritionInfo: { calories: 300, protein: 12, carbs: 40, fat: 10, allergens: "Dairy, Gluten" } },
  { id: 2, name: "Spaghetti Carbonara", description: "Pasta with creamy sauce and pancetta.", price: 14.99, isVegan: false, isGlutenFree: false, imageUrl: "https://placehold.co/300x300", nutritionInfo: { calories: 450, protein: 15, carbs: 55, fat: 18, allergens: "Eggs, Dairy, Gluten" } },
  { id: 3, name: "Caesar Salad", description: "Crispy romaine lettuce with Caesar dressing.", price: 9.99, isVegan: true, isGlutenFree: true, imageUrl: "https://placehold.co/300x300", nutritionInfo: { calories: 200, protein: 8, carbs: 10, fat: 15, allergens: "Eggs, Fish" } },
  { id: 4, name: "Grilled Salmon", description: "Salmon fillet with lemon butter sauce.", price: 18.99, isVegan: false, isGlutenFree: true, imageUrl: "https://placehold.co/300x300", nutritionInfo: { calories: 350, protein: 30, carbs: 5, fat: 20, allergens: "Fish, Dairy" } }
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
