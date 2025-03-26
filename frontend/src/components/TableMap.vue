<script setup>
import TableItem from "@/components/TableItem.vue";

defineProps({
    tables: Array,
});

defineProps({
    tables: Array,
})
</script>

<template>
<div class="relative w-full h-[500px] bg-gray-200 bg-cover bg-center" style="background-image: url('floorplan.png');">
    <TableItem v-for="table in tables" :key="table.id" :table="table" />
</div>
</template>

<style>
</style>