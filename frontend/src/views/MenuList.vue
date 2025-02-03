<template>
    <div class="menu-container">
        <h1>OAXACA Menu</h1>

        <div class="menu-list">
            <div v-for="item in menuItems" :key="item.id" class="menu-item">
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
            { id: 1, name: "Test", description: "Test", price: 19.99 },
            { id: 2, name: "Test2", description: "Test2", price: 29.99 }
        ]);

        return { menuItems };
    },
};
</script>

<style></style>