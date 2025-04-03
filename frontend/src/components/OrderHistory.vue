<script setup>
import { ref, onMounted } from "vue";
import axios from "@/utils/axios";

const props = defineProps({
  orders: {
    type: Array,
    required: true
  }
});
const menu = ref([]);
let selectedItemId = "";

function setStatusClass(status) {
  return {
    "status--served": status === "SERVED",
    "status--completed": status === "COMPLETED",
    "status--cancelled": status === "REMOVED",
  };
}

const convertEpochTime = (epochTime) => {
  return new Date(epochTime * 1000).toLocaleString();
};


const getItemName = (itemId) => {
  const item = menu.value.find(item => item.id == itemId);
  return item ? item.name : "Item Name Not Found";
};

const fetchMenu = async () => {
  try {
    const response = await axios.get(`/menu/getMenu`);
    menu.value = response.data;
  } catch (error) {
    console.error("Error fetching menu items:", error);
    alert("Error fetching menu items!");
  }
};

onMounted(() => {
  fetchMenu();
});
</script>

<template>
  <div>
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
      <h1 class="orders__title">Order History</h1>

      <div class="orders__list">
        <div
          class="orders__element"
          v-for="order in orders"
          v-show="order.orderStatus == 'SERVED' || order.orderStatus == 'REMOVED'"
          :class="setStatusClass(order.orderStatus)"
          :key="order.id">
          <h3 class="orders__id border__bottom"><strong>Order #{{ order.id }}</strong></h3>
          <div class="orders__header">
            <p><strong>Placed On:</strong> {{ convertEpochTime(order.orderTimestamp) }}</p>
            <p><strong>Table: </strong>{{ order.tableId }}</p>
            <p class="border__bottom">
                <strong>Status: {{ order.orderStatus }}</strong>
            </p> 
          </div>
          <div class="orders__main">
            <p><strong>Items:</strong></p>
            <div class="orders__item" v-for="(itemQuantity, itemId) in order.orderItems">
              <strong> x{{ itemQuantity }} </strong>
              <strong> {{ getItemName(itemId) }} </strong>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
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
  background-color: rgb(255, 255, 255);
  border-radius: 20px;
  border: 2px solid black;
}

.orders__title {
  margin-top: 10px;
  color: rgb(0, 0, 0);
}

.orders__list {
  margin-top: 15px;
  padding: 1rem;
  display: flex;
  flex-direction: row;
  flex-wrap: wrap;
  gap: 10px;
  justify-content: center;
}

.orders__element {
  border: 2px solid black;
  border-radius: 15px;
  padding-bottom: 10px;
  width: 350px;
  color: black;
}

.orders__id {
    padding-bottom: 20px;
}

.orders__header {
  display: flex;
  flex-direction: column;
  text-align: left;
  padding: 10px;
  background-color: white;
}

.orders__main {
  background-color: rgb(255, 255, 255);
  border-bottom: 2px solid black;
  padding: 0.5rem;
  text-align: left;
}

.orders__item {
  display: flex;
  flex-direction: row;
  column-gap: 0.5rem;
  margin-block: 0.3rem;
  margin-left: 1rem;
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
  background-color: var(--secondary);
  font-weight: 500;
}

.orders__button:hover, 
.item__button--addItem:hover, 
.item__button--quantity:hover {
  background-color: #3aa076;
}

.item__button {
  font-size: 1rem;
  border: 1.5px solid rgb(0, 0, 0);
  border-radius: 5px;
  cursor: pointer;
}

.item__button--del {
  background-color: red;
  padding: 1px;
}

.item__button--del:hover {
  background-color: rgb(220, 0, 0);
}

.item__button--quantity {
  width: 1.5rem;
  background-color: var(--secondary);
}

.item__addItem {
  margin-block: 1rem;
  font-size: 1.2rem;
  column-gap: 0.4rem;

  select {
    font-size: 1rem;
    border: 1px solid rgb(0, 0, 0, 0.4);
  }
}

.item__button--addItem {
  width: max-content;
  padding: 0.2rem;
  background-color: var(--secondary);
}

.item__list--addItem {
  background-color: rgb(213, 213, 213);
  width: 100px;
}

.item__icon {
  width: 1rem;
}
</style>