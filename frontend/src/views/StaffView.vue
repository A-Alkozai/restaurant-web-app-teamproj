<script setup>
  import { ref, onMounted } from "vue";
  import axios from "@/utils/axios";
  import OrderList from "../components/OrderList.vue";
  import orderHistory from "../components/OrderHistory.vue";

  import AdminMenu from "../components/AdminMenu.vue";
import OrderHistory from "../components/OrderHistory.vue";


  const orders = ref([]);
  const section = ref('order');

  function notifyWaiters() {
    if (!isNaN(orderId)) {
      alert(`Waiters notified for order number: ${orderId}`);
      orderId = "";
    } else {
      alert("Please enter a valid order number.");
    }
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

    <div class="sections__header">
      <h3 class="sections__title" @click="section = 'order'">Orders</h3>
      <h3 class="sections__title" @click="section = 'orderHistory'">Order History</h3>
      <h3 class="sections__title" @click="section = 'adminMenuView'">Menu</h3>
    </div>

    <div class="sections__orders section" v-if="section == 'order'">
      <OrderList :orders="orders"></OrderList>
    </div>

    <div class="sections__orderHistory section" v-if="section == 'orderHistory'">
      <OrderHistory :orders="orders"></OrderHistory>
    </div>

    <div class="sections__adminMenuView section" v-if="section == 'adminMenuView'">
      <AdminMenu></AdminMenu>
    </div>
    
  </div>
</template>

<style scoped>
  .staff {
    text-align: center;
  }

  .sections__header {
    display: flex;
    column-gap: 1.5rem;
    border-bottom: 2px solid black;
    margin-bottom: 50px;
    padding: 10px;
    max-width: fit-content;
  }

  .sections__title {
    cursor: pointer;
  }
  
  .sections__title:hover {
    color: var(--secondary);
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
</style>
