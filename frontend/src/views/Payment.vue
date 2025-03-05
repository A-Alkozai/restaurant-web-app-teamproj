<template>
  <div class="payment-view">
    <h1>Pay Your Bill</h1>
    <PaymentWidget :tableId="tableId" />
  </div>
</template>

<script>
import { defineComponent } from 'vue'
import PaymentWidget from '@/components/Payment/PaymentWidget.vue'

export default defineComponent({
  name: 'PaymentView',
  components: {
    PaymentWidget
  },
  props: {
    tableId: {
      type: String,
      default: () => {
        // Default to extracting table ID from route if not provided
        const route = useRoute()
        return route.params.tableId || '1'
      }
    }
  }
})
</script>

<style scoped>
.payment-view {
  padding: 2rem;
  max-width: 800px;
  margin: 0 auto;
}

h1 {
  margin-bottom: 2rem;
  text-align: center;
  color: #333;
}
</style>