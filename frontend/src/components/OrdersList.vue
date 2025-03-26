<script setup>
import OrderItem from "@/components/OrderItem.vue";

defineProps({
    orders: Array,
});
</script>

<template>
    <div v-if="orders.length > 0" class="mt-2">
        <OrderItem v-for="(order,index) in orders" :key="index" :order="order" />
    </div>
    <p v-else class="text-gray-500">No orders yet.</p>
</template>

<style>
</style>