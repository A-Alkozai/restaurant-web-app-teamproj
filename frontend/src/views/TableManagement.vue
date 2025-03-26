<script setup>
import { ref, onMounted } from "vue";
import TableMap from "@/components/TableMap.vue";

const tables = ref([]);

onMounted (() =>{
    tables.value = [
        { id: 1, number: "A1", occupied: true, x:50, y:100, orders : [{item:"Tacos", qty: 2}]},
        { id: 2, number: "A2", occupied: false, x: 200, y: 150, orders: [] },
        { id: 3, number: "B1", occupied: true, x: 300, y: 250, orders: [{ item: "Enchilada", qty: 1 }] },
    ];
});
</script>

<template>
    <div class="p-4">
        <h1 class="text-2xl font-bold">Table Management</h1>
        <TableMap :tables ="tables" />
    </div>
</template>
<script>
</script>