<script setup>
import { ref, onMounted } from 'vue';
import axios from '@/utils/axios';

const orders = ref([]);
const menuItems = ref({});
const loading = ref(true);
const error = ref(null);

const convertEpochTime = (epochTime) => {
  return new Date(epochTime * 1000).toLocaleString();
};

const getTimeSince = (epochTime) => {
  const orderDate = new Date(epochTime * 1000);
  const now = new Date();
  const diffMs = now - orderDate;
  
  const diffMins = Math.floor(diffMs / 60000);
  if (diffMins < 60) {
    return `${diffMins} minute${diffMins !== 1 ? 's' : ''} ago`;
  }
  
  const diffHours = Math.floor(diffMins / 60);
  if (diffHours < 24) {
    return `${diffHours} hour${diffHours !== 1 ? 's' : ''} ago`;
  }
  
  const diffDays = Math.floor(diffHours / 24);
  return `${diffDays} day${diffDays !== 1 ? 's' : ''} ago`;
};

const getItemName = (itemId) => {
  return menuItems.value[itemId]?.name || `Item #${itemId}`;
};

const calculateOrderTotal = (orderItems) => {
  let total = 0;
  for (const [itemId, quantity] of Object.entries(orderItems)) {
    const price = menuItems.value[itemId]?.price || 0;
    total += price * quantity;
  }
  return total.toFixed(2);
};

const fetchMenuItems = async () => {
  try {
    const response = await axios.get('menu/getMenu');
    menuItems.value = response.data.reduce((acc, item) => {
      acc[item.id] = item;
      return acc;
    }, {});
  } catch (err) {
    console.error('Error fetching menu items:', err);
  }
};

const fetchOrders = async () => {
  loading.value = true;
  error.value = null;
  
  try {
    const response = await axios.get('customer/orders');
    orders.value = response.data;
  } catch (err) {
    console.error('Error fetching orders:', err);
    error.value = 'Failed to load your orders. Please try again later.';
  } finally {
    loading.value = false;
  }
};

onMounted(async () => {
  await fetchMenuItems();
  await fetchOrders();
});
</script>

<template>
  <div class="my-orders">
    <h1>My Orders</h1>
    
    <div v-if="loading" class="loading">
      Loading your orders...
    </div>
    
    <div v-else-if="error" class="error">
      {{ error }}
    </div>
    
    <div v-else-if="orders.length === 0" class="no-orders">
      You haven't placed any orders yet.
    </div>
    
    <div v-else class="orders-list">
      <div v-for="order in orders" :key="order.id" class="order-card">
        <div class="order-header">
          <h3>Order #{{ order.id }}</h3>
          <span class="order-time">{{ getTimeSince(order.orderTimestamp) }}</span>
        </div>
        
        <div class="order-details">
          <p class="order-date">Placed on: {{ convertEpochTime(order.orderTimestamp) }}</p>
          <p class="order-status" :class="order.orderStatus.toLowerCase()">
            Status: {{ order.orderStatus }}
          </p>
          <p class="order-table">Table: {{ order.tableId }}</p>
        </div>
        
        <div class="order-items">
          <h4>Items:</h4>
          <ul>
            <li v-for="(quantity, itemId) in order.orderItems" :key="itemId">
              {{ getItemName(itemId) }} x {{ quantity }}
            </li>
          </ul>
        </div>
        
        <div class="order-total">
          <p>Total: £{{ order.totalPrice ? order.totalPrice.toFixed(2) : calculateOrderTotal(order.orderItems) }}</p>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.my-orders {
  max-width: 800px;
  margin: 0 auto;
}

h1 {
  margin-bottom: 2rem;
  color: var(--primary);
}

.loading, .error, .no-orders {
  text-align: center;
  padding: 2rem;
  background-color: var(--light);
  border-radius: var(--border-radius);
}

.error {
  color: #e74c3c;
}

.orders-list {
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
}

.order-card {
  background-color: white;
  border-radius: var(--border-radius);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  padding: 1.5rem;
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1rem;
  padding-bottom: 0.5rem;
  border-bottom: 1px solid var(--light);
}

.order-time {
  color: #7f8c8d;
  font-size: 0.9rem;
}

.order-details {
  margin-bottom: 1rem;
}

.order-status {
  font-weight: bold;
}

.order-status.confirmed {
  color: #3498db;
}

.order-status.preparing {
  color: #f39c12;
}

.order-status.ready {
  color: #2ecc71;
}

.order-status.delivered {
  color: #27ae60;
}

.order-status.cancelled {
  color: #e74c3c;
}

.order-items {
  margin-bottom: 1rem;
}

.order-items ul {
  list-style-type: none;
  padding-left: 1rem;
}

.order-items li {
  margin-bottom: 0.5rem;
}

.order-total {
  font-weight: bold;
  text-align: right;
  font-size: 1.1rem;
}
</style> 