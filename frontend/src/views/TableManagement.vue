<script setup>
import { ref, onMounted } from "vue";

const tables = ref([]);

onMounted (() =>{
    tables.value = [
        { id: 1, number: "A1", occupied: true},
        { id: 2, number: "A2", occupied: false},
        { id: 3, number: "B1", occupied: true },
    ];
});
</script>

<template>
    <div class="p-4">
        <h1 class="text-2xl font-bold mb-4">Table Management</h1>
        <div class = "space-y-4">
            <div 
                v-for="table in tables":key="table.id"
                class="flex justify-between items-center p-4 border rounded-lg shadow-lg"
                :class="table.occupied ? 'bg-red-100' : 'bg-green-100'"
            >
                <div>
                    <h2 class="text-lg font-semibold">Table {{ table.number }}</h2>
                    <p class="text-gray-600">Status : {{ table.occupied ? "Ocuppied" : "Available" }}</p>
                </div>

                <button
                    class="px-4 py-2 rounded white"
                    :class="table.occupied ? 'bg-red-500' : 'bg-green-500'"
                    @click="table.occupied = !table.occupied"
                >
                {{ table.occupied ? "Mark as Free" : "Mark as Occupied" }}
            </button>
            </div>
        </div>

    </div>
</template>
<style>
</style>