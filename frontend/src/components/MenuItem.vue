<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';

const props = defineProps({
  id: { type: Number, required: true },
  name: { type: String, required: true },
  description: { type: String, required: true },
  price: { type: Number, required: true },
  imageUrl: { type: String, required: true },
  calories: { type: Number, required: true },
  protein: { type: Number, required: true },
  carbs: { type: Number, required: true },
  fat: { type: Number, required: true },
  allergens: { type: Array, required: true },
  dietary: { type: Array, required: true },
  category: { type: String, required: true}
});

let showNutritionalInfo = ref(false);
let showMessage = ref(false);
let message = ref('');
const router = useRouter();

function addToCart() {
  const cartItem = {
    id: props.id,
    name: props.name,
    price: props.price,
    quantity: 1,
  };

  let cart = JSON.parse(localStorage.getItem('cart')) || [];
  const existingItem = cart.find(item => item.id === props.id);
  if (existingItem) {
    existingItem.quantity += 1;
  } else {
    cart.push(cartItem);
  }

  localStorage.setItem('cart', JSON.stringify(cart));

  message.value = `${props.name} added to cart!`;
  showMessage.value = true;
  
  setTimeout(() => {
    showMessage.value = false;
  }, 1000);
}
</script>

<template>
  <p v-if="showMessage" class="cart-message">{{ message }}</p>
  <div class="menu-card">
    <div class="card-image">
      <img :src="props.imageUrl" :alt="props.name" class="food-image">
    </div>

    <div class="card-content">
      <h2 class="food-name">{{ props.name }}</h2>
      <p class="category">{{ props.category }}</p>
      <p class="food-description">{{ props.description }}</p>
      <span>  {{ props.dietary.join(', ') }} </span>
      <div class="nutrition-toggle" @click="showNutritionalInfo = !showNutritionalInfo">
        {{ showNutritionalInfo ? 'Hide Nutrition ▲' : 'Show Nutrition ▼' }}
      </div>
      <transition name="slide">
        <div v-if="showNutritionalInfo" class="nutrition-info">
          <div class="nutrition-grid">
            <div class="nutrition-item">
              <span class="nutrition-label">Calories: </span>
              <span class="nutrition-value">{{ props.calories }}</span>
              <span class="nutrition-label"> Kcal</span>
            </div>
            <div class="nutrition-item">
              <span class="nutrition-label">Protein: </span>
              <span class="nutrition-value">{{ props.protein }}</span>
              <span class="nutrition-label">g</span>
            </div>
            <div class="nutrition-item">
              <span class="nutrition-label">Carbs: </span>
              <span class="nutrition-value">{{ props.carbs }}</span>
              <span class="nutrition-label">g</span>
            </div>
            <div class="nutrition-item">
              <span class="nutrition-label">Fat: </span>
              <span class="nutrition-value">{{ props.fat }}</span>
              <span class="nutrition-label">g</span>
            </div>
          </div>
          <span> <strong>Allergens: </strong> {{ props.allergens.join(', ') }} </span>
        </div>
      </transition>

      <div class="card-footer">
        <span class="price">£{{ props.price }}</span>
        <button @click="addToCart" class="btn btn-primary">Add to Cart</button>
      </div>
    </div>
  </div>
  
</template>

<style scoped>
.menu-card {
  background: white;
  border-radius: var(--border-radius);
  box-shadow: var(--shadow);
  overflow: hidden;
  transition: transform 0.2s;
  display: flex;
  flex-direction: column;
  height: 100%;
}

.menu-card:hover {
  transform: translateY(-5px);
}

.food-image {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.diet-badges {
  position: absolute;
  top: 1rem;
  right: 1rem;
  display: flex;
  gap: 0.5rem;
}

.badge {
  padding: 0.25rem 0.75rem;
  border-radius: 20px;
  font-size: 0.8rem;
  font-weight: 500;
}

.card-content {
  padding: 1.5rem;
  flex: 1;
  display: flex;
  flex-direction: column;
}

.food-name {
  margin-bottom: 0.75rem;
  color: var(--primary);
}

.food-description {
  color: #666;
  font-size: 0.9rem;
  margin-bottom: 1rem;
  flex: 1;
}

.nutrition-toggle {
  color: var(--secondary);
  font-weight: 500;
  cursor: pointer;
  margin: 1rem 0;
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.toggle-icon {
  font-size: 0.8rem;
}

.nutrition-info {
  background-color: var(--light);
  border-radius: var(--border-radius);
  padding: 1rem;
  margin: 1rem 0;
}

.card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: auto;
}

.price {
  font-size: 1.5rem;
  font-weight: 700;
  color: var(--primary);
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

.slide-enter-active,
.slide-leave-active {
  transition: all 0.2s ease;
}

.slide-enter-from,
.slide-leave-to {
  opacity: 0;
  transform: translateY(-10px);
}

.category {
  font-style: italic;
  font-size: 0.9rem;
}
</style>
