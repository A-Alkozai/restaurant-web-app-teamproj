<template>
    <div class="menu-container">
        <h1>OAXACA Menu</h1>

        <div class="menu-list">
            <div v-for="item in menuItems" :key="item.id" class="menu-item">
                <img :src="item.image" :alt="item.name" />
                <h2>{{ item.name }}</h2>
                <p>{{ item.description }}</p>
                <span>£ {{ item.price.toFixed(2) }}</span>
            </div>
        </div>
    </div>
</template>

<script>
import { ref } from "vue";

export default {
    setup() {
        const menuItems = ref([
            { id: 1, name: "Margherita Pizza", description: "Classic pizza with fresh tomatoes and basil.", price: 12.99, image: "https://placehold.co/300x300" },
            { id: 2, name: "Spaghetti Carbonara", description: "Pasta with creamy sauce and pancetta.", price: 14.99, image: "https://placehold.co/300x300" },
            { id: 3, name: "Caesar Salad", description: "Crispy romaine lettuce with Caesar dressing.", price: 9.99, image: "https://placehold.co/300x300" },
            { id: 4, name: "Grilled Salmon", description: "Salmon fillet with lemon butter sauce.", price: 18.99, image: "https://placehold.co/300x300" },
        ]);

        return { menuItems };
    },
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
}
</style>