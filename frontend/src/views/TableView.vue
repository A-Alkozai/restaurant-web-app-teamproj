<template>
  <div class="table-view">
    <h2>Table {{ tableId }}</h2>
    <div class="table-actions">
      <CallWaiterButton :tableId="tableId" />
    </div>
    <!-- Other table-related components -->
  </div>
</template>

<script>
import { defineComponent } from 'vue'
import CallWaiterButton from '@/components/CallWaiterButton.vue'

export default defineComponent({
  name: 'TableView',
  components: {
    CallWaiterButton
  },
  props: {
    tableId: {
      type: String,
      required: true
    }
  }
})
</script>