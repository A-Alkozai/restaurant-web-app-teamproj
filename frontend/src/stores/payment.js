import { defineStore } from 'pinia'

export const usePaymentStore = defineStore('payment', {
  state: () => ({
    paymentHistory: [],
    processingPayment: false,
    lastPaymentError: null
  }),

  actions: {
    async processPayment(paymentDetails) {
      this.processingPayment = true
      this.lastPaymentError = null
      
      try {
        //  API call in production
        // const response = await fetch('/api/payments', {
        //   method: 'POST',
        //   headers: {
        //     'Content-Type': 'application/json'
        //   },
        //   body: JSON.stringify(paymentDetails)
        // })
        
        // if (!response.ok) throw new Error('Payment processing failed')
        // const result = await response.json()
        
        // Simulated successful payment
        const result = {
          id: `pmt-${Date.now()}`,
          status: 'successful',
          amount: paymentDetails.amount,
          tip: paymentDetails.tip,
          timestamp: new Date().toISOString(),
          receiptUrl: '#'
        }
        
        this.paymentHistory.push(result)
        return result
      } catch (error) {
        this.lastPaymentError = error.message || 'Payment processing failed'
        throw error
      } finally {
        this.processingPayment = false
      }
    },
    
    getReceiptUrl(paymentId) {
      const payment = this.paymentHistory.find(p => p.id === paymentId)
      return payment ? payment.receiptUrl : null
    }
  }
})
