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
            orderIdsText: "Not fetched",
            waiter: "Unassigned"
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
        const response = await axios.get(`/order/getOrdersByTable/${tableId}`);
        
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
const toggleOccupancy = (table) => {
    table.occupied = !table.occupied;
};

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
    clearInterval(intervalId);
})

const resetTableSelection = () => {
    showTableInput.value = true;
    tableNumber.value = '';
};

const formatTime = (timestamp) => {
  if (!timestamp) return 'Unknown time';
  
  const date = new Date(timestamp);
  
  if (isNaN(date.getTime())) return 'Invalid date';
  
  return `${date.getHours().toString().padStart(2, '0')}:${date.getMinutes().toString().padStart(2, '0')} - ${date.getDate().toString().padStart(2, '0')}/${(date.getMonth() + 1).toString().padStart(2, '0')}/${date.getFullYear()}`;
};

const dismissAlert = async (alertId) => {
    try {
        console.log("Attempting to delete alert with ID:", alertId);
        
        const alert = alerts.value.find(a => a.id === alertId);
        if (alert) {
            alert.isProcessing = true;
        }
        
        await axios.delete(`/alerts/delete/${alertId}`);
        
        alerts.value = alerts.value.filter(a => a.id !== alertId);
    } catch (err) {
        console.error("Error dismissing alert:", err);
        console.error("Error details:", err.response?.data || err.message);
        error.value = "Failed to dismiss alert";
        
        const alert = alerts.value.find(a => a.id === alertId);
        if (alert) {
            alert.isProcessing = false;
        }
    }
};
</script>

<template>
    <div class="p-6">
        <h1 class="text-2xl font-bold mb-6 text-gray-800 text-center">Table Management</h1>
        <div class="overflow-x-auto bg-white shadow-md rounded-lg">
            <table class="w-full border-collapse">
                <thead class="bg-green-600 text-white text-lg">
                    <tr>
                        <th class="p-4 text-left">Table Number</th>
                        <th class="p-4 text-left">Seats</th>
                        <th class="p-4 text-left">Occupied</th>
                        <th class="p-4 text-left">Order Numbers</th>
                        <th class="p-4 text-left">Waiter</th>
                        <th class="p-4 text-center">Actions</th>
                    </tr>
                </thead>
                <tbody class="text-gray-700">
                    <tr v-for="table in tables" :key="table.id" class="hover:bg-gray-50 border-b border-gray-200">
                        <td class="p-4">{{ table.id }}</td>
                        <td class="p-4">{{ table.seats }}</td>
                        <td class="p-4">
                            <span 
                                class="px-3 py-1 rounded-full text-white text-sm font-medium"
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
                        <td class="p-4">
                            <select 
                                v-model="table.waiter" 
                                class="w-full p-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-green-500"
                            >
                                <option v-for="waiter in staffList" :key="waiter" :value="waiter">
                                    {{ waiter }}
                                </option>
                            </select>
                        </td>
                        <td class="p-4">
                            <div class="flex justify-center space-x-3">
                                <button
                                    class="inline-flex items-center px-4 py-2 rounded-lg text-sm font-medium shadow-sm transition-all duration-200 focus:outline-none focus:ring-2 focus:ring-offset-2"
                                    :class="table.occupied ? 
                                        'bg-red-100 text-red-700 hover:bg-red-200 focus:ring-red-500' : 
                                        'bg-green-100 text-green-700 hover:bg-green-200 focus:ring-green-500'"
                                    @click="toggleOccupancy(table)"
                                >
                                    {{ table.occupied ? "Free" : "Occupy" }}
                                </button>

                                <button
                                    class="inline-flex items-center px-4 py-2 rounded-lg text-sm font-medium shadow-sm bg-blue-100 text-blue-700 hover:bg-blue-200 transition-all duration-200 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
                                    @click="showOrders(table)"
                                    :disabled="table.isLoadingOrders"
                                >
                                    <span v-if="table.isLoadingOrders">Loading...</span>
                                    <span v-else>Refresh Orders</span>
                                </button>
                            </div>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
    <!-- Alert List here-->
    <div class="alerts-section p-6 bg-white shadow-md rounded-lg mt-6">
        <h2 class="text-xl font-bold mb-4 text-gray-800">Alerts</h2>
        <div v-if="isLoading" class="text-gray-500">Loading alerts...</div>
        <div v-else-if="error" class="text-red-500">{{ error }}</div>
        <div v-else-if="alerts.length === 0" class="text-gray-500 italic">
            No alerts at this time.
        </div>
        <div v-else class="alerts-grid">
            <div 
                v-for="(alert, index) in alerts" 
                :key="index" 
                class="alert-card"
                :class="{'alert-customer': alert.source === 'CUSTOMER', 'alert-waiter': alert.source === 'WAITER', 'alert-system': alert.source === 'SYSTEM'}"
            >
                <div class="alert-header">
                    <span class="table-number">Table {{ alert.tableNumber }}</span>
                    <span class="alert-status" :class="'status-' + alert.status.toLowerCase()">{{ alert.status }}</span>
                </div>
                <div class="alert-body">
                    {{ alert.description }}
                </div>
                <div class="alert-footer">
                    <span class="alert-time">{{ formatTime(alert.createdAt) }}</span>
                    <span class="alert-source">{{ alert.source }}</span>
                </div>
                <div class="alert-actions">
                    <button 
                        @click="dismissAlert(alert.id)" 
                        class="dismiss-button"
                        :disabled="isLoading || alert.isProcessing"
                    >
                        <span v-if="alert.isProcessing">Processing...</span>
                        <span v-else>Dismiss</span>
                    </button>
                </div>
            </div>
        </div>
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
                <AlertTableButton 
                    :tableNumber="parseInt(tableNumber)" 
                    @cancel="resetTableSelection" 
                />
            </div>
        </div>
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

/* Alert grid styling */
.alerts-grid {
  display: flex;
  flex-wrap: wrap;
  gap: 1rem;
  margin-top: 1rem;
}

.alert-card {
  flex: 0 0 calc(25% - 1rem);
  min-width: 250px;
  border-radius: 8px;
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
  padding: 1rem;
  display: flex;
  flex-direction: column;
  transition: transform 0.2s, box-shadow 0.2s;
}

.alert-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.15);
}

/* Alert card styling */
.alert-customer {
  background-color: #fff3cd;
  border-left: 4px solid #ffc107;
}

.alert-waiter {
  background-color: #d1e7dd;
  border-left: 4px solid #198754;
}

.alert-system {
  background-color: #cfe2ff;
  border-left: 4px solid #0d6efd;
}

.alert-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 0.5rem;
  font-weight: 600;
}

.table-number {
  font-size: 1.1rem;
  color: #333;
}

.alert-status {
  font-size: 0.8rem;
  padding: 0.2rem 0.5rem;
  border-radius: 12px;
  text-transform: uppercase;
}

.status-pending {
  background-color: #ffc107;
  color: #000;
}

.status-in_progress {
  background-color: #0dcaf0;
  color: #000;
}

.status-completed {
  background-color: #198754;
  color: #fff;
}

.status-cancelled {
  background-color: #dc3545;
  color: #fff;
}

.alert-body {
  flex-grow: 1;
  margin: 0.5rem 0;
  color: #555;
  font-size: 0.95rem;
}

.alert-footer {
  display: flex;
  justify-content: space-between;
  font-size: 0.8rem;
  color: #6c757d;
  margin-top: 0.5rem;
}

.alert-time {
  font-style: italic;
}

.alert-source {
  text-transform: lowercase;
}

.alert-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 0.5rem;
}

.dismiss-button {
    padding: 0.5rem 1rem;
    background-color: #dc3545;
    color: #fff;
    border: none;
    border-radius: 0.5rem;
    cursor: pointer;
    transition: all 0.2s;
    font-size: 0.875rem;
    font-weight: 500;
    box-shadow: 0 1px 2px rgba(0, 0, 0, 0.05);
}

.dismiss-button:hover {
    background-color: #c82333;
    transform: translateY(-1px);
}

.dismiss-button:disabled {
    opacity: 0.6;
    cursor: not-allowed;
    transform: none;
}

button {
    display: inline-flex;
    align-items: center;
    padding: 0.5rem 1rem;
    border-radius: 0.5rem;
    font-size: 0.875rem;
    font-weight: 500;
    transition: all 0.2s;
    box-shadow: 0 1px 2px rgba(0, 0, 0, 0.05);
}

button:focus {
    outline: none;
}

button:disabled {
    opacity: 0.6;
    cursor: not-allowed;
}
</style>

