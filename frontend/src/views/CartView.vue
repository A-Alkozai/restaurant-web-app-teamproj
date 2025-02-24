<script setup>
import { ref, computed, onMounted } from 'vue';

const cartItems = ref([]);
const orderPlaced = ref(false); 
const orderTime = ref(null); 

onMounted(() => {
  const savedCart = JSON.parse(localStorage.getItem('cart')) || [];
  cartItems.value = savedCart;

  const savedOrderTime = localStorage.getItem('orderTime');
  if (savedOrderTime) {
    orderPlaced.value = true;
    orderTime.value = new Date(savedOrderTime);
  }
});

// Place the order
function placeOrder() {
  orderPlaced.value = true;
  orderTime.value = new Date(); // Set the order time to the current time
  localStorage.setItem('orderTime', orderTime.value.toISOString()); // Save the order time in localStorage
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
</style>