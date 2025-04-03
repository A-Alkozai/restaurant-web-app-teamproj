<template>
    <div class="alert-table-container">
      <button 
        @click="alertTable" 
        :disabled="status !== 'idle'"
        class="alert-table-button"
        :class="buttonStateClass"
      >
        {{ buttonText }}
      </button>
      <p v-if="error" class="error-text">{{ error }}</p>
      <p v-if="status !== 'idle'" class="status-text">{{ statusText }}</p>
    </div>
  </template>
  
  <script>
  import { ref, computed } from 'vue'
  import { useRouter } from 'vue-router'
  import axios from '@/utils/axios';
  
  export default {
    name: 'AlertTableButton',
    props: {
      tableNumber: {
        type: Number,
        required: true
      }
    },
    setup(props) {
      const router = useRouter()
      const status = ref('idle') // idle, pending, acknowledged, completed
      const error = ref(null)
  
      const buttonStateClass = computed(() => ({
        'is-pending': status.value === 'pending',
        'is-acknowledged': status.value === 'acknowledged',
        'is-completed': status.value === 'completed'
      }))
  
      const buttonText = computed(() => {
        switch (status.value) {
          case 'pending': return 'Alert Sent'
          case 'acknowledged': return 'Table Acknowledged'
          case 'completed': return 'Alert Completed'
          default: return 'Alert Table'
        }
      })
  
      const statusText = computed(() => {
        switch (status.value) {
          case 'pending': return 'Table has been alerted.'
          case 'acknowledged': return 'Table acknowledged the alert.'
          case 'completed': return 'Alert process completed.'
          default: return ''
        }
      })
  
      const alertTable = async () => {
        error.value = null
        
        // Check if user is logged in
        if (!localStorage.getItem('accessToken')) {
          router.push('/login')
          return
        }
  
        try {
          status.value = 'pending'
          await axios.post('/api/alerts/waiter', {
            tableNumber: props.tableNumber,
            message: 'Waiter needs to notify table'
          })
        } catch (err) {
        error.value = 'Failed to alert table. Please try again.'
        status.value = 'idle'
        }
      }
  
      return {
        status,
        error,
        buttonStateClass,
        buttonText,
        statusText,
        alertTable
      }
    }
  }
  </script>
  
  <style scoped>
  .alert-table-container {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: 1rem;
  }
  
  .alert-table-button {
    padding: 1rem 2rem;
    border-radius: 8px;
    font-size: 1.1rem;
    font-weight: 600;
    cursor: pointer;
    transition: all 0.3s ease;
  }
  
  .alert-table-button:disabled {
    cursor: default;
    opacity: 0.7;
  }
  
  .is-pending {
    background-color: #ffd700;
  }
  
  .is-acknowledged {
    background-color: #90ee90;
  }
  
  .is-completed {
    background-color: #d3d3d3;
  }
  
  .status-text {
    font-size: 0.9rem;
    color: #666;
    text-align: center;
  }
  
  .error-text {
    font-size: 0.9rem;
    color: #dc3545;
    text-align: center;
  }
  </style>