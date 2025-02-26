<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue';

const cartItems = ref([]);
const orderPlaced = ref(false); // Tracks if an order has been placed
const orderTime = ref(null); // Stores the time when the order was placed
const elapsedTime = ref('00:00:00'); // Tracks the elapsed time since the order was placed
let timerInterval = null; // Stores the interval ID for the timer

// Load cart items and order status from localStorage on component mount
onMounted(() => {
  const savedCart = JSON.parse(localStorage.getItem('cart')) || [];
  cartItems.value = savedCart;

  const savedOrderTime = localStorage.getItem('orderTime');
  if (savedOrderTime) {
    orderPlaced.value = true;
    orderTime.value = new Date(savedOrderTime);
    startTimer(); // Start the timer if an order was previously placed
  }
});

// Start the timer when the order is placed
function startTimer() {
  timerInterval = setInterval(() => {
    const now = new Date();
    const diff = now - orderTime.value; // Calculate the time difference in milliseconds
    const hours = Math.floor(diff / 3600000).toString().padStart(2, '0'); // Convert to hours
    const minutes = Math.floor((diff % 3600000) / 60000).toString().padStart(2, '0'); // Convert to minutes
    const seconds = Math.floor((diff % 60000) / 1000).toString().padStart(2, '0'); // Convert to seconds
    elapsedTime.value = `${hours}:${minutes}:${seconds}`; // Update the elapsed time
  }, 1000); // Update every second
}

// Stop the timer when the component is unmounted
onUnmounted(() => {
  if (timerInterval) {
    clearInterval(timerInterval);
  }
});

// Place the order
function placeOrder() {
  orderPlaced.value = true;
  orderTime.value = new Date(); // Set the order time to the current time
  localStorage.setItem('orderTime', orderTime.value.toISOString()); // Save the order time in localStorage
  startTimer(); // Start the timer
}

// Remove an item from the cart
function removeItem(index) {
  cartItems.value.splice(index, 1);
  localStorage.setItem('cart', JSON.stringify(cartItems.value));
}

// Compute the total price
const totalPrice = computed(() => {
  return cartItems.value.reduce((total, item) => total + item.price * item.quantity, 0).toFixed(2);
});
</script>

<template>
  <div class="cart-view">
    <h1>Your Cart</h1>
    <div v-if="cartItems.length === 0">
      <p>Your cart is empty</p>
    </div>
    <div v-else>
      <ul>
        <li v-for="(item, index) in cartItems" :key="item.id" class="cart-item">
          <p><strong>{{ item.name }}</strong></p>
          <p>Price: £{{ item.price }}</p>
          <p>Quantity: {{ item.quantity }}</p>
          <button @click="removeItem(index)">Remove Item</button>
        </li>
      </ul>
      <p><strong>Total Price: £{{ totalPrice }}</strong></p>
      <button @click="placeOrder" class="btn btn-primary">Place Order</button>

      <!-- Timer Section -->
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
  padding: 1rem;
}

.cart-item {
  border-bottom: 1px solid #ddd;
  padding: 1rem 0;
}

.btn-primary {
  background-color: var(--primary);
  color: white;
  padding: 0.75rem 1.5rem;
  border: none;
  border-radius: var(--border-radius);
  cursor: pointer;
  font-size: 1rem;
  margin-top: 1rem;
}

.btn-primary:hover {
  background-color: #0056b3;
}

.order-status {
  margin-top: 2rem;
  padding: 1rem;
  background-color: var(--light);
  border-radius: var(--border-radius);
}
</style>