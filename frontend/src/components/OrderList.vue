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
const showMessage = ref(false);
const message = ref('');
let selectedItemId = "";

function setStatusClass(status) {
  return {
    "status--none": status === "AWAITING_CONFIRMATION" || status === "EDITING",
    "status--confirmed": status === "CONFIRMED",
    "status--preparing": status === "PREPARING",
    "status--ready": status === "READY",
    "status--cancelled": status === "CANCELLED",
  };
}

const convertEpochTime = (epochTime) => {
  return new Date(epochTime * 1000).toLocaleString();
};

const adjustSelectWidth = async (event) => {
  const select = event.target;
  const tempSpan = document.createElement("span");

  tempSpan.style.visibility = "hidden";
  tempSpan.style.position = "absolute";
  tempSpan.style.whiteSpace = "nowrap";
  tempSpan.innerText = select.options[select.selectedIndex].text;

  document.body.appendChild(tempSpan);
  select.style.width = tempSpan.offsetWidth + 45 + "px";
  document.body.removeChild(tempSpan);
};

const getItemName = (itemId) => {
  const item = menu.value.find(item => item.id == itemId);
  return item ? item.name : "Item Name Not Found";
};

const editOrder = (order) => {
  order.orderStatus = 'EDITING';
  adjustSelectWidth();
};

const deleteItem = async (order, itemId) => {
  if (confirm("Are you sure you want to remove the item?")) {
    delete order.orderItems[itemId];
  }
};

const addItem = async (order, selectedItemId) => {
  if (selectedItemId == '') {
    alert("Please select an item!");
  } else if (selectedItemId in order.orderItems) {
    alert("Item already added to order!");
  } else {
    order.orderItems[selectedItemId] = 1;
  }
};

const updateItemQuantity = async (order, itemId, itemQuantity, increase = true) => {
  let newQuantity = null;
  if (increase) {
    newQuantity = itemQuantity + 1;
  } else {
    newQuantity = itemQuantity - 1;
  }
  if (newQuantity <= 0) {
    deleteItem(order, itemId);
  } else {
    order.orderItems[itemId] = newQuantity;
  }
};

const updateItem = async (order) => {
  try {
    let requestBody = {
      id: order.id,
      userId: order.userId,
      tableId: order.tableId,
      orderStatus: "CONFIRMED",
      orderTimestamp: order.orderTimestamp,
      orderItems: order.orderItems,
    };
    await axios.put(`order/updateOrder/${order.id}`, requestBody);
  } catch (error) {
    console.error("Error updating order item:", error);
    alert("Error updating order item!");
  }
};

const removeOrder = async (order) => {
  if (confirm("Are you sure you want to remove the order")) {
    updateStatus(order, 'REMOVED', false);
  }
};

const confirmEdit = async (order) => {
  if (confirm("Are you sure you want to save your changes?")) {
    updateItem(order);
    order.orderStatus = 'CONFIRMED';
  }
};

const cancelEdit = async (order) => {
  try {
    const response = await axios.get(`/order/getOrder/${order.id}`);
    Object.assign(order, response.data);
    order.orderStatus = 'CANCELLED';
  } catch (error) {
    console.error("Error fetching order to cancel edit:", error);
    alert("Error fetching order to cancel!");
  }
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

const updateStatus = async (order, status, verify = true) => {
  let accept = false;
  if (verify && confirm("Are you sure you want to update the status?")) {
    accept = true;
  }
  if (accept || !verify) {
    order.orderStatus = status;
    try {
      await axios.put(`order/updateStatus/${order.id}`, { status: order.orderStatus });
      if (verify) {
        message.value = "Order status updated successfully.";
        showMessage.value = true;
        setTimeout(() => showMessage.value = false, 2000);
      }
    } catch (error) {
      console.error("Error updating order status:", error);
      alert("Error updating order!");
    }
  }
};

onMounted(() => {
  fetchMenu();
});
</script>

<template>
  <div>
    <p v-if="showMessage" class="cart-message">{{ message }}</p>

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
      <h1 class="orders__title">Active Orders</h1>

      <div class="orders__list">
        <div
          class="orders__element"
          v-for="order in orders"
          v-show="order.orderStatus != 'SERVED' && order.orderStatus != 'REMOVED'"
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
          <div class="orders__main" v-if="order.orderStatus != 'SERVED'">
            <p><strong>Items:</strong></p>
            <div class="orders__item" v-for="(itemQuantity, itemId) in order.orderItems">
              <strong> x{{ itemQuantity }} </strong>
              <strong> {{ getItemName(itemId) }} </strong>
              <!-- Buttons for Editing Orders -->
              <button
                class="item__button--quantity item__button"
                v-if="order.orderStatus == 'EDITING'"
                @click="updateItemQuantity(order, itemId, itemQuantity)"
                >+
              </button>
              <button
                class="item__button--quantity item__button"
                v-if="order.orderStatus == 'EDITING'"
                @click="updateItemQuantity(order, itemId, itemQuantity, false)"
                >-
              </button>
              <button
                class="item__button--del item__button"
                v-if="order.orderStatus == 'EDITING'"
                @click="deleteItem(order, itemId)">
                  <img class="item__icon" src="/public/images/bin.png"/>
              </button>
            </div>
            <div class="item__addItem" v-if="order.orderStatus == 'EDITING'">
              <select
                v-model="selectedItemId"
                class="item__list--addItem"
                @change="adjustSelectWidth">
                  <option value="">Select</option>
                  <option v-for="item in menu" :value="item.id">{{ item.name }}</option>
              </select>
              <button
                class="item__button--addItem item__button"
                @click="addItem(order, selectedItemId)"
                >Add Item
              </button>
            </div>
          </div>
          <!-- Buttons for Order Status -->
          <div class="orders__footer">
            <button
              v-if="order.orderStatus == 'AWAITING_CONFIRMATION' || order.orderStatus == 'CANCELLED'"
              @click="updateStatus(order, 'CONFIRMED')"
              class="orders__button"
              >Confirm
            </button>
            <button
              v-if="order.orderStatus == 'CONFIRMED'"
              @click="updateStatus(order, 'PREPARING')"
              class="orders__button"
              >Prepare
            </button>
            <button
              v-if="order.orderStatus == 'PREPARING'"
              @click="updateStatus(order, 'READY')"
              class="orders__button"
              >Ready
            </button>
            <button
              v-if="order.orderStatus == 'READY'"
              @click="updateStatus(order, 'SERVED')"
              class="orders__button"
              >Served
            </button>
            <button
              v-if="order.orderStatus != 'CANCELLED' && order.orderStatus != 'SERVED' && order.orderStatus != 'EDITING'"
              @click="updateStatus(order, 'CANCELLED')"
              class="orders__button"
              >Cancel
            </button>
            <button v-if="order.orderStatus == 'CANCELLED'" @click="editOrder(order)" class="orders__button"
              >Edit
            </button>
            <button
              v-if="order.orderStatus == 'CANCELLED'"
              class="orders__button"
              @click="removeOrder(order)"
            >Remove
            </button>
            <button
              v-if="order.orderStatus == 'EDITING'"
              @click="confirmEdit(order)"
              class="orders__button"
            >Confirm
            </button>
            <button
              v-if="order.orderStatus == 'EDITING'"
              @click="cancelEdit(order)"
              class="orders__button"
            >Cancel
            </button>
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
  text-align: center;

  select {
    font-size: 1.1rem;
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
</style>