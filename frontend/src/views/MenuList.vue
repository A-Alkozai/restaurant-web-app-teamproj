<template>
    <div class="menu-container">
        <h1>OAXACA Menu</h1>

        <div class="menu-list">
            <div v-for="item in menuItems" :key="item.id" class="menu-item">
                <h2>{{ item.name }}</h2>
            </div>
        </div>
    </div>
</template>

<script>
import { ref } from "vue";

export default {
    setup() {
        const menuItems = ref([
            { name: "Test" }
        ]);

        return { menuItems };
    },
};
</script>

<style></style>