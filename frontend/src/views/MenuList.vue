<template>
    <div class="menu-container">
        <h1>OAXACA Menu</h1>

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

        <div class="menu-list">
            <div v-for="item in filteredMenu" :key="item.id" class="menu-item">
                <img :src="item.image" :alt="item.name" />
                <h2>{{ item.name }}</h2>
                <p>{{ item.description }}</p>
                <p>
                    <span v-if="item.vegan">Vegan</span>
                    <br>
                    <span v-if="item.glutenFree">Gluten-Free</span>
                </p>
                <span>£ {{ item.price.toFixed(2) }}</span>
                <br>
                <button @click="toggleNutrition(item.id)">
                    {{ item.showNutrition ? "Hide Nutritional Values" : "Click to See Nutritional Values" }}
                </button>

                <div v-if="item.showNutrition" class="nutrition-info">
                    <p>Calories: {{ item.nutrition.calories }}</p>
                    <p>Protein: {{ item.nutrition.protein }}g</p>
                    <p>Carbs: {{ item.nutrition.carbs }}g</p>
                    <p>Fat: {{ item.nutrition.fat }}g</p>
                    <p>Allergens: {{ item.nutrition.allergens }}</p>
                </div>
            </div>
        </div>

        <div class="waiter-call">
            <button @click="callWaiter">Call Waiter</button>
            <p v-if="waiterCalled" class="waiter-message">A waiter is on the way to assist you!</p>
        </div>
    </div>
</template>

<script>
import { ref, computed } from "vue";

export default {
    setup() {
        const filters = ref({
            vegan: false,
            glutenFree: false
        });

        const menuItems = ref([
            { id: 1, name: "Margherita Pizza", description: "Classic pizza with fresh tomatoes and basil.", price: 12.99, vegan: false, glutenFree: false, image: "https://placehold.co/300x300", showNutrition: false, nutrition: { calories: 300, protein: 12, carbs: 40, fat: 10, allergens: "Dairy, Gluten" } },
            { id: 2, name: "Spaghetti Carbonara", description: "Pasta with creamy sauce and pancetta.", price: 14.99, vegan: false, glutenFree: false, image: "https://placehold.co/300x300", showNutrition: false, nutrition: { calories: 450, protein: 15, carbs: 55, fat: 18, allergens: "Eggs, Dairy, Gluten" } },
            { id: 3, name: "Caesar Salad", description: "Crispy romaine lettuce with Caesar dressing.", price: 9.99, vegan: true, glutenFree: true, image: "https://placehold.co/300x300", showNutrition: false, nutrition: { calories: 200, protein: 8, carbs: 10, fat: 15, allergens: "Eggs, Fish" } },
            { id: 4, name: "Grilled Salmon", description: "Salmon fillet with lemon butter sauce.", price: 18.99, vegan: false, glutenFree: true, image: "https://placehold.co/300x300", showNutrition: false, nutrition: { calories: 350, protein: 30, carbs: 5, fat: 20, allergens: "Fish, Dairy" } }
        ]);

        const filteredMenu = computed(() => {
            return menuItems.value.filter(item => {
                if (filters.value.vegan && !item.vegan) return false;
                if (filters.value.glutenFree && !item.glutenFree) return false;
                return true;
            });
        });

        const toggleNutrition = (id) => {
            menuItems.value = menuItems.value.map(item => {
                if (item.id === id) {
                    return { ...item, showNutrition: !item.showNutrition };
                }
                return item;
            });
        };

        const waiterCalled = ref(false);

        const callWaiter = () => {
            waiterCalled.value = true;
            setTimeout(() => {
                waiterCalled.value = false;
            }, 5000); // Message disappears after 5 seconds
        };

        return { filters, menuItems, filteredMenu, toggleNutrition, waiterCalled, callWaiter };
    }
};
</script>

<style>
.menu-container {
    text-align: center;
}

.menu-list {
    display: flex;
    justify-content: center;
    gap: 20px;
    flex-wrap: wrap;
}

.menu-item {
    border: 1px solid #ccc;
    padding: 15px;
    border-radius: 8px;
    text-align: center;
    width: 300px;
    background-color: #fff;
}

.nutrition-info {
    margin-top: 10px;
    background-color: #f9f9f9;
    padding: 10px;
    border-radius: 5px;
}

.waiter-call {
    margin-top: 20px;
}

.waiter-message {
    color: green;
    font-weight: bold;
    margin-top: 10px;
}
</style>
