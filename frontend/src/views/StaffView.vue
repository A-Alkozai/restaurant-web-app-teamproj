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
  </div>
    
</template>

<script>

</script>

<style scoped>

  .staff-page {
    text-align: center;
  }
  
</style>