<script setup>
import { ref, onMounted, onUnmounted } from "vue";
import axios from "@/utils/axios";
import AlertTableButton from '@/components/AlertTableButton.vue';

const tableNumber = ref('');
const showTableInput = ref(true);

const handleTableNumberSubmit = () => {
  if (tableNumber.value) {
    showTableInput.value = false;
  }
};

const tables = ref([]);
const alerts = ref([]);
const staffList = ref(["Unassigned", "John Doe", "Jane Smith", "Emily Johnson", "Michael Brown", "Sarah Wilsom"]);
const isLoading = ref(false);
const error = ref(null);

const fetchTables = async (table) => {
    try{
        isLoading.value = true;
        error.value = null;

        const response = await axios.get ("/getTables");

        tables.value = response.data.map(table => ({
            id: table.id,
            seats: table.seats,
            occupied: table.isOccupied,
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
/* Toggle Occupancy Function for table status */
const toggleOccupancy = async (table) => {
    try {
        /* New endpoint needs to be made in the Table Controller to update Occupied status of the table*/
        await axios.post(`/updateTable/{tableid}`, { isOccupied: !table.isOccupied });
        table.isOccupied = !table.isOccupied;
    } catch(err) {
        console.error("Error updating occupancy:", err);
        error.value = "Failed to update table occupancy";
    }
};
/* Fetch alerts function here - fails to fetch from endpoint*/
const fetchAlerts = async () => {
    try{
        const response = await axios.get('alerts/getAlerts');
        alerts.value = response.data;
    } catch (err){
        error.value = "Failed to fetch alerts.";
    } finally{
        isLoading.value = false;
    }
};

onMounted(fetchTables);

let intervalId;
onMounted(() => {
    fetchAlerts();
    intervalId = setInterval(fetchAlerts, 5000); //Auto-refresh alerts every 5 seconds
});

onUnmounted (() =>{
    clearInterval(intervalId); //Cleanup for when component is unmounted
})
</script>

<template>
    <div class="p-6">
        <h1 class="text-2xl font-bold mb-6 text-gray-800 text-center">Table Management</h1>
        <div class="overflow-x-auto bg-white shadow-md rounded-lg">
            <table class="w-full border-collapse">
                <thead class="bg-green-600 text-white text-lg">
                    <tr>
                        <th class="border p-4">Table ID</th>
                    <th class="border p-4">Seats</th>
                    <th class="border p-4">User ID</th>
                    <th class="border p-4">Occupied</th>
                    <th class="border p-4">Order IDs</th>
                    <th class="border p-4 text-center">Actions</th>
                    </tr>
                </thead>
                <tbody class="text-gray-700">
                    <tr v-for="table in tables" :key="table.id" class="hover:bg-gray-100 transition">
                        <td class="border p-4 text-center">{{ table.id }}</td>
                        <td class="border p-4 text-center">{{ table.seats }}</td>
                        <td class="border p-4 text-center">{{ table.userId || 'N/A' }}</td>
                        <td class="border p-4 text-center">
                            <span 
                                class="px-3 py-1 rounded text-white text-sm font-semibold"
                                :class="table.occupied ? 'bg-red-500' : 'bg-green-500'"
                            >
                            {{ table.occupied ? "Occupied" : "Available" }}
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
                        
                        <!-- Toggle Occupancy Button Here-->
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
    <!-- Alert List here-->
    <div>
        <h2> Alerts </h2>
        <div v-if="isLoading">Loading alerts...</div>
        <div v-else-if="error"> {{ error }}</div>
        <ul v-else>
            <li v-for="(alert,index) in alerts" :key="index">
                <strong> Table {{ alert.tableNumber }}</strong>: {{ alert.description }} 
            </li>
        </ul>
    </div>

    <!--Alert Table Button Here-->
    <h2 class="text-2xl font-semibold mb-4 text-gray-600 text-center">Add alert</h2>
        <div class="waiter-section">
            <div v-if="showTableInput" class="table-input-container">
                <input 
                    type="number" 
                    v-model="tableNumber" 
                    placeholder="Enter Table Number"
                    min="1"
                    class="table-input"
                />
                <button 
                @click="handleTableNumberSubmit"
                :disabled="!tableNumber"
                class="btn btn-primary"
                >
                Confirm Table
                </button>
            </div>
            <div v-else>
                <p class="table-display">Table {{ tableNumber }}</p>
                <!-- Use the new AlertTableButton component here -->
                <AlertTableButton :tableNumber="parseInt(tableNumber)" />
            </div>
        </div>
        <!-- Error alert if fetch fails -->
        <div v-if="error" class="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
            {{ error }}
        </div>
        
</template>

<style scoped>
table {
  border-collapse: collapse;
  width: 100%;
  table-layout: auto !important;
  word-wrap: break-word;
}
td{
    padding: 24px;
    text-align:center;
    border-bottom: 1px solid rgb(224,242,237);
}
.header-item {
    padding: 30px 20px;
    font-size: 12px;
    background-color: rgb(224,242,237);
    text-transform: uppercase;
}
.table-rows:nth-child(odd){
    background-color: rgb(250,250,250);
}
.table-rows:nth-child(n):hover{
    background-color: rgb(244,246,245)
}
th {
  text-transform: uppercase;
}
p {
  text-align: center;
}
</style>

