<script>
  import { ref, onMounted } from "vue";
  import axios from "@/utils/axios";
  
  const orders = ref([]);
  const apiUrl = "http://localhost:2800/api/order";

  export default {
    data() {
      return {
        orderId: '',
        // dummyOrders: [
        //   { id: 101, table_id: 5, items: ['Tacos al Pastor', 'Chips & Salsa'], order_status: 'CONFIRMED' },
        //   { id: 102, table_id: 8, items: ['Enchiladas Verdes', 'Elote'], order_status: 'PREPARING' },
        //   { id: 103, table_id: 3, items: ['Tamales', 'Churros'], order_status: 'READY' },
        //   { id: 104, table_id: 7, items: ['Carne Asada', 'Mexican Rice'], order_status: 'CONFIRMED' },
        //   { id: 105, table_id: 4, items: ['Vegetarian Burrito', 'Street Corn Salad'], order_status: 'PREPARING' },
        //   { id: 106, table_id: 9, items: ['Chips & Salsa', 'Fresh Guacamole'], order_status: '' },
        //   { id: 107, table_id: 2, items: ['Flan', 'Tres Leches Cake'], order_status: 'SERVED' },
        //   { id: 108, table_id: 6, items: ['Sopapillas', 'Churros'], order_status: 'SERVED' },
        //   { id: 109, table_id: 1, items: ['Enchiladas Verdes', 'Refried Beans'], order_status: 'CANCELLED' }
        // ],
      };
    },
    methods: {
      notifyWaiters() {
        if (!isNaN(this.orderId)) {
          alert(`Waiters notified for order number: ${this.orderId}`);
          this.orderId = '';
        } else {
          alert('Please enter a valid order number.');
        }
      },
      setStatusClass(status) {
        return {
          'status--none' : status === '',
          'status--confirmed': status === 'CONFIRMED',
          'status--preparing': status === 'PREPARING',
          'status--ready': status === 'READY',
          'status--served': status === 'SERVED',
          'status--completed': status === 'COMPLETED',
          'status--cancelled': status === 'CANCELLED',
        };
      },
      async fetchOrders() {
        try {
          const response = await axios.get(apiUrl + "/getAllOrders");
          orders.value = response.data;
          singleOrder = orders[0];
        } catch (error) {
          console.error("Error fetcçhing orders:", error);
          alert("Error fetching orders:", error);
        }
      }
    },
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
      <p>Role: </p>
      <select>
        <option value="admin">Admin</option>
        <option value="kitchen">Kitchen</option>
        <option value="waiter">Waiter</option>
      </select>
    </div>

    <!-- Notify Waiters Section -->
    <div class="notify__waiter">
      <input v-model="orderId" type="text" placeholder="Order ID"/>
      <button @click="notifyWaiters">Notify Waiters</button>
    </div>

    <!-- Fetch Order Testing Button -->
    <div class="notify__waiter">
      <button @click="fetchOrders">Fetch Orders</button>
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
        <div class="orders__element" v-for="order in orders" :key="order.id" :class="setStatusClass(order.order_status)">
          <p><strong>Order ID:</strong> {{ order.id }}</p>
          <p><strong>Table: </strong> {{ order.table_id }}</p>
          <!-- <p><strong>Items:</strong> {{ order.items.join(', ') }}</p> -->
          <p><strong>Status:</strong> {{ order.order_status }}</p>
          <div class="orders__footer">
            <button class="orders__button">Edit</button>
            <button class="orders__button">Cancel</button>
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