<script setup>
import { ref } from "vue";
import { useRouter } from 'vue-router';
import OrderModal from "@/components/OrderModal.vue";

const props = defineProps ({
    table: Object,
});

const showModal = ref(false);
</script>

<template>
    <div
        class="absolute w-12 h-12 flex items-center justify-center rounded-full cursor-pointer border text-white font-bold"
        :class="table.occupied ? 'bg-red-500' : 'bg-green-500'"
        :style="{ left: table.x + 'px', top: table.y +'px' }"
        @click="showModal = true">
        {{ table.number }}
        </div>

        <OrderModal v-if="ShowModal" :table="table" @close="showModal = false"/>
</template>

<style>
</style>