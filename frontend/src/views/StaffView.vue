<template>
  <div class="staff-page">
    <h1>Staff Page</h1>

    <!-- Role Selector -->
    <div class="role-selector">
      <label for="role">Role: </label>
      <select id="role" v-model="selectedRole">
        <option value="Admin">Admin</option>
        <option value="Kitchen">Kitchen</option>
        <option value="Waiter">Waiter</option>
      </select>
    </div>

    <!-- Notify Waiters Section -->
    <div class="notify-section">
      <button @click="notifyWaiters">Notify Waiters</button>
      <input v-model="orderNumber" type="text" placeholder="Order Number" />
    </div>

  </div>
    
</template>

<script>
  export default {
    methods: {
      notifyWaiters() {
        if (this.orderNumber.trim()) {
          alert(`Waiters notified for order number: ${this.orderNumber}`);
          this.orderNumber = '';
        } else {
          alert('Please enter a valid order number.');
        }
      },
    },
  };
</script>

<style scoped>

  .staff-page {
    text-align: center;
  }

  .role-selector {
    margin-bottom: 20px;
  }
  
</style>