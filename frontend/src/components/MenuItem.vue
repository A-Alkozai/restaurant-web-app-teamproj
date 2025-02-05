<script setup>
import { ref } from 'vue';

const props = defineProps(['id', 'name', 'description', 'price', 'isVegan', 'isGlutenFree', 'imageUrl', 'nutritionInfo'])

let showNutritionalInfo = ref(false)
let isWaiterCalled = ref(false)

let callWaiter = () => {
  isWaiterCalled.value = true
  setTimeout(() => {
    isWaiterCalled.value = false
  }, 5000)
}

</script>

<template>
  <div class="card">
    <img :src="props.imageUrl" alt="">
    <p>{{ props.id }}</p>
    <p>{{ props.name }}</p>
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

    <div>
      <button @click="callWaiter">Call Waiter</button>
      <p v-if="isWaiterCalled">Waiter is on the way!</p>
    </div>
  </div>

</template>

<style scoped>
.card {
  margin: 1rem;
}
</style>
