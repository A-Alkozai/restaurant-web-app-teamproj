<script setup>
import { defineProps, defineEmits } from "vue";
import OrderList from "@/components/OrdersList.vue";
// This display will require access to Orders endpoints

const props = defineProps({
    table: Object,
});

const emit = defineEmits(["close"]);
</script>

<template>
    <div class="fixed inset-0 bg-black bg-opacity-50 flex justify-center items-center">
        <div class="bg-white p-6 rounded-lg shadow-lg w-96">
            <h2 class ="text-xl font-bold">Table {{ table.number }} Orders</h2>

            <OrderList :orders="table.orders" />

            <button class="mt-4 px-4 py-2 bg-gray-500 text-white rounded" @click="emit('close')">
                Close
            </button>
        </div>
    </div>
</template>

<style>
</style>