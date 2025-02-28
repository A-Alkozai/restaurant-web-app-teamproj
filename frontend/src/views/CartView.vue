<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue';

const cartItems = ref([]);
const orderPlaced = ref(false);
const orderTime = ref(null);
const elapsedTime = ref('00:00:00');
let timerInterval = null;

onMounted(() => {
  const savedCart = JSON.parse(localStorage.getItem('cart')) || [];
  cartItems.value = savedCart;

  const savedOrderTime = localStorage.getItem('orderTime');
  if (savedOrderTime) {
    orderPlaced.value = true;
    orderTime.value = new Date(savedOrderTime);
    startTimer();
  }
});

function startTimer() {
  timerInterval = setInterval(() => {
    const now = new Date();
    const diff = now - orderTime.value;
    const hours = Math.floor(diff / 3600000).toString().padStart(2, '0');
    const minutes = Math.floor((diff % 3600000) / 60000).toString().padStart(2, '0');
    const seconds = Math.floor((diff % 60000) / 1000).toString().padStart(2, '0');
    elapsedTime.value = `${hours}:${minutes}:${seconds}`;
  }, 1000);
}

onUnmounted(() => {
  if (timerInterval) clearInterval(timerInterval);
});

function placeOrder() {
  orderPlaced.value = true;
  orderTime.value = new Date();
  localStorage.setItem('orderTime', orderTime.value.toISOString());
  startTimer();
}

function removeItem(index) {
  cartItems.value.splice(index, 1);
  localStorage.setItem('cart', JSON.stringify(cartItems.value));
}

const totalPrice = computed(() => {
  return cartItems.value.reduce((total, item) => total + item.price * item.quantity, 0).toFixed(2);
});
</script>

<template>
  <div class="cart-view">
    <h1>Your Cart</h1>
    
    <div v-if="cartItems.length === 0" class="empty-cart">
      <p>Your cart is empty</p>
    </div>

    <div v-else>
      <ul class="cart-list">
        <li v-for="(item, index) in cartItems" :key="item.id" class="cart-item">
          <div class="item-details">
            <p class="item-name"><strong>{{ item.name }}</strong></p>
            <p>Price: £{{ item.price }}</p>
            <p>Quantity: {{ item.quantity }}</p>
          </div>
          <button @click="removeItem(index)" class="btn btn-danger">Remove</button>
        </li>
      </ul>

      <p class="total-price"><strong>Total Price: £{{ totalPrice }}</strong></p>
      <button @click="placeOrder" class="btn btn-primary">Place Order</button>

      <!-- Order Status Section -->
      <div v-if="orderPlaced" class="order-status">
        <h2>Order Status</h2>
        <p>Order placed at: {{ orderTime.toLocaleString() }}</p>
        <p>Time elapsed: {{ elapsedTime }}</p>
      </div>
    </div>
  </div>
</template>

<style scoped>
.cart-view {
  padding: 1.5rem;
  max-width: 600px;
  margin: auto;
  background: white;
  border-radius: var(--border-radius);
  box-shadow: var(--shadow);
}

h1 {
  text-align: center;
  margin-bottom: 1rem;
}

.empty-cart {
  text-align: center;
  font-size: 1.1rem;
  color: var(--dark);
}

.cart-list {
  list-style: none;
  padding: 0;
}

.cart-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 1rem;
  border-bottom: 1px solid #ddd;
}

.item-details {
  flex-grow: 1;
}

.item-name {
  font-size: 1.1rem;
}

.total-price {
  font-size: 1.2rem;
  font-weight: bold;
  margin-top: 1rem;
  text-align: center;
}

.btn {
  padding: 0.5rem 1rem;
  border-radius: var(--border-radius);
  cursor: pointer;
  transition: 0.2s;
}

.btn-danger {
  background-color: var(--danger);
  color: white;
  border: none;
}

.btn-danger:hover {
  background-color: #c82333;
}

.order-status {
  margin-top: 2rem;
  padding: 1rem;
  background-color: var(--light);
  border-radius: var(--border-radius);
  box-shadow: var(--shadow);
  text-align: center;
}
</style>
