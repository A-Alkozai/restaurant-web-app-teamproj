import { defineStore } from "pinia";
import axios from "@/utils/axios";

export const useWaiterStore = defineStore("waiter", {
  state: () => ({
    activeRequests: [],
    requestHistory: [],
  }),

  actions: {
    async createWaiterRequest(request) {
      try {
        const response = await axios.get(`/waiter-requests`);

        if (!response.ok) throw new Error("Failed to create request");

        const newRequest = await response.json();
        this.activeRequests.push(newRequest);
        return newRequest;
      } catch (error) {
        console.error("Error creating waiter request:", error);
        throw error;
      }
    },
  },
});
