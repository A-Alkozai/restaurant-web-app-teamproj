<script setup>
// No reactive state needed for this simple home page
</script>

<template>
  <div class="home-page">
    <!-- Hero Section -->
    <section class="hero-section">
      <div class="hero-content">
        <h1 class="hero-title">Welcome to Our Restaurant</h1>
        <p class="hero-subtitle">The best Mexican restaurant in Egham</p>
        <router-link to="/menu" class="btn btn-primary">Explore Our Menu</router-link>
      </div>
    </section>
  </div>
</template>

<style scoped>
.home-page {
  padding: 2rem;
  max-width: 1200px;
  margin: 0 auto;
}

/* Hero Section */
.hero-section {
  background-image: url('https://via.placeholder.com/1200x600'); 
  background-size: cover;
  background-position: center;
  padding: 6rem 2rem;
  border-radius: var(--border-radius);
  text-align: center;
  color: white;
  margin-bottom: 4rem;
  position: relative;
  overflow: hidden;
}

.hero-section::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.5); /* Dark overlay for better text readability */
  z-index: 1;
}

.hero-content {
  position: relative;
  z-index: 2;
  max-width: 800px;
  margin: 0 auto;
}

.hero-title {
  font-size: 3rem;
  margin-bottom: 1rem;
  font-weight: 700;
  animation: fadeIn 1s ease-in-out;
}

.hero-subtitle {
  font-size: 1.5rem;
  margin-bottom: 2rem;
  animation: fadeIn 1.5s ease-in-out;
}

.btn-primary {
  background-color: var(--secondary);
  color: white;
  padding: 0.75rem 1.5rem;
  border-radius: var(--border-radius);
  text-decoration: none;
  font-size: 1rem;
  transition: background-color 0.2s ease, transform 0.2s ease;
  animation: fadeIn 2s ease-in-out;
}

.btn-primary:hover {
  background-color: #3aa076;
  transform: translateY(-2px);
}

/* Animations */
@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}
</style>