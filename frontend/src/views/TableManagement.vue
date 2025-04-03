<script setup>
import { ref, onMounted } from "vue";
import axios from "@/utils/axios";


const tables = ref([]);
const staffList = ref(["Unassigned", "John Doe", "Jane Smith", "Emily Johnson", "Michael Brown", "Sarah Wilsom"]);
const isLoading = ref(false);
const error = ref(null);

const fetchTables = async () => {
    try{
        isLoading.value = true;
        error.value = null;

        const response = await axios.get ("/table/getTables");

        tables.value = response.data.map(table => ({
            id: table.id,
            number: 'Table ${table.id}',
            seats: table.seats,
            occupied: table.isOccupied,
            staff: "Unassigned",
            paymentStatus: "Pending",
            orderIdsText: "Not fetched"
        }));
    }catch (err) {
        console.error ("Error fetching tables:", err);
        error.value = "Failed to load table data";
    } finally{
        isLoading.value = false;
    }
}

const showOrders = async (table) => {
    try {
        isLoading.value = true;
        error.value = null;
        table.isLoadingOrders = true;
        
        const tableId = table.id;
        const response = await axios.get(`/getOrdersByTable/${tableId}`);
        
        table.orders = response.data;
        table.orderIdsText = table.orders.length > 0 
            ? table.orders.map(order => order.id).join(", ")
            : "No orders";
    } catch (err) {
        console.error("Error fetching orders:", err);
        error.value = "Failed to load orders for this table";
        table.orderIdsText = "Error loading orders";
    } finally {
        isLoading.value = false;
        table.isLoadingOrders = false;
    }
};

const toggleOccupancy = async (table) => {
    try {
        await axios.post ('/updateTableOccupancy/${table.id}', { isOccupied: !table.isOccupied});
        table.isOccupied = !table.isOccupied;
    } catch(err) {
        console.error("Error updating occupancy:", err);
        error.value = "Failed to update table occupancy";
    }
};

onMounted(fetchTables);
</script>

<template>
    <div class="p-6">
        <h1 class="text-2xl font-bold mb-6 text-gray-800 text-center">Table Management</h1>
        
        <!-- Error alert if fetch fails -->
        <div v-if="error" class="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
            {{ error }}
        </div>
        
        <div class="overflow-x-auto bg-white shadow-md rounded-lg">
            <table class="w-full border-collapse">
                <thead class="bg-green-600 text-white text-lg">
                    <tr>
                        <th class="border p-4">Table Number</th>
                        <th class="border p-4">Seats</th>
                        <th class="border p-4">Status</th>
                        <th class="border p-4">Assigned Staff</th>
                        <th class="border p-4">Payment Status</th>
                        <th class="border p-4">Order IDs</th>
                        <th class="border p-4 text-center">Actions</th>
                    </tr>
                </thead>
                <tbody class="text-gray-700">
                    <tr v-for="table in tables" :key="table.id" class="hover:bg-gray-100 transition">
                        <td class="border p-4 text-center">{{ table.number }}</td>
                        <td class="border p-4 text-center">{{ table.seats }}</td>
                        <td class="border p-4 text-center">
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
                        <td class="border p-4 text-center">
                            <span
                                class="px-3 py-1 rounded text-white text-sm font-semibold"
                                :class="{
                                    'bg-green-500': table.paymentStatus === 'Paid',
                                    'bg-yellow-500': table.paymentStatus === 'Pending',
                                    'bg-red-500' : table.paymentStatus === 'Unpaid'
                                }"
                            >
                            {{ table.paymentStatus }}
                            </span>
                        </td>
                        <td class="border p-4 text-center">
                            <div v-if="table.isLoadingOrders" class="text-gray-500">
                                Loading...
                            </div>
                            <div v-else-if="table.orderIdsText" class="text-sm">
                                {{ table.orderIdsText }}
                            </div>
                            <div v-else class="text-gray-400 italic">
                                Not fetched
                            </div>
                        </td>
                        <td class="border p-4 flex justify-center space-x-2">
                            <button
                                class="px-4 py-2 rounded text-white font-semibold transition hover:opacity-80"
                                :class="table.isOccupied ? 'bg-red-600' : 'bg-green-600'"
                                @click="toggleOccupancy(table)"
                            >
                            {{ table.occupied ? "Free" : "Occupy" }}
                            </button>

                            <button
                                class="px-4 py-2 bg-blue-600 text-white rounded font-semibold transition hover:opacity-80"
                                @click="showOrders(table)"
                                :disabled="table.isLoadingOrders"
                            >
                                <span v-if="table.isLoadingOrders">Loading...</span>
                                <span v-else>Refresh Orders</span>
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
