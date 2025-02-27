<script setup>
import { onMounted, ref, reactive } from 'vue';
import axios from 'axios';

const apiUrl = 'http://localhost:2800/api/menu';
const menuItems = ref([]);
const menuItem = ref({
  id: '',
  name: '',
  description: '',
  price: '',
  isVegan: false,
  isGlutenFree: false,
  calories: '',
  protein: '',
  carbs: '',
  fat: '',
  allergies: [],
  category: ''
});
const allergens = ref(["MILK","EGGS","FISH","SHELLFISH","TREE_NUTS","PEANUTS","WHEAT","SOYBEANS"]);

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
    await axios.post(apiUrl, menuItem.value);
    fetchMenuItems();
    resetForm();
  } catch (error) {
    console.error('Error adding item:', error);
  }
};

const editItem = (item) => {
  menuItem.value = { ...item };
};

const updateItem = async () => {
  try {
    await axios.put(`${apiUrl}/${menuItem.value.id}`, menuItem.value);
    const index = menuItems.value.findIndex(item => item.id === menuItem.value.id);
    menuItems.value[index] = { ...menuItem.value };
    alert("Menu item updated successfully!");
  } catch (error) {
    console.error("Error updating menu item:", error);
    alert("Failed to update menu item.");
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

function resetForm() {
  menuItem.value = {
    id: '',
    name: '',
    description: '',
    price: '',
    vegan: false,
    glutenFree: false,
    calories: '',
    protein: '',
    carbs: '',
    fat: '',
    allergens: [],
    category: ''
  };
}

onMounted(fetchMenuItems);
</script>

<template>
  <h1 class="header">Admin Menu</h1>

  <div class="form">
    <div class="form-group">
      <label for="id">ID</label>
      <input type="text" id="id" v-model="menuItem.id" required>
    </div>
    <div class="form-group">
      <label for="name">Name</label>
      <input type="text" id="name" v-model="menuItem.name" required>
    </div>
    <div class="form-group">
      <label for="description">Description</label>
      <textarea id="description" v-model="menuItem.description" required></textarea>
    </div>
    <div class="form-group">
      <label for="price">Price</label>
      <input type="number" id="price" v-model="menuItem.price" required step="0.01">
    </div>
    <div class="form-group">
      <label>
        Vegan <input type="checkbox" v-model="menuItem.isVegan">
      </label>
    </div>
    <div class="form-group">
      <label>
        Gluten Free <input type="checkbox" v-model="menuItem.isGlutenFree">
      </label>
    </div>
    <div class="form-group">
      <label for="calories">Calories</label>
      <input type="number" id="calories" v-model="menuItem.calories" required>
    </div>
    <div class="form-group">
      <label for="protein">Protein (g)</label>
      <input type="number" id="protein" v-model="menuItem.protein" required step="0.1">
    </div>
    <div class="form-group">
      <label for="carbs">Carbs (g)</label>
      <input type="number" id="carbs" v-model="menuItem.carbs" required step="0.1">
    </div>
    <div class="form-group">
      <label for="fat">Fat (g)</label>
      <input type="number" id="fat" v-model="menuItem.fat" required step="0.1">
    </div>
    <div class="form-group">
      <label for="allergens">Allergens</label>
      <select id="allergens" v-model="menuItem.allergies" multiple>
        <option v-for="allergen in allergens" :key="allergen" :value="allergen">
          {{ allergen }}
        </option>
      </select>
      <span>{{ menuItem.allergies }}</span>
    </div>
    <div class="form-group">
      <label for="category">Category</label>
      <select id="category" v-model="menuItem.category" required>
        <option value="">Select a Category</option>
        <option value="STARTER">Starter</option>
        <option value="MAIN">Main</option>
        <option value="SECONDARY">Secondary</option>
        <option value="SIDE">Side</option>
        <option value="DESSERT">Dessert</option>
      </select>
    </div>
    <button type="button" @click="addItem">Add Menu Item</button>
    <button type="button" @click="updateItem">Update Menu Item</button>
    <button type="button" @click="resetForm">Clear Form</button>
  </div>
  
  <h2>Menu</h2>
  <div class="menu-list">
    <div v-for="item in menuItems" class="menu-item">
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
      <button @click="editItem(item)">Edit</button>
      <button @click="deleteItem(item.id)">Delete</button>
    </div>
  </div>
</template>

<style scoped>
.header {
  text-align: center;
}
.form {
  display: flex;
  flex-direction: column;
  gap: 10px;
  border-radius: var(--border-radius);
  box-shadow: var(--shadow);
  padding: 5px;
}
.form-group {
  display: flex;
  align-items: center;
}
.form-group label {
  width: 120px;
  margin-right: 10px;
  font-weight: bold;
}
.form-group input {
  flex: 1;
  padding: 8px;
  font-size: 14px;
  border: 1px solid #ccc;
  border-radius: 4px;
}
.form-group textarea {
  flex: 1;
  padding: 8px;
  font-size: 14px;
  border: 1px solid #ccc;
  border-radius: 4px;
}
</style>