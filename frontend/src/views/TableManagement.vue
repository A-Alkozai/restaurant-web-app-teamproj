<script setup>
import { ref } from "vue";

const tables = ref([
        { id: 1, number: "A1", seats: 4, occupied: true, staff: "John Doe", paymentStatus: "Paid", orderId : 101},
        { id: 2, number: "A2", seats: 2, occupied: false, staff: "Jane Smith", paymentStatus: "Pending", orderId : null},
        { id: 3, number: "B1", seats: 6, occupied: true, staff: "Emily Johnson", paymentStatus: "Unpaid", orderId : 102},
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
        <h1 class="text-2xl font-bold mb-6 text-gray-800 text-center">Table Management</h1>

        <div class="overflow-x-auto bg-white shadow-md rounded-lg">
            <table class="w-full border-collapse">
                <thead class="bg-green-600 text-white text-lg">
                    <tr>
                        <th class="border p-4 ">Table Number</th>
                        <th class="border p-4 ">Seats</th>
                        <th class="border p-4 ">Status</th>
                        <th class="border p-4 ">Assigned Staff</th>
                        <th class="border p-4 ">Order ID</th>
                        <th class="border p-4 ">Payment Status</th>
                        <th class="border p-4 text-center">Actions</th>
                    </tr>
                </thead>
                <tbody class="text-gray-700">
                    <tr v-for="table in tables" :key="table.id" class="hover:bg-gray-100 transition">
                        <td lass="border p-4 text-center">{{ table.number }}</td>
                        <td lass="border p-4 text-center">{{ table.seats }}</td>
                        <td lass="border p-4 text-center">
                            <span 
                                class="px-3 py-1 rounded text-white text-sm font-semibold"
                                :class="table.occupied ? 'bg-red-500' : 'bg-green-500'"
                            >
                            {{ table.occupied ? "Occupied" : "Available" }}
                            </span>
                        </td>
                        <td class="border p-4 text-center">
                            <select v-model="table.staff" class="border rounded px-3 py-1 text-gray-800 bg-gray-100">
                                <option v-for="staff in staffList" :key="staff" :value="staff">
                                    {{ staff }}
                                </option>
                            </select>
                        </td>
                        <td class="border p-4 text-center font-semibold">
                            {{ table.orderId ? table.orderId : "—" }}
                        </td>
                        <td class="border p-4 text-center">
                            <span
                                class="px-3 py-1 rounded text-white text-sm font-semibold "
                                :class="{
                                    'bg-green-500': table.paymentStatus === 'Paid',
                                    'bg-yellow-500': table.paymentStatus === 'Pending',
                                    'bg-red-500' : table.paymentStatus === 'Unpaid'
                                }"
                            >
                            {{ table.paymentStatus }}
                            </span>
                        </td>
                        <td class ="border p-4 flex justify-center space-x-2">
                            <button
                                class="px-4 py-2 rounded text-white font-semibold transition hover: opacity-80"
                                :class="table.occupied ? 'bg-red-600' : 'bg-green-600'"
                                @click="toggleOccupancy(table)"
                            >
                            {{ table.ocuppied ? "Free" : "Occupy" }}
                            </button>

                            <button
                                class="px-4 py-2 bg-blue-600 text-white rounded font-semibold transition hover:opacity-80"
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

<style scoped>
/* Styling adjustments */
table {
  min-width: 800px;
}
th {
  text-transform: uppercase;
}
</style>