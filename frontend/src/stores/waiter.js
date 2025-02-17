import { defineStore } from 'pinia'

export const useWaiterStore = defineStore('waiter', {
  state: () => ({
    activeRequests: [],
    requestHistory: []
  }),

  actions: {
    async createWaiterRequest(request) {
      try {
        // API call would go here
        const response = await fetch('/api/waiter-requests', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify(request)
        })
        
        if (!response.ok) throw new Error('Failed to create request')
        
        const newRequest = await response.json()
        this.activeRequests.push(newRequest)
        return newRequest
      } catch (error) {
        console.error('Error creating waiter request:', error)
        throw error
      }
    }
  }
})
