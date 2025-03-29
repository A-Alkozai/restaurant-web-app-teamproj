<script>
  export default {
    data() {
      return {
        orderId: '',
        orders: [
          { id: 101, tableId: 5, items: ['Tacos al Pastor', 'Chips & Salsa'], status: 'CONFIRMED' },
          { id: 102, tableId: 8, items: ['Enchiladas Verdes', 'Elote'], status: 'PREPARING' },
          { id: 103, tableId: 3, items: ['Tamales', 'Churros'], status: 'READY' },
          { id: 104, tableId: 7, items: ['Carne Asada', 'Mexican Rice'], status: 'CONFIRMED' },
          { id: 105, tableId: 4, items: ['Vegetarian Burrito', 'Street Corn Salad'], status: 'PREPARING' },
          { id: 106, tableId: 9, items: ['Chips & Salsa', 'Fresh Guacamole'], status: '' },
          { id: 107, tableId: 2, items: ['Flan', 'Tres Leches Cake'], status: 'SERVED' },
          { id: 108, tableId: 6, items: ['Sopapillas', 'Churros'], status: 'SERVED' },
          { id: 109, tableId: 1, items: ['Enchiladas Verdes', 'Refried Beans'], status: 'CANCELLED' }
        ],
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
          'status__none' : status === '',
          'status__confirmed': status === 'CONFIRMED',
          'status__preparing': status === 'PREPARING',
          'status__ready': status === 'READY',
          'status__served': status === 'SERVED',
          'status__completed': status === 'COMPLETED',
          'status__cancelled': status === 'CANCELLED',
        };
      }
    },
  };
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

    <!-- Key Table -->
    <div class="key">
      <h3 class="key__title">Key:</h3>
      <ul class="key__list">
        <div>
          <div class="key__element">
            <div class="key__icon status__none"></div>
            <li class="key__name">N/A</li>
          </div>
          <div class="key__element">
            <div class="key__icon status__confirmed"></div>
            <li class="key__name">Confirmed</li>
          </div>
          <div class="key__element">
            <div class="key__icon status__preparing"></div>
            <li class="key__name">Preparing</li>
          </div>
        </div>
        <div>
          <div class="key__element">
            <div class="key__icon status__ready"></div>
            <li class="key__name">Ready</li>
          </div>
          <div class="key__element">
            <div class="key__icon status__served"></div>
            <li class="key__name">Served</li>
          </div>
          <div class="key__element">
            <div class="key__icon status__cancelled"></div>
            <li class="key__name">Cancelled</li>
          </div>
        </div>
      </ul>
    </div>

    <!-- Orders List -->
    <div class="orders">
      <h2>Orders</h2>
      <div class="orders__list">
        <div class="orders__element" v-for="order in orders" :key="order.id" :class="setStatusClass(order.status)">
          <p><strong>Order ID:</strong> {{ order.id }}</p>
          <p><strong>Table:</strong> {{ order.tableId }}</p>
          <p><strong>Items:</strong> {{ order.items.join(', ') }}</p>
          <p><strong>Status:</strong> {{ order.status }}</p>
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

  .status__none {
    background-color: rgb(171, 173, 171);
  }

  .status__confirmed {
    background-color: rgb(16, 167, 217);
  }

  .status__preparing {
    background-color: rgb(167, 142, 241);
  }

  .status__ready {
    background-color: rgb(238, 134, 14);
  }
  
  .status__served {
    background-color: rgb(41, 206, 41);
  }

  .status__cancelled {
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