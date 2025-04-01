<script setup>
import { ref } from "vue";

const tables = ref([
        { id: 1, number: "A1", seats: 4, occupied: true, staff: "John Doe", paymentStatus: "Paid"},
        { id: 2, number: "A2", seats: 2, occupied: false, staff: "Jane Smith", paymentStatus: "Pending"},
        { id: 3, number: "B1", seats: 6, occupied: true, staff: "Emily Johnson", paymentStatus: "Unpaid"},
    ]);

const staffList = ref(["Unassigned", "John Doe", "Jane Smith", "Emily Johnson", "Michael Brown", "Sarah Wilsom"]);

const showOrders = (table) => {
    alert('Displaying orders for Table ${table.number}');
};

const toggleOccupancy = (table) => {
    table.occupied = !table.occupied;
};
</script>

<template>
    <div class="p-6">
        <h1 class="text-2xl font-bold mb-4">Table Management</h1>

        <div class="overflow-x-auto">
            <table class="w-full border-collapse border border-gray-300">
                <thead class="bg-gray-200">
                    <tr>
                        <th class="border p-3 text-left">Table Number</th>
                        <th class="border p-3 text-left">Seats</th>
                        <th class="border p-3 text-left">Status</th>
                        <th class="border p-3 text-left">Assigned Staff</th>
                        <th class="border p-3 text-left">Payment Status</th>
                        <th class="border p-3 text-center">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <tr v-for="table in tables" :key="table.id" class="hover:bg-gray-100">
                        <td lass="border p-3">{{ table.number }}</td>
                        <td lass="border p-3">{{ table.seats }}</td>
                        <td lass="border p-3">
                            <span 
                                class="px-2 py-1 rounded text-white text-sm"
                                :class="table.occupied ? 'bg-red-500' : 'bg-green-500'"
                            >
                            {{ table.occupied ? "Occupied" : "Available" }}
                            </span>
                        </td>
                        <td class="border p-3">
                            <select v-model="table.staff" class="borddr rounded p-1">
                                <option v-for="staff in staffList" :key="staff" :value="staff">
                                    {{ staff }}
                                </option>
                            </select>
                        </td>
                        <td class="border p-3">
                            <span
                                class="px-2 py-1 rounded text-white text-sm"
                                :class="{
                                    'bg-green-500': table.paymentStatus === 'Paid',
                                    'bg-yellow-500': table.paymentStatus === 'Pending',
                                    'bg-red-500' : table.paymentStatus === 'Unpaid'
                                }"
                            >
                            {{ table.paymentStatus }}
                            </span>
                        </td>
                        <td class ="border p-3 flex justify-center space-x-2">
                            <button
                                class="px-3py-1 rounded text-white text-sm"
                                :class="table.occupied ? 'bg-red-500' : 'bg-green-500'"
                                @click="toggleOccupancy(table)"
                            >
                            {{ table.ocuppied ? "Free" : "Occupy" }}
                            </button>

                            <button
                                class="px-3 py-1 bg-blue-500 text-white rounded text-sm"
                                @click="showOrders(table)"
                            >
                            Display Order
                            </button>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
</template>

<style>
</style>