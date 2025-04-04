<script setup>
  import { ref, onMounted } from "vue";
  import axios from "@/utils/axios";
  import OrderList from "../components/OrderList.vue";
  import AdminMenu from "../components/AdminMenu.vue";
  import OrderHistory from "../components/OrderHistory.vue";


  const orders = ref([]);
  const section = ref('order');
  const showMessage = ref(false);
  const message = ref('');
  const orderNumber = ref('');

  async function notifyWaiters() {
    if (!isNaN(orderNumber.value)) {
      try {
        const order = orders.value.find(order => order.id === parseInt(orderNumber.value));
        const response = await axios.post('alerts/waiter', {
          tableNumber: order.tableId,
          message: `Order Ready to Serve #${orderNumber.value}`
        });
        
        message.value = `Waiters notified for Order #${orderNumber.value}`;
        showMessage.value = true;
        orderNumber.value = "";
        setTimeout(() => {
          showMessage.value = false;
        }, 2000);
      } catch (error) {
        console.error('Error details:', error);
        alert("Failed to notify waiters.");
      }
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

    <!-- Notify Waiters Section -->
    <div class="notify__waiter">
      <input v-model="orderNumber" type="text" placeholder="Order #" />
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
    
    <p v-if="showMessage" class="cart-message">{{ message }}</p>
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

  .notify__waiter {
    margin-block: 20px;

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

  .cart-message {
    position: fixed;
    inset: 0px;
    height: 3rem;
    width: fit-content;
    margin: auto;
    background-color: #4CAF50;
    color: white;
    padding: 10px 10px;
    text-align: center;
    border-radius: 5px;
    z-index: 2;
    box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.3);
  }
</style>
