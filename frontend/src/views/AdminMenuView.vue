<script setup>
import { onMounted, ref } from 'vue';
import axios from 'axios';

const menuItems = ref([]);
const newItem = ref({ id: '', name: '', desription: '', price: '', isVegan: '', isGlutenFree: '', imageUrl: '', calories: '', protein: '', carbs: '', fat: '', allergies: [], category: ''});
const apiUrl = 'http://localhost:2800/api/menu';
const showModal = ref(false);
const selectedItem = ref(null);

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

const deleteItem = async (id) => {
  try {
    await axios.delete(`${apiUrl}/${id}`);
    fetchMenuItems();
  } catch (error) {
    console.error('Error deleting item:', error);
  }
};

const openEditModal = (item) => {
  selectedItem.value = { ...item };
  showModal.value = true;
};

const closeModal = () => {
  showModal.value = false;
  selectedItem.value = null;
};

const updateMenuItem = async () => {
  try {
    await axios.put(`${apiUrl}/${selectedItem.value.id}`, selectedItem.value);
    const index = menuItems.value.findIndex(item => item.id === selectedItem.value.id);
    menuItems.value[index] = { ...selectedItem.value };
    alert("Menu item updated successfully!");
    closeModal();
  } catch (error) {
    console.error("Error updating menu item:", error);
    alert("Failed to update menu item.");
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
    <button @click="openEditModal(item)">Edit</button>
    <button @click="deleteItem(item.id)">Delete</button>
  </div>

  <div v-if="showModal" class="modal">
    <div class="modal-content">
      <h3>Edit Menu Item</h3>
      <label for="id">Item ID</label><input v-model="selectedItem.id" type="number" id="id"/>
      <label for="name">Name</label><input v-model="selectedItem.name" id="name"/>
      <label for="description">Description</label><input v-model="selectedItem.description" id="description"/>
      <label for="price">Price</label><input v-model="selectedItem.price" type="number" id="price"/>
      <label for="vegan">Vegan</label><input v-model="selectedItem.isVegan" type="radio" id="vegan"/>
      <label for="glutenfree">Gluten-Free</label><input v-model="selectedItem.isGlutenFree" type="radio" id="glutenfree"/>
      <label for="image">Image</label><input v-model="selectedItem.imageUrl" id="image"/>
      <label for="calories">Calories</label><input v-model="selectedItem.calories" type="number" id="calories"/>
      <label for="protein">Protein</label><input v-model="selectedItem.protein" type="number" id="protein"/>
      <label for="carbs">Carbs</label><input v-model="selectedItem.carbs" type="number" id="carbs"/>
      <label for="fat">Fat</label><input v-model="selectedItem.fat" type="number" id="fat"/>
      <label for="allergens">Allergens</label><input v-model="selectedItem.allergies" id="allergens"/>
      <label for="category">Category</label><input v-model="selectedItem.category" id="category"/>
      <button @click="updateMenuItem">Save</button>
      <button @click="closeModal" class="cancel">Cancel</button>
      </div>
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