<template>
    <div class="payment-widget">
      <div v-if="currentStep === 'summary'" class="payment-step">
        <h2>Your Order Summary</h2>
        <div class="order-items">
          <div v-for="(item, index) in orderItems" :key="index" class="order-item">
            <div class="item-details">
              <span class="item-name">{{ item.name }}</span>
              <span class="item-quantity">x{{ item.quantity }}</span>
            </div>
            <span class="item-price">${{ (item.price * item.quantity).toFixed(2) }}</span>
          </div>
        </div>
        <div class="order-total">
          <div class="subtotal">
            <span>Subtotal</span>
            <span>${{ calculateSubtotal().toFixed(2) }}</span>
          </div>
          <div class="tax">
            <span>Tax ({{ taxRate * 100 }}%)</span>
            <span>${{ calculateTax().toFixed(2) }}</span>
          </div>
          <div class="total">
            <span>Total</span>
            <span>${{ calculateTotal().toFixed(2) }}</span>
          </div>
        </div>
        <button class="proceed-button" @click="proceedToPayment">Proceed to Payment</button>
      </div>
  
      <div v-if="currentStep === 'payment'" class="payment-step">
        <h2>Payment Method</h2>
        <div class="payment-methods">
          <div 
            v-for="(method, index) in paymentMethods" 
            :key="index" 
            class="payment-method"
            :class="{ 'selected': selectedPaymentMethod === method.id }"
            @click="selectPaymentMethod(method.id)"
          >
            <div class="method-icon">{{ method.icon }}</div>
            <div class="method-name">{{ method.name }}</div>
          </div>
        </div>
  
        <div class="tip-selection">
          <h3>Add a Tip</h3>
          <div class="tip-options">
            <button 
              v-for="tipOption in tipOptions" 
              :key="tipOption.value"
              class="tip-option"
              :class="{ 'selected': selectedTip === tipOption.value }"
              @click="selectTip(tipOption.value)"
            >
              {{ tipOption.label }}
            </button>
            <div class="custom-tip" :class="{ 'selected': customTipActive }">
              <input 
                type="number" 
                v-model="customTipAmount" 
                @focus="activateCustomTip"
                placeholder="Custom"
                min="0"
                step="1"
              >
              <span>%</span>
            </div>
          </div>
          <div class="tip-amount">
            Tip: ${{ calculateTipAmount().toFixed(2) }}
          </div>
        </div>
  
        <div class="final-total">
          <span>Final Total</span>
          <span>${{ calculateFinalTotal().toFixed(2) }}</span>
        </div>
  
        <button class="proceed-button" @click="processPayment">Pay Now</button>
        <button class="back-button" @click="goBackToSummary">Back</button>
      </div>
  
      <div v-if="currentStep === 'processing'" class="payment-step processing">
        <div class="spinner"></div>
        <p>Processing your payment...</p>
      </div>
  
      <div v-if="currentStep === 'confirmation'" class="payment-step confirmation">
        <div class="success-icon">✓</div>
        <h2>Payment Successful!</h2>
        <p>Thank you for dining with us!</p>
        <p class="receipt-info">A receipt has been sent to your email.</p>
        <button class="finish-button" @click="finishPayment">Done</button>
      </div>
    </div>
  </template>
  
  <script>
  import { ref, computed } from 'vue'
  import { useOrderStore } from '@/stores/order'
  import { usePaymentStore } from '@/stores/payment'
  
  export default {
    name: 'PaymentWidget',
    props: {
      tableId: {
        type: String,
        required: true
      }
    },
    setup(props) {
      const orderStore = useOrderStore()
      const paymentStore = usePaymentStore()
      
      const currentStep = ref('summary')
      const selectedPaymentMethod = ref(null)
      const selectedTip = ref(15)
      const customTipAmount = ref('')
      const customTipActive = ref(false)
  
      // Sample data - would come from store in real app
      const orderItems = ref([
        { name: 'Chicken Tacos', quantity: 2, price: 12.99 },
        { name: 'Guacamole', quantity: 1, price: 5.99 },
        { name: 'Margarita', quantity: 2, price: 8.50 }
      ])
  
      const taxRate = 0.08 // 8% tax
  
      const paymentMethods = [
        { id: 'credit', name: 'Credit Card', icon: '💳' },
        { id: 'debit', name: 'Debit Card', icon: '💳' },
        { id: 'mobile', name: 'Mobile Payment', icon: '📱' }
      ]
  
      const tipOptions = [
        { value: 10, label: '10%' },
        { value: 15, label: '15%' },
        { value: 18, label: '18%' },
        { value: 20, label: '20%' }
      ]
  
      const calculateSubtotal = () => {
        return orderItems.value.reduce((total, item) => {
          return total + (item.price * item.quantity)
        }, 0)
      }
  
      const calculateTax = () => {
        return calculateSubtotal() * taxRate
      }
  
      const calculateTotal = () => {
        return calculateSubtotal() + calculateTax()
      }
  
      const calculateTipAmount = () => {
        const tipPercentage = customTipActive.value 
          ? (parseFloat(customTipAmount.value) || 0) / 100
          : selectedTip.value / 100
        
        return calculateTotal() * tipPercentage
      }
  
      const calculateFinalTotal = () => {
        return calculateTotal() + calculateTipAmount()
      }
  
      const proceedToPayment = () => {
        currentStep.value = 'payment'
      }
  
      const goBackToSummary = () => {
        currentStep.value = 'summary'
      }
  
      const selectPaymentMethod = (methodId) => {
        selectedPaymentMethod.value = methodId
      }
  
      const selectTip = (tipValue) => {
        selectedTip.value = tipValue
        customTipActive.value = false
      }
  
      const activateCustomTip = () => {
        customTipActive.value = true
      }
  
      const processPayment = async () => {
        if (!selectedPaymentMethod.value) {
          alert('Please select a payment method')
          return
        }
  
        try {
          currentStep.value = 'processing'
          
          // Simulate API call
          await new Promise(resolve => setTimeout(resolve, 2000))
          
          // Would be a real API call in production
          await paymentStore.processPayment({
            tableId: props.tableId,
            orderId: 'current-order-id',
            amount: calculateFinalTotal(),
            tip: calculateTipAmount(),
            paymentMethod: selectedPaymentMethod.value
          })
          
          currentStep.value = 'confirmation'
        } catch (error) {
          alert('Payment failed. Please try again.')
          currentStep.value = 'payment'
        }
      }
  
      const finishPayment = () => {
        // Reset payment flow and notify parent component payment is complete
        currentStep.value = 'summary'
        // In a real app, you might navigate away or emit an event
      }
  
      return {
        currentStep,
        orderItems,
        paymentMethods,
        tipOptions,
        taxRate,
        selectedPaymentMethod,
        selectedTip,
        customTipAmount,
        customTipActive,
        calculateSubtotal,
        calculateTax,
        calculateTotal,
        calculateTipAmount,
        calculateFinalTotal,
        proceedToPayment,
        goBackToSummary,
        selectPaymentMethod,
        selectTip,
        activateCustomTip,
        processPayment,
        finishPayment
      }
    }
  }
  </script>
  
  <style scoped>
  .payment-widget {
    max-width: 500px;
    margin: 0 auto;
    padding: 1.5rem;
    border-radius: 12px;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
    background-color: #fff;
  }
  
  .payment-step {
    display: flex;
    flex-direction: column;
    gap: 1.5rem;
  }
  
  h2 {
    font-size: 1.5rem;
    font-weight: 600;
    color: #333;
    margin: 0 0 0.5rem;
  }
  
  .order-items {
    display: flex;
    flex-direction: column;
    gap: 0.75rem;
  }
  
  .order-item {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 0.5rem 0;
    border-bottom: 1px solid #eee;
  }
  
  .item-details {
    display: flex;
    gap: 0.5rem;
  }
  
  .item-name {
    font-weight: 500;
  }
  
  .item-quantity {
    color: #666;
  }
  
  .order-total {
    display: flex;
    flex-direction: column;
    gap: 0.5rem;
    margin-top: 1rem;
    padding-top: 1rem;
    border-top: 1px solid #ddd;
  }
  
  .subtotal, .tax, .total {
    display: flex;
    justify-content: space-between;
  }
  
  .total {
    font-weight: 600;
    font-size: 1.1rem;
    margin-top: 0.5rem;
    padding-top: 0.5rem;
    border-top: 1px solid #ddd;
  }
  
  .proceed-button, .finish-button {
    background-color: #4caf50;
    color: white;
    border: none;
    padding: 0.75rem 1.5rem;
    border-radius: 6px;
    font-weight: 600;
    cursor: pointer;
    transition: background-color 0.2s;
  }
  
  .proceed-button:hover, .finish-button:hover {
    background-color: #3d8b40;
  }
  
  .back-button {
    background-color: #f5f5f5;
    color: #333;
    border: 1px solid #ddd;
    padding: 0.75rem 1.5rem;
    border-radius: 6px;
    font-weight: 500;
    cursor: pointer;
    transition: background-color 0.2s;
  }
  
  .back-button:hover {
    background-color: #e8e8e8;
  }
  
  .payment-methods {
    display: flex;
    gap: 1rem;
    flex-wrap: wrap;
  }
  
  .payment-method {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: 0.5rem;
    padding: 1rem;
    border: 1px solid #ddd;
    border-radius: 8px;
    cursor: pointer;
    transition: all 0.2s;
    flex: 1;
    min-width: 100px;
  }
  
  .payment-method:hover {
    border-color: #999;
    background-color: #f9f9f9;
  }
  
  .payment-method.selected {
    border-color: #4caf50;
    background-color: rgba(76, 175, 80, 0.1);
  }
  
  .method-icon {
    font-size: 2rem;
  }
  
  .tip-selection {
    margin-top: 1rem;
  }
  
  .tip-options {
    display: flex;
    gap: 0.5rem;
    flex-wrap: wrap;
    margin-top: 0.5rem;
  }
  
  .tip-option, .custom-tip {
    padding: 0.5rem 1rem;
    border: 1px solid #ddd;
    border-radius: 4px;
    cursor: pointer;
    transition: all 0.2s;
    background-color: #f5f5f5;
  }
  
  .tip-option:hover, .custom-tip:hover {
    border-color: #999;
    background-color: #e8e8e8;
  }
  
  .tip-option.selected, .custom-tip.selected {
    border-color: #4caf50;
    background-color: rgba(76, 175, 80, 0.1);
  }
  
  .custom-tip {
    display: flex;
    align-items: center;
  }
  
  .custom-tip input {
    width: 50px;
    border: none;
    background: transparent;
    padding: 0.25rem;
    text-align: right;
  }
  
  .custom-tip input:focus {
    outline: none;
  }
  
  .tip-amount {
    margin-top: 0.5rem;
    font-weight: 500;
  }
  
  .final-total {
    display: flex;
    justify-content: space-between;
    font-weight: 700;
    font-size: 1.25rem;
    margin-top: 1rem;
    padding-top: 1rem;
    border-top: 1px solid #ddd;
  }
  
  .processing {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 2rem;
  }
  
  .spinner {
    width: 48px;
    height: 48px;
    border: 5px solid #f3f3f3;
    border-top: 5px solid #4caf50;
    border-radius: 50%;
    animation: spin 1s linear infinite;
    margin-bottom: 1rem;
  }
  
  @keyframes spin {
    0% { transform: rotate(0deg); }
    100% { transform: rotate(360deg); }
  }
  
  .confirmation {
    display: flex;
    flex-direction: column;
    align-items: center;
    text-align: center;
    padding: 2rem;
  }
  
  .success-icon {
    display: flex;
    align-items: center;
    justify-content: center;
    width: 64px;
    height: 64px;
    background-color: #4caf50;
    color: white;
    border-radius: 50%;
    font-size: 2rem;
    margin-bottom: 1rem;
  }
  
  .receipt-info {
    color: #666;
    margin-top: 0.5rem;
  }
  </style>
  