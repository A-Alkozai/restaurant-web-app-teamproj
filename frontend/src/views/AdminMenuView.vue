<script setup>
import { onMounted, ref } from 'vue';
import axios from 'axios';

const menuItems = ref([]);
const apiUrl = 'http://localhost:2800/api/getMenu';

const fetchMenuItems = async () => {
    try {
        const response = await axios.get(apiUrl);
        menuItems.value = response.data;
    } catch (error) {
        console.error('Error fetching menu items:', error);
    }
};

onMounted(fetchMenuItems);
</script>

<template>
  <h2>Menu</h2>
  <div v-for="item in menuItems" class="menu-list">
    <p>{{ item.id }}</p>
    <h3>{{ item.name }}</h3>
    <p>{{ item.description }}</p>
    <p>£{{ item.price }}</p>
    <p>Vegan: {{ item.isVegan }}</p>
    <p>Gluten Free: {{ item.isGlutenFree }}</p>
    <p>Calories: {{ item.calories }}</p>
    <p>Protein: {{ item.protein }}</p>
    <p>Carbs: {{ item.carbs }}</p>
    <p>Fat: {{ item.fat }}</p>
    <p>Allergens: {{ item.allergies }}</p>
    <p>Category: {{ item.category }}</p>
  </div>
</template>

<style scoped>
.menu-list {
  border-style: solid;
  border-width: 1px;
}
</style>