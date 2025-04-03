<script setup>
defineProps({
    order: Object,
});
</script>

<template>
    <div class="p-2 border-b">
        <p> {{ order.item }} x {{ order.qty }}</p>
    </div>
</template>

<style>
</style>