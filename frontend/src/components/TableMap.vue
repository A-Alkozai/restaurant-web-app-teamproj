<script setup>
import TableItem from "@/components/TableItem.vue";

defineProps({
    tables: Array,
});
</script>

<template>
<div class="relative w-[800px] h-[500px] mx-auto border bg-gray-200 bg-cover bg-center"
     style="background-image: url('/floorplan.png');">
    <TableItem v-for="table in tables" :key="table.id" :table="table" />
</div>
</template>

<style>
/* Ensure the background image covers the container */
div {
    background-size: contain; /*Can be adjusted based on floor plan */
    background-repeat: no-repeat;
}
</style>