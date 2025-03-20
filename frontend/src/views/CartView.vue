<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue';
import StripePaymentWidget from '@/components/StripePaymentWidget.vue';

// Reactive state for cart items
const cartItems = ref([]);

// Reactive state to track if an order has been placed
const orderPlaced = ref(false);

// Reactive state to store the time when the order was placed
const orderTime = ref(null);

// Reactive state to track elapsed time since the order was placed
const elapsedTime = ref('00:00:00');

// Variable to store the timer interval ID
let timerInterval = null;

// Reactive state to track whether to show the payment widget
const showPayment = ref(false);

// Reactive state to store the order ID
const orderId = ref(null);

// Load cart items from localStorage when the component mounts
onMounted(() => {
  const savedCart = JSON.parse(localStorage.getItem('cart')) || [];
  cartItems.value = savedCart;
});

// Function to start the timer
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

// Cleanup the timer when the component is unmounted
onUnmounted(() => {
  if (timerInterval) clearInterval(timerInterval);
});

// Function to place an order
async function placeOrder() {
  try {
    // Create the order first
    const response = await fetch('http://localhost:2800/api/addOrder', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        customerId: 1, // Replace with actual customer ID
        tableId: 1, // Replace with actual table ID
        orderItems: cartItems.value.reduce((acc, item) => {
          acc[item.id] = item.quantity;
          return acc;
        }, {}),
      }),
    });

    if (!response.ok) {
      throw new Error('Failed to place order.');
    }

    const order = await response.json();
    orderId.value = order.id;
    
    // Show payment widget
    showPayment.value = true;
  } catch (error) {
    console.error('Error placing order:', error);
    alert('Failed to place order. Please try again.');
  }
}

// Handle successful payment
const handlePaymentSuccess = async (paymentIntent) => {
  try {
    // Fetch the order timestamp and complete the order process
    const timestampResponse = await fetch(`http://localhost:2800/api/getOrderTimestamp/${orderId.value}`);
    if (!timestampResponse.ok) {
      throw new Error('Failed to fetch order timestamp');
    }

    const timestamp = await timestampResponse.json();

    // Update the order time and start the timer
    orderPlaced.value = true;
    orderTime.value = new Date(timestamp);
    startTimer();
    
    // Clear the cart
    cartItems.value = [];
    localStorage.setItem('cart', JSON.stringify([]));
    
    // Hide payment widget
    showPayment.value = false;
  } catch (error) {
    console.error('Error completing order:', error);
    alert('DEBUG: Payment successful but failed to complete order process.');
  }
};

// Function to remove an item from the cart
function removeItem(index) {
  cartItems.value.splice(index, 1);
  localStorage.setItem('cart', JSON.stringify(cartItems.value)); // Update localStorage
}

// Computed property to calculate the total price of items in the cart
const totalPrice = computed(() => {
  return cartItems.value.reduce((total, item) => total + item.price * item.quantity, 0).toFixed(2);
});
</script>

<template>
  <div class="cart-view">
    <h1>Your Cart</h1>

    <!-- Empty cart message -->
    <div v-if="cartItems.length === 0" class="empty-cart">
      <p>Your cart is empty</p>
    </div>

    <!-- Cart items and order details -->
    <div v-else>
      <!-- Show payment widget when ready for payment -->
      <div v-if="showPayment" class="payment-container">
        <h2>Complete Payment</h2>
        <StripePaymentWidget 
          :amount="Number(totalPrice)"
          :order-id="orderId"
          @payment-success="handlePaymentSuccess"
        />
        <button @click="showPayment = false" class="btn btn-secondary">
          Cancel Payment
        </button>
      </div>

      <!-- Show cart contents when not in payment mode -->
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

        <!-- Total price and place order button -->
        <p class="total-price"><strong>Total Price: £{{ totalPrice }}</strong></p>
        <button @click="placeOrder" class="btn btn-primary">Place Order</button>
      </div>

      <!-- Order status section -->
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

.payment-container {
  background: white;
  padding: 2rem;
  border-radius: var(--border-radius);
  box-shadow: var(--shadow);
  margin: 2rem 0;
}

.btn-secondary {
  background-color: #6c757d;
  color: white;
  border: none;
  margin-top: 1rem;
}

.btn-secondary:hover {
  background-color: #5a6268;
}
</style>