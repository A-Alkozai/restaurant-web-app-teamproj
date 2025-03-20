<template>
  <div class="staff-page">
    <h1>Staff Page</h1>

    <!-- Role Selector -->
    <div class="role-selector">
      <label for="role">Role: </label>
      <select id="role" v-model="selectedRole">
        <option value="Admin">Admin</option>
        <option value="Kitchen">Kitchen</option>
        <option value="Waiter">Waiter</option>
      </select>
    </div>

    <!-- Notify Waiters Section -->
    <div class="notify-section">
      <button @click="notifyWaiters">Notify Waiters</button>
      <input v-model="orderNumber" type="text" placeholder="Order Number" />
    </div>

    <!-- Orders List -->
    <div class="orders-container">
      <h2>Orders</h2>
      <div class="orders-list">
        <div v-for="order in orders" :key="order.id" class="order-item">
          <p><strong>Order ID:</strong> {{ order.id }}</p>
          <p><strong>Table:</strong> {{ order.table_id }}</p>
          <p><strong>Items:</strong> {{ order.items.join(', ') }}</p>
          <p><strong>Status:</strong> {{ order.status }}</p>
        </div>
      </div>
    </div>

  </div>
    
</template>

<script>
  export default {
    data() {
      return {
        orders: [
          { id: 101, table_id: 5, items: ['Tacos al Pastor', 'Chips & Salsa'], status: 'CONFIRMED' }
        ],
      };
    },
    methods: {
      notifyWaiters() {
        if (this.orderNumber.trim()) {
          alert(`Waiters notified for order number: ${this.orderNumber}`);
          this.orderNumber = '';
        } else {
          alert('Please enter a valid order number.');
        }
      },
    },
  };
</script>

<style scoped>

  .staff-page {
    text-align: center;
  }

  .role-selector {
    margin-bottom: 20px;
  }

  .notify-section {
    margin-bottom: 20px;
  }

  .orders-container {
    margin-top: 20px;
    background-color: rgb(238, 238, 238);
    border-radius: 20px;
    border: 2px solid black;
  }

  .orders-list {
    margin-top: 15px;
    padding: 20px;
    display: flex;
    flex-direction: column;
    gap: 10px;
  }

  .order-item {
    border: 2px solid black;
    padding-bottom: 10px;
    width: 400px;
  }
  
</style>