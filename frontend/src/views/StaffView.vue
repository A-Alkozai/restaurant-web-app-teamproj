<script setup>
import { ref, onMounted } from "vue";
import axios from "@/utils/axios";

const orders = ref([]);
const orderTimes = ref([])
let orderId = "";

function notifyWaiters() {
  if (!isNaN(orderId)) {
    alert(`Waiters notified for order number: ${orderId}`);
    orderId = "";
  } else {
    alert("Please enter a valid order number.");
  }
}

function setStatusClass(status) {
  return {
    "status--none": status === "AWAITING_CONFIRMATION",
    "status--confirmed": status === "CONFIRMED",
    "status--preparing": status === "PREPARING",
    "status--ready": status === "READY",
    "status--served": status === "SERVED",
    "status--completed": status === "COMPLETED",
    "status--cancelled": status === "CANCELLED",
  };
}

const fetchOrders = async () => {
  try {
    const response = await axios.get(`/order/getAllOrders`);
    orders.value = response.data;
  } catch (error) {
    console.error("Error fetching orders:", error);
    alert("Error fetching orders!");
  }
};

const convertEpochTime = (epochTime) => {
  return new Date(epochTime).toLocaleString();
}

const updateStatus = async (order, status) => {
  if (confirm("Are you sure you want to update the status?") == true) {
    order.orderStatus = status;
    try {
      await axios.put(`order/updateStatus/${order.id}`, { status: order.orderStatus });
      alert("Order status updated successfully.");
    } catch (error) {
      console.error("Error updating order status:", error);
      alert("Error updating order!");
    }
  }
}

onMounted(() => {
  fetchOrders();
});
</script>

<template>
  <div class="staff">
    <h1>Staff Page</h1>

    <!-- Role Selector -->
    <div class="roles">
      <p>Role:</p>
      <select>
        <option value="admin">Admin</option>
        <option value="kitchen">Kitchen</option>
        <option value="waiter">Waiter</option>
      </select>
    </div>

    <!-- Notify Waiters Section -->
    <div class="notify__waiter">
      <input v-model="orderId" type="text" placeholder="Order ID" />
      <button @click="notifyWaiters">Notify Waiters</button>
    </div>

    <!-- Key Table -->
    <div class="key">
      <h3 class="key__title">Key:</h3>
      <ul class="key__list">
        <div>
          <div class="key__element">
            <div class="key__icon status--none"></div>
            <li class="key__name">N/A</li>
          </div>
          <div class="key__element">
            <div class="key__icon status--confirmed"></div>
            <li class="key__name">Confirmed</li>
          </div>
          <div class="key__element">
            <div class="key__icon status--preparing"></div>
            <li class="key__name">Preparing</li>
          </div>
        </div>
        <div>
          <div class="key__element">
            <div class="key__icon status--ready"></div>
            <li class="key__name">Ready</li>
          </div>
          <div class="key__element">
            <div class="key__icon status--served"></div>
            <li class="key__name">Served</li>
          </div>
          <div class="key__element">
            <div class="key__icon status--cancelled"></div>
            <li class="key__name">Cancelled</li>
          </div>
        </div>
      </ul>
    </div>

    <!-- Orders List -->
    <div class="orders">
      <h2>Orders</h2>
      <div class="orders__list">
        <div
          class="orders__element"
          v-for="order in orders"
          :key="order.id"
          :class="setStatusClass(order.orderStatus)"
        >
          <p><strong>Order ID:</strong> {{ order.id }}</p>
          <p><strong>Table: </strong> {{ order.tableId }}</p>
          <p><strong>Status:</strong> {{ order.orderStatus }}</p>
          <p><strong>Order Time:</strong> 
            {{ convertEpochTime(order.orderTimestamp) }} 
          </p>
          <!-- Buttons for Orders -->
          <div class="orders__footer">
            <button 
              v-if="order.orderStatus == 'AWAITING_CONFIRMATION'" 
              @click="updateStatus(order, 'CONFIRMED')" 
              class="orders__button"
            >Confirm
            </button>
            <button 
              v-if="order.orderStatus == 'CONFIRMED'" 
              @click="updateStatus(order, 'PREPARING')" 
              class="orders__button"
            >Prepare
            </button>
            <button 
              v-if="order.orderStatus == 'PREPARING'" 
              @click="updateStatus(order, 'READY')" 
              class="orders__button"
            >Ready
            </button>
            <button 
            v-if="order.orderStatus == 'READY'" 
            @click="updateStatus(order, 'SERVED')" 
            class="orders__button"
            >Served
            </button>
            <button 
              v-if="order.orderStatus != 'CANCELLED' 
              && order.orderStatus != 'SERVED'"
              @click="updateStatus(order, 'CANCELLED')" 
              class="orders__button"
            >Cancel
            </button>
            <button 
              v-if="order.orderStatus == 'CANCELLED'"
              class="orders__button"
            >Edit
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.staff {
  text-align: center;
}

.roles {
  display: flex;
  justify-content: center;
  margin-block: 1rem;
  font-size: 1.2rem;
  column-gap: 0.4rem;

  select {
    font-size: 1rem;
    border: 1px solid rgb(0, 0, 0, 0.4);
  }
}

.notify__waiter {
  margin-bottom: 20px;

  button {
    font-size: 1rem;
    color: white;
    padding: 0.6rem 0.8rem;
    border: 1.5px solid rgb(0, 0, 0);
    background-color: var(--secondary);
    cursor: pointer;
  }

  button:hover {
    background-color: #3aa076;
  }

  input {
    font-size: 1rem;
    padding: 0.6rem 0.8rem;
    border: 1.5px solid rgb(0, 0, 0);
    border-right: none;
    background-color: rgba(0, 0, 0, 0.15);
    max-width: 90px;
    text-align: center;
  }
}

.key {
  border: 2px solid black;
  background-color: rgba(0, 0, 0, 0.1);
  border-radius: 10px;
  max-width: fit-content;
  padding: 1rem;
  text-align: start;
}

.key__list {
  display: flex;
  column-gap: 1.5rem;
  list-style-type: none;
}

.key__title {
  text-decoration: underline;
  margin-bottom: 0.5rem;
}

.key__element {
  display: flex;
  align-items: center;
  column-gap: 0.5rem;
}

.key__icon {
  height: 15px;
  width: 15px;
  border-radius: 100%;
  border: 2px solid black;
}

.status--none {
  background-color: rgb(171, 173, 171);
}

.status--confirmed {
  background-color: rgb(16, 167, 217);
}

.status--preparing {
  background-color: rgb(167, 142, 241);
}

.status--ready {
  background-color: rgb(238, 134, 14);
}

.status--served {
  background-color: rgb(41, 206, 41);
}

.status--cancelled {
  background-color: rgb(238, 14, 14);
}

.orders {
  margin-top: 20px;
  background-color: rgb(238, 238, 238);
  border-radius: 20px;
  border: 2px solid black;
}

.orders__list {
  margin-top: 15px;
  padding: 20px;
  display: flex;
  flex-direction: row;
  flex-wrap: wrap;
  gap: 10px;
  justify-content: center;
}

.orders__element {
  border: 2px solid black;
  padding-bottom: 10px;
  width: 350px;
  color: black;
}

.orders__footer {
  display: flex;
  justify-content: center;
  column-gap: 1rem;
  margin-top: 0.5rem;
}

.orders__button {
  font-size: 1rem;
  padding: 0.3rem 0.5rem;
  border: 1.5px solid rgb(0, 0, 0);
  border-radius: 5px;
  cursor: pointer;
}

.orders__button:hover {
  background-color: rgb(154, 152, 152);
}
</style>
