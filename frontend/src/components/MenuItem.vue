<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';

const props = defineProps(['id', 'name', 'description', 'price', 'isVegan', 'isGlutenFree', 'imageUrl', 'nutritionInfo'])

let showNutritionalInfo = ref(false)

const router = useRouter();

function addToCart(){
  const cartItem ={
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

  // Navigate to the cart page after adding to the cart
  router.push('/cart');
}

</script>

<template>
  <div class="card">
    <img :src="props.imageUrl" alt="">
    <h2 class="name">{{ props.name }}</h2>
    <p>{{ props.description }}</p>
    <p>
      <span v-if="isVegan">Vegan</span>
      <br>
      <span v-if="isGlutenFree">Gluten Free</span>
    </p>
    <p>£{{ props.price }}</p>
    <button @click="showNutritionalInfo = !showNutritionalInfo">{{ showNutritionalInfo ? "Hide Nutritional Values" :
      "Click to See Nutritional Values" }}</button>

    <div v-if="showNutritionalInfo">
      <p>Calories: {{ props.nutritionInfo.calories }}</p>
      <p>Protein: {{ props.nutritionInfo.protein }}g</p>
      <p>Carbs: {{ props.nutritionInfo.carbs }}g</p>
      <p>Fat: {{ props.nutritionInfo.fat }}g</p>
      <p>Allergens: {{ props.nutritionInfo.allergens }}</p>
    </div>
    <button @click="addToCart">Add to Cart</button>
  </div>
</template>

<style scoped>
.card {
  margin: 1rem;
  width: 300px;
}

.name {
  text-decoration: underline;
}

</style>
