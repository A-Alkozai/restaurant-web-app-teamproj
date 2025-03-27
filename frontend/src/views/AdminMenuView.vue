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
  productionCost: '',
  calories: '',
  protein: '',
  carbs: '',
  fat: '',
  allergies: [],
  dietary: [],
  category: ''
});
const allergens = ref([]);
const categories = ref([]);
const dietary = ref([]);
const selectedAllergens = ref([]);

const validatePriceChange = (newPrice, productionCost) => {
  return newPrice > productionCost * 1.4
}

const fetchAllergens = async () => {
  try {
    const response = await axios.get(apiUrl + "/allergens");
    allergens.value = response.data;
  } catch (error) {
    console.log("Error fetching allergens:", error);
  }
};

const fetchCategories = async () => {
  try {
    const response = await axios.get(apiUrl + "/categories");
    categories.value = response.data;
  } catch (error) {
    console.log("Error fetching categories:", error);
  }
};

const fetchDietary = async () => {
  try {
    const response = await axios.get(apiUrl + "/dietary");
    dietary.value = response.data;
  } catch (error) {
    console.log("Error fetching dietary preferences:", error);
  }
};

const fetchMenuItems = async () => {
  try {
    const response = await axios.get(apiUrl);
    menuItems.value = response.data;
  } catch (error) {
    console.error('Error fetching menu items:', error);
  }
};

const addItem = async () => {
  if (!validatePriceChange(menuItem.value.price, menuItem.value.productionCost)) {
    alert("Price must be 40% more than ProductionCost")
    return;
  }

  if (confirm("Are you sure that you want to add this item?") == true) {
    try {
      await axios.post(apiUrl, menuItem.value);
      fetchMenuItems();
      resetForm();
    } catch (error) {
      console.error('Error adding item:', error);
    }
  }
};

const editItem = (item) => {
  menuItem.value = { ...item };
  const target = document.getElementById("form");
  target.scrollIntoView({ behavior: 'smooth' });
};

const updateItem = async () => {
  if (!validatePriceChange(menuItem.value.price, menuItem.value.productionCost)) {
    alert("Price must be 40% more than ProductionCost")
    return;
  }

  if (confirm("Are you sure that you want to update this item?") == true) {
    try {
      await axios.put(`${apiUrl}/${menuItem.value.id}`, menuItem.value);
      const index = menuItems.value.findIndex(item => item.id === menuItem.value.id);
      menuItems.value[index] = { ...menuItem.value };
      alert("Menu item updated successfully!");
    } catch (error) {
      console.error("Error updating menu item:", error);
      alert("Failed to update menu item.");
    }
  }
};

const deleteItem = async (id) => {
  if (confirm("Are you sure that you want to delete this item?") == true) {
    try {
      await axios.delete(`${apiUrl}/${id}`);
      fetchMenuItems();
    } catch (error) {
      console.error('Error deleting item:', error);
    }
  }
};

function resetForm() {
  menuItem.value = {
    id: '',
    name: '',
    description: '',
    price: '',
    calories: '',
    protein: '',
    carbs: '',
    fat: '',
    allergies: [],
    dietary: [],
    category: ''
  };
}

onMounted(() => {
  fetchMenuItems();
  fetchAllergens();
  fetchCategories();
  fetchDietary();
});
</script>

<template>
  <h1 class="header">Admin Menu</h1>

  <div id="form">
    <h2 class="form-header">Add or Update Items</h2>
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
      <label for="productionCost">ProductionCost</label>
      <input type="number" id="productionCost" v-model="menuItem.productionCost" required step="0.01">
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
      <label v-for="allergen in allergens" :key="allergen">
        <input type="checkbox" :value="allergen" v-model="menuItem.allergies" />
        {{ allergen }}
      </label>
    </div>
    <div class="form-group">
      <label for="dietray">Dietary Preferences</label>
      <label v-for="dietary in dietary" :key="dietary">
        <input type="checkbox" :value="dietary" v-model="menuItem.dietary" />
        {{ dietary }}
      </label>
    </div>
    <div class="form-group">
      <label for="category">Category</label>
      <label v-for="category in categories" :key="category">
        <input type="radio" :value="category" v-model="menuItem.category" />
        {{ category }}
      </label>
    </div>
    <div class="button-group">
      <button type="button" @click="addItem">Add Menu Item</button>
      <button type="button" @click="updateItem">Update Menu Item</button>
      <button type="button" @click="resetForm">Clear Form</button>
    </div>
  </div>


  <div class="menu-list">
    <h2 class="menu-header">Menu</h2>
    <div v-for="(item, index) in menuItems" class="menu-item">
      <h3><strong>Name: </strong>{{ item.name }}</h3>
      <p><strong>Description: </strong>{{ item.description }}</p>
      <p><strong>Price: </strong>£{{ item.price }}</p>
      <p><strong>Prodction Cost: </strong>£{{ item.productionCost }}</p>
      <p><strong>Calories: </strong>{{ item.calories }}</p>
      <p><strong>Protein: </strong>{{ item.protein }}</p>
      <p><strong>Carbs: </strong>{{ item.carbs }}</p>
      <p><strong>Fat: </strong>{{ item.fat }}</p>
      <p><strong>Allergens: </strong>{{ item.allergies }}</p>
      <p><strong>Dietary Preferences: </strong>{{ item.dietary }}</p>
      <p><strong>Category: </strong>{{ item.category }}</p>
      <div class="button-group">
        <button @click="editItem(item)">Edit</button>
        <button @click="deleteItem(item.id)">Delete</button>
      </div>
      <hr v-if="index !== menuItems.length - 1">
    </div>
  </div>
</template>

<style scoped>
.header {
  text-align: center;
}

#form,
.menu-list {
  display: flex;
  flex-direction: column;
  gap: 5px;
  border-radius: var(--border-radius);
  box-shadow: var(--shadow);
  padding: 5px;
  margin: 10px;
}

.form-header {
  text-align: center;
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

.form-group input,
.form-group textarea {
  flex: 1;
  padding: 8px;
  font-size: 14px;
  border: 1px solid #ccc;
  border-radius: var(--border-radius);
}

.menu-header {
  text-align: center;
}

.menu-item {
  row-gap: 5px;
}

button {
  flex: 1;
  padding: 10px;
  background-color: var(--secondary);
  border-radius: var(--border-radius);
  border: none;
  color: white;
  text-align: center;
  text-decoration: none;
  margin: 2px;
  font-weight: bold;
}

button:hover {
  background-color: #3aa076;
}

.button-group {
  display: flex;
  width: 100%;
}
</style>
