<template>
  <div class="staff-page">
    <h1>Staff Page</h1>

    <!-- Role Selector -->
    <div class="role-selector">
      <p>Role: </p>
      <select id="role">
        <option value="admin">Admin</option>
        <option value="kitchen">Kitchen</option>
        <option value="waiter">Waiter</option>
      </select>
    </div>

    <!-- Notify Waiters Section -->
    <div class="notify-section">
      <input v-model="orderNumber" type="text" placeholder="Order ID"/>
      <button @click="notifyWaiters">Notify Waiters</button>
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
        { id: 101, table_id: 5, items: ['Tacos al Pastor', 'Chips & Salsa'], status: 'CONFIRMED' },
        { id: 102, table_id: 8, items: ['Enchiladas Verdes', 'Elote'], status: 'PREPARING' },
        { id: 103, table_id: 3, items: ['Tamales', 'Churros'], status: 'READY' },
        { id: 104, table_id: 7, items: ['Carne Asada', 'Mexican Rice'], status: 'CONFIRMED' },
        { id: 105, table_id: 4, items: ['Vegetarian Burrito', 'Street Corn Salad'], status: 'PREPARING' },
        { id: 106, table_id: 9, items: ['Chips & Salsa', 'Fresh Guacamole'], status: 'READY' },
        { id: 107, table_id: 2, items: ['Flan', 'Tres Leches Cake'], status: 'SERVED' },
        { id: 108, table_id: 6, items: ['Sopapillas', 'Churros'], status: 'COMPLETED' },
        { id: 109, table_id: 1, items: ['Enchiladas Verdes', 'Refried Beans'], status: 'CANCELLED' }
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

  .notify-section {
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
    flex-direction: row;
    flex-wrap: wrap;
    gap: 10px;
    justify-content: center;
  }

  .order-item {
    border: 2px solid black;
    padding-bottom: 10px;
    width: 350px;
  }
  
</style>