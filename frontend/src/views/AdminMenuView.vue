<script setup>
import { onMounted, ref } from 'vue';
import axios from 'axios';

const menuItems = ref([]);
const newItem = ref({ id: '', name: '', desription: '', price: '', isVegan: '', isGlutenFree: '', imageUrl: '', calories: '', protein: '', carbs: '', fat: '', allergies: [], category: ''});
const apiUrl = 'http://localhost:2800/api/menu';

const fetchMenuItems = async () => {
  try {
    const response = await axios.get(apiUrl);
    menuItems.value = response.data;
  } catch (error) {
    console.error('Error fetching menu items:', error);
  }
};

const addItem = async () => {
  try {
    await axios.post(apiUrl, newItem.value);
    fetchMenuItems();
    newItem.value = { id: '', name: '', desription: '', price: '', isVegan: '', isGlutenFree: '', imageUrl: '', calories: '', protein: '', carbs: '', fat: '', allergies: [], category: '' };
  } catch (error) {
    console.error('Error adding item:', error);
  }
};

onMounted(fetchMenuItems);
</script>

<template>
  <div class="new-item">
    <h2>Add New Item</h2>
    <label for="id">Item ID</label><input v-model="newItem.id" type="number" id="id"/>
    <label for="name">Name</label><input v-model="newItem.name" id="name"/>
    <label for="description">Description</label><input v-model="newItem.description" id="description"/>
    <label for="price">Price</label><input v-model="newItem.price" type="number" id="price"/>
    <label for="vegan">Vegan</label><input v-model="newItem.isVegan" type="radio" id="vegan"/>
    <label for="glutenfree">Gluten-Free</label><input v-model="newItem.isGlutenFree" type="radio" id="glutenfree"/>
    <label for="image">Image</label><input v-model="newItem.imageUrl" id="image"/>
    <label for="calories">Calories</label><input v-model="newItem.calories" type="number" id="calories"/>
    <label for="protein">Protein</label><input v-model="newItem.protein" type="number" id="protein"/>
    <label for="carbs">Carbs</label><input v-model="newItem.carbs" type="number" id="carbs"/>
    <label for="fat">Fat</label><input v-model="newItem.fat" type="number" id="fat"/>
    <label for="allergens">Allergens</label><input v-model="newItem.allergies" id="allergens"/>
    <label for="category">Category</label><input v-model="newItem.category" id="category"/>
    <button @click="addItem">Add Item</button>
  </div>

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
input {
  display: block;
}
</style>