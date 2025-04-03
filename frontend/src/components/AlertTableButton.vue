<template>
    <div class="alert-table-container">
      <div class="message-input-container">
        <label for="alertMessage" class="message-label">Alert Message:</label>
        <textarea 
          id="alertMessage"
          v-model="alertMessage"
          placeholder="Enter your message here..."
          class="message-input"
          rows="3"
        ></textarea>
      </div>
      
      <div class="button-container">
        <button 
          @click="alertTable" 
          :disabled="status !== 'idle' || !alertMessage.trim()"
          class="alert-table-button"
          :class="buttonStateClass"
        >
          <span v-if="status === 'pending'">Sending...</span>
          <span v-else>Send Alert</span>
        </button>
        <button 
          @click="cancelAlert"
          class="cancel-button"
        >
          Cancel
        </button>
      </div>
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
    emits: ['cancel'],
    setup(props, { emit }) {
      const router = useRouter()
      const status = ref('idle')
      const error = ref(null)
      const alertMessage = ref('')
      const isLoading = ref(false)
      const success = ref(false)
  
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
        if (!alertMessage.value.trim()) {
          error.value = "Please enter a message."
          return
        }
        
        error.value = null
        
        // Check if user is logged in
        if (!localStorage.getItem('accessToken')) {
          router.push('/login')
          return
        }
  
        try {
          isLoading.value = true
          status.value = 'pending'
          await axios.post('/alerts/waiter', {
            tableNumber: props.tableNumber,
            message: alertMessage.value
          })
          success.value = true
          alertMessage.value = ''
        } catch (err) {
          console.error('Error calling waiter:', err)
          error.value = 'Failed to send alert. Please try again.'
          status.value = 'idle'
        } finally {
          isLoading.value = false
        }
      }
  
      const cancelAlert = () => {
        emit('cancel')
      }
  
      return {
        status,
        error,
        buttonStateClass,
        buttonText,
        statusText,
        alertTable,
        alertMessage,
        isLoading,
        success,
        cancelAlert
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
  
  .message-input-container {
    width: 100%;
    max-width: 400px;
  }
  
  .message-label {
    display: block;
    margin-bottom: 0.5rem;
    font-weight: 500;
    color: #4b5563;
  }
  
  .message-input {
    width: 100%;
    padding: 0.75rem;
    border: 1px solid #d1d5db;
    border-radius: 0.375rem;
    font-size: 1rem;
    resize: vertical;
  }
  
  .message-input:focus {
    outline: none;
    border-color: #10b981;
    box-shadow: 0 0 0 3px rgba(16, 185, 129, 0.1);
  }
  
  .button-container {
    display: flex;
    gap: 1rem;
    margin-top: 0.5rem;
  }
  
  .alert-table-button {
    padding: 1rem 2rem;
    border-radius: 8px;
    font-size: 1.1rem;
    font-weight: 600;
    cursor: pointer;
    transition: all 0.3s ease;
  }
  
  .cancel-button {
    padding: 1rem 2rem;
    border-radius: 8px;
    font-size: 1.1rem;
    font-weight: 600;
    cursor: pointer;
    transition: all 0.3s ease;
    background-color: #f3f4f6;
    color: #4b5563;
    border: 1px solid #d1d5db;
  }
  
  .cancel-button:hover {
    background-color: #e5e7eb;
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