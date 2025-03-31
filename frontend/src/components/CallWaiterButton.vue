<template>
    <div class="call-waiter-container">
      <button 
        @click="callWaiter" 
        :disabled="status !== 'idle'"
        class="call-waiter-button"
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
  import { useWaiterStore } from '@/stores/waiter'
  import axios from '@/utils/axios';
  
  export default {
    name: 'CallWaiterButton',
    props: {
      tableNumber: {
        type: Number,
        required: true
      }
    },
    setup(props) {
      const router = useRouter()
      const waiterStore = useWaiterStore()
      const status = ref('idle') // idle, pending, acknowledged, completed
      const error = ref(null)
  
      const buttonStateClass = computed(() => ({
        'is-pending': status.value === 'pending',
        'is-acknowledged': status.value === 'acknowledged',
        'is-completed': status.value === 'completed'
      }))
  
      const buttonText = computed(() => {
        switch (status.value) {
          case 'pending': return 'Waiter Called'
          case 'acknowledged': return 'Waiter Coming'
          case 'completed': return 'Request Completed'
          default: return 'Call Waiter'
        }
      })
  
      const statusText = computed(() => {
        switch (status.value) {
          case 'pending': return 'Request sent. Waiter will be notified.'
          case 'acknowledged': return 'Waiter is on their way.'
          case 'completed': return 'Request completed.'
          default: return ''
        }
      })
  
      const callWaiter = async () => {
        error.value = null
        
        // Check if user is logged in
        if (!localStorage.getItem('accessToken')) {
          router.push('/login')
          return
        }
  
        try {
          status.value = 'pending'
          await axios.post('/alerts/customer', {
            tableNumber: props.tableNumber,
            message: 'Customer needs assistance'
          })
        } catch (err) {
          error.value = 'Failed to call waiter. Please try again.'
          status.value = 'idle'
        }
      }
  
      return {
        status,
        error,
        buttonStateClass,
        buttonText,
        statusText,
        callWaiter
      }
    }
  }
  </script>
  
  <style scoped>
  .call-waiter-container {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: 1rem;
  }
  
  .call-waiter-button {
    padding: 1rem 2rem;
    border-radius: 8px;
    font-size: 1.1rem;
    font-weight: 600;
    cursor: pointer;
    transition: all 0.3s ease;
  }
  
  .call-waiter-button:disabled {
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