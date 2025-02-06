<script setup>
import MenuItem from './MenuItem.vue';
import { useMenuStore } from '@/stores/menu';

const menuStore = useMenuStore()
menuStore.getMenuItems()

</script>

<template>
  <h1>Menu List</h1>
  <div class="cardContainer">
    <MenuItem v-for="item in menuStore.menuItems" :id="item.id" :name="item.name" :description="item.description"
      :price="item.price" :is-vegan="item.isVegan" :is-gluten-free="item.isGlutenFree" :image-url="item.imageUrl"
      :nutrition-info="item.nutritionInfo" />
  </div>
</template>

<style scoped>
.cardContainer {
  display: flex;
  flex-direction: row;
  flex-wrap: wrap;
}
</style>
