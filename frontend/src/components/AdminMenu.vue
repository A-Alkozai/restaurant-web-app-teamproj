<script setup>
import { onMounted, ref } from "vue";
import axios from "@/utils/axios";
// Initialise input fields
const menuItem = ref({
  id: "",
  name: "",
  description: "",
  price: "",
  productionCost: "",
  calories: "",
  protein: "",
  carbs: "",
  fat: "",
  allergies: [],
  dietary: [],
  category: "",
});
// Lists
const menuItems = ref([]);
const allergens = ref([]);
const categories = ref([]);
const dietary = ref([]);
const showMessage = ref(false);
const message = ref('');

const validatePriceChange = (newPrice, productionCost) => {
  return newPrice > productionCost * 1.4
}

// Fetch list of allergens for input form
const fetchAllergens = async () => {
  try {
    const response = await axios.get(`menu/allergens`);
    allergens.value = response.data;
  } catch (error) {
    console.log("Error fetching allergens:", error);
  }
};

// Fetch list of categories for input form
const fetchCategories = async () => {
  try {
    const response = await axios.get(`menu/categories`);
    categories.value = response.data;
  } catch (error) {
    console.log("Error fetching categories:", error);
  }
};

// Fetch list of dietary preferences for input form
const fetchDietary = async () => {
  try {
    const response = await axios.get(`menu/dietary`);
    dietary.value = response.data;
  } catch (error) {
    console.log("Error fetching dietary preferences:", error);
  }
};

// Fetch menu items to be displayed
const fetchMenuItems = async () => {
  try {
    const response = await axios.get(`menu/getMenu`);
    menuItems.value = response.data;
  } catch (error) {
    console.error("Error fetching menu items:", error);
  }
};

// Adds new item to menu, clears text fields and refreshes menu to show new item
const addItem = async () => {
  if (!validatePriceChange(menuItem.value.price, menuItem.value.productionCost)) {
    alert("Price must be 40% more than ProductionCost")
    return;
  }

  if (confirm("Are you sure that you want to add this item?") == true) {
    try {
      await axios.post(`menu/addItem`, menuItem.value);
      fetchMenuItems();
      resetForm();
      message.value = "Menu item added to menu successfully.";
      showMessage.value = true;
      setTimeout(() => showMessage.value = false, 2000);
    } catch (error) {
      console.error("Error adding item:", error);
      alert("Failed to add item to menu.");
    }
  }
};

// Copies item data into text fields to be edited
const editItem = (item) => {
  menuItem.value = { ...item };
  window.scrollTo({ top: 0, behavior: "smooth" }); // Scroll to top of screen
};

// Update existing item
const updateItem = async () => {
  if (!validatePriceChange(menuItem.value.price, menuItem.value.productionCost)) {
    alert("Price must be 40% more than ProductionCost")
    return;
  }

  if (confirm("Are you sure that you want to update this item?") == true) {
    try {
      await axios.put(`menu/updateItem/${menuItem.value.id}`, menuItem.value);
      fetchMenuItems();
      resetForm();
      message.value = "Menu item updated successfully!";
      showMessage.value = true;
      setTimeout(() => showMessage.value = false, 2000);
    } catch (error) {
      console.error("Error updating menu item:", error);
      alert("Failed to update menu item.");
    }
  }
};

// Delete item from menu and refresh menu
const deleteItem = async (id) => {
  if (confirm("Are you sure that you want to delete this item?") == true) {
    try {
      await axios.delete(`menu/deleteItem/${id}`);
      fetchMenuItems();
      message.value = "Menu item removed from menu successfully.";
      showMessage.value = true;
      setTimeout(() => showMessage.value = false, 2000);
    } catch (error) {
      console.error("Error deleting item:", error);
      alert("Failed to delete item from menu.");
    }
  }
};

// Clear text fields
function resetForm() {
  menuItem.value = {
    id: "",
    name: "",
    description: "",
    price: "",
    calories: "",
    protein: "",
    carbs: "",
    fat: "",
    allergies: [],
    dietary: [],
    category: "",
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
      <input type="text" id="name" v-model="menuItem.name" required />
    </div>
    <div class="form-group">
      <label for="image-url">Image URL</label>
      <input type="text" id="name" v-model="menuItem.imageUrl" required />
    </div>
    <div class="form-group">
      <label for="description">Description</label>
      <textarea
        id="description"
        v-model="menuItem.description"
        required
      ></textarea>
    </div>
    <div class="form-group">
      <label for="price">Price</label>
      <input
        type="number"
        id="price"
        v-model="menuItem.price"
        required
        step="0.01"
      />
    </div>
    <div class="form-group">
      <label for="productionCost">ProductionCost</label>
      <input type="number" id="productionCost" v-model="menuItem.productionCost" required step="0.01">
    </div>

    <div class="form-group">
      <label for="calories">Calories</label>
      <input type="number" id="calories" v-model="menuItem.calories" required />
    </div>
    <div class="form-group">
      <label for="protein">Protein (g)</label>
      <input
        type="number"
        id="protein"
        v-model="menuItem.protein"
        required
        step="0.1"
      />
    </div>
    <div class="form-group">
      <label for="carbs">Carbs (g)</label>
      <input
        type="number"
        id="carbs"
        v-model="menuItem.carbs"
        required
        step="0.1"
      />
    </div>
    <div class="form-group">
      <label for="fat">Fat (g)</label>
      <input
        type="number"
        id="fat"
        v-model="menuItem.fat"
        required
        step="0.1"
      />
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


  <h1 class="menu-header">Menu</h1>
  <div class="menu-list">
    <div v-for="(item, index) in menuItems" class="menu-item">
      <div class="card-image">
        <img :src="item.imageUrl" :alt="item.name" class="food-image" />
      </div>
      <h3>{{ item.name }}</h3>
      <p>{{ item.description }}</p>
      <p>£{{ item.price }}</p>
      <p>£{{ item.productionCost }}</p>
      <p><strong>Calories: </strong>{{ item.calories }}</p>
      <p><strong>Protein: </strong>{{ item.protein }}</p>
      <p><strong>Carbs: </strong>{{ item.carbs }}</p>
      <p><strong>Fat: </strong>{{ item.fat }}</p>
      <p><strong>Allergens: </strong>{{ item.allergies.join(", ") }}</p>
      <p><strong>Dietary Preferences: </strong>{{ item.dietary.join(", ") }}</p>
      <p><strong>Category: </strong>{{ item.category }}</p>
      <div class="button-group">
        <button @click="editItem(item)">Edit</button>
        <button @click="deleteItem(item.id)">Delete</button>
      </div>
    </div>
  </div>
  <p v-if="showMessage" class="cart-message">{{ message }}</p>
</template>

<style scoped>
.header {
  text-align: center;
}
#form {
  display: flex;
  flex-direction: column;
  gap: 5px;
  border-radius: var(--border-radius);
  box-shadow: var(--shadow);
  padding: 5px;
  margin: 10px;
}

.menu-list {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 2rem;
  padding: 0 2rem;
  max-width: 1200px;
  margin: 0 auto;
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
  background: white;
  border-radius: var(--border-radius);
  box-shadow: var(--shadow);
  overflow: hidden;
  transition: transform 0.2s;
  display: flex;
  flex-direction: column;
  height: 100%;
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
  background-color: var(--secondary-hover);
}

.button-group {
  display: flex;
  width: 100%;
  bottom: 0%;
  margin-top: auto;
}
.food-image {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.cart-message {
  position: fixed;
  inset: 0px;
  height: 3rem;
  width: fit-content;
  margin: auto;
  background-color: #4CAF50;
  color: white;
  padding: 10px 10px;
  text-align: center;
  border-radius: 5px;
  z-index: 2;
  box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.3);
}
</style>
