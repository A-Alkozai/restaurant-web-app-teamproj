<template>
  <div class="stripe-payment-widget">
    <div v-if="!paymentComplete" class="payment-form">
      <div id="card-element"></div>
      <div id="card-errors" role="alert" class="error-message"></div>
      <button 
        @click="handleSubmit" 
        :disabled="processing" 
        class="pay-button"
      >
        {{ processing ? 'Processing...' : `Pay £${amount}` }}
      </button>
    </div>
    
    <div v-else class="payment-success">
      <div class="success-icon">✓</div>
      <h3>Payment Successful!</h3>
      <p>Your payment has been processed successfully.</p>
    </div>
  </div>
</template>

<script>
import { loadStripe } from '@stripe/stripe-js';
import { ref, onMounted } from 'vue';

export default {
  name: 'StripePaymentWidget',
  
  props: {
    amount: {
      type: Number,
      required: true
    },
    orderId: {
      type: String,
      required: true
    }
  },

  setup(props, { emit }) {
    const stripe = ref(null);
    const card = ref(null);
    const processing = ref(false);
    const paymentComplete = ref(false);

    const initializeStripe = async () => {
      stripe.value = await loadStripe('pk_test_51R2EHR09hyPNJG3DL0SWPMJBiPLE7j7QlxVlRZeMtbZPTMkvqPl40aMjdTQg1iYVNLY4gQEjSnlddgafSknVLFLO00nbWtBZ2x');
      const elements = stripe.value.elements();
      
      card.value = elements.create('card');
      card.value.mount('#card-element');

      card.value.addEventListener('change', ({ error }) => {
        const displayError = document.getElementById('card-errors');
        if (error) {
          displayError.textContent = error.message;
        } else {
          displayError.textContent = '';
        }
      });
    };

    const handleSubmit = async () => {
      processing.value = true;

      try {
        const response = await fetch('http://localhost:2800/api/payment/createPaymentIntent', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify({
            currency: 'GBP',
            orderId: props.orderId
          })
        });

        const { clientSecret } = await response.json();

        const { paymentIntent, error } = await stripe.value.confirmCardPayment(clientSecret, {
          payment_method: {
            card: card.value,
          }
        });

        if (error) {
          throw new Error(error.message);
        } else if (paymentIntent.status === 'succeeded') {
          paymentComplete.value = true;
          setTimeout(() => {
            emit('payment-success', paymentIntent);
          }, 2000);
        }
      } catch (error) {
        const errorElement = document.getElementById('card-errors');
        errorElement.textContent = error.message;
      } finally {
        processing.value = false;
      }
    };

    onMounted(() => {
      initializeStripe();
    });

    return {
      processing,
      paymentComplete,
      handleSubmit
    };
  }
}
</script>

<style scoped>
.stripe-payment-widget {
  max-width: 500px;
  margin: 0 auto;
  padding: 2rem;
}

#card-element {
  padding: 1rem;
  border: 1px solid #ddd;
  border-radius: var(--border-radius);
  background: white;
  margin-bottom: 1rem;
}

.error-message {
  color: var(--danger);
  margin-bottom: 1rem;
  min-height: 20px;
}

.pay-button {
  width: 100%;
  padding: 1rem;
  background-color: var(--secondary);
  color: white;
  border: none;
  border-radius: var(--border-radius);
  font-weight: 600;
  cursor: pointer;
  transition: background-color 0.2s;
}

.pay-button:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}

.payment-success {
  text-align: center;
}

.success-icon {
  width: 60px;
  height: 60px;
  background-color: var(--secondary);
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 2rem;
  margin: 0 auto 1rem;
}
</style>
