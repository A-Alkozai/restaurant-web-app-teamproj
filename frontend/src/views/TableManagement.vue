<script setup>
import { ref } from "vue";

const tables = ref([
        { id: 1, number: "A1", seats: 4, occupied: true, staff: "John Doe"},
        { id: 2, number: "A2", seats: 2, occupied: false, staff: "Jane Smith"},
        { id: 3, number: "B1", seats: 6, occupied: true, staff: "Emily Johnson"},
    ]);

const showOrders = (table) => {
    alert('Displaying orders for Table ${table.number}');
};
</script>

<template>
    <div class="p-4">
        <h1 class="text-2xl font-bold mb-4">Table Management</h1>

        <div class = "space-y-4">
            <div 
                v-for="table in tables"
                :key="table.id"
                class="flex justify-between items-center p-4 border rounded-lg shadow-lg"
                :class="table.occupied ? 'bg-red-100' : 'bg-green-100'"
            >
                <div>
                    <h2 class="text-lg font-semibold">Table {{ table.number }}</h2>
                    <p class="text-gray-600">Seats : {{ table.seats }}</p>
                    <p class="text-gray-600">Staff : {{ table.staff }}</p>
                    <p class="text-gray-600">Status : {{ table.occupied ? "Ocuppied" : "Available" }}</p>
                </div>

                <button
                    class="px-4 py-2 rounded white"
                    :class="table.occupied ? 'bg-red-500' : 'bg-green-500'"
                    @click="table.occupied = !table.occupied"
                >
                {{ table.occupied ? "Mark as Free" : "Mark as Occupied" }}
            </button>

            <button class="px-4 py-2 bg-blue-500 text-white rounded" @click="showOrders(table)">Display Order</button>
            </div>
        </div>

    </div>
</template>
<style>
</style>