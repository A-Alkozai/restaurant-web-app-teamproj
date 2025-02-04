<template>
    <div class="menu-container">
        <h1>OAXACA Menu</h1>

        <div class="menu-list">
            <div v-for="item in menuItems" :key="item.id" class="menu-item">
                <img :src="item.image" :alt="item.name" />
                <h2>{{ item.name }}</h2>
                <p>{{ item.description }}</p>
                <span>£ {{ item.price.toFixed(2) }}</span>
                
                <button @click="toggleNutrition(item.id)">
                    {{ item.showNutrition ? "Hide Nutritional Values" : "Click to See Nutritional Values" }}
                </button>

                <div v-if="item.showNutrition" class="nutrition-info">
                    <p>Calories: {{ item.nutrition.calories }}</p>
                    <p>Protein: {{ item.nutrition.protein }}g</p>
                    <p>Carbs: {{ item.nutrition.carbs }}g</p>
                    <p>Fat: {{ item.nutrition.fat }}g</p>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
import { ref } from "vue";

export default {
    setup() {
        const menuItems = ref([
            { id: 1, name: "Margherita Pizza", description: "Classic pizza with fresh tomatoes and basil.", price: 12.99, image: "https://placehold.co/300x300", showNutrition: false, nutrition: { calories: 300, protein: 12, carbs: 40, fat: 10 } },
            { id: 2, name: "Spaghetti Carbonara", description: "Pasta with creamy sauce and pancetta.", price: 14.99, image: "https://placehold.co/300x300", showNutrition: false, nutrition: { calories: 450, protein: 15, carbs: 55, fat: 18 } },
            { id: 3, name: "Caesar Salad", description: "Crispy romaine lettuce with Caesar dressing.", price: 9.99, image: "https://placehold.co/300x300", showNutrition: false, nutrition: { calories: 200, protein: 8, carbs: 10, fat: 15 } },
            { id: 4, name: "Grilled Salmon", description: "Salmon fillet with lemon butter sauce.", price: 18.99, image: "https://placehold.co/300x300", showNutrition: false, nutrition: { calories: 350, protein: 30, carbs: 5, fat: 20 } }
        ]);

        const toggleNutrition = (id) => {
            menuItems.value = menuItems.value.map(item => {
                if (item.id === id) {
                    return { ...item, showNutrition: !item.showNutrition };
                }
                return item;
            });
        };

        return { menuItems, toggleNutrition };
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
    width: 250px;
    background-color: #fff;
}

.nutrition-info {
    margin-top: 10px;
    background-color: #f9f9f9;
    padding: 10px;
    border-radius: 5px;
}
</style>