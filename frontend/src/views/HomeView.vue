<script setup>
import { onMounted, ref } from 'vue';

// Add some reactive state for animations and interactions
const isLoaded = ref(false);

// Simulate loading complete
onMounted(() => {
  setTimeout(() => {
    isLoaded.value = true;
  }, 300);
});
</script>

<template>
  <div class="home-page" :class="{ 'loaded': isLoaded }">
    <!-- Hero Section with parallax effect -->
    <section class="hero-section">
      <div class="hero-content">
        <h1 class="hero-title">Welcome to OAXACA</h1>
        <p class="hero-subtitle">The best Mexican restaurant in Egham</p>
        
        <!-- Enhanced call-to-action area -->
        <div class="cta-container">
          <router-link to="/menu" class="btn btn-primary">Explore Our Menu</router-link>
        </div>
      </div>
    </section>
    
    <!-- Quick info section -->
    <section class="quick-info">
      <div class="info-card">
        <h3>Hours</h3>
        <p>Mon-Thu: 4pm-10pm<br>Fri-Sun: 4pm-10pm</p>
      </div>
      
      <div class="info-card">
        <h3>Location</h3>
        <p>199 High Street<br>Egham, TW20 9EX</p>
      </div>
      
      <div class="info-card">
        <h3>Contact</h3>
        <p>01784 123456<br>oaxaca@restaurant.com</p>
      </div>
    </section>
  </div>
</template>

<style scoped>
.home-page {
  padding: 0;
  max-width: 100%;
  margin: 0 auto;
  opacity: 0;
  transition: opacity 0.5s ease;
}

.home-page.loaded {
  opacity: 1;
}

/* Hero Section with improved styling */
.hero-section {
  background-image: url('https://via.placeholder.com/1600x900'); /* Higher resolution placeholder */
  background-size: cover;
  background-position: center;
  background-attachment: fixed; /* Parallax effect */
  min-height: 80vh;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  position: relative;
  overflow: hidden;
  margin-bottom: 2rem;
}

/* Improved overlay with gradient for better text contrast */
.hero-section::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(to bottom, rgba(0,0,0,0.3), rgba(0,0,0,0.7)); /* Gradient overlay */
  z-index: 1;
}

.hero-content {
  position: relative;
  z-index: 2;
  max-width: 800px;
  margin: 0 auto;
  padding: 2rem;
  text-align: center;
}

.hero-title {
  font-size: 4rem;
  margin-bottom: 1rem;
  font-weight: 800;
  letter-spacing: -1px;
  text-shadow: 2px 2px 4px rgba(0,0,0,0.5);
  animation: slideDown 1s ease-out;
}

.hero-subtitle {
  font-size: 1.75rem;
  margin-bottom: 2.5rem;
  font-weight: 300;
  text-shadow: 1px 1px 3px rgba(0,0,0,0.5);
  animation: slideDown 1.2s ease-out;
}

/* CTA container for the button */
.cta-container {
  display: flex;
  justify-content: center;
  margin-bottom: 2rem;
  animation: fadeIn 1.5s ease-out;
}

/* Primary button styling with improved hover effects */
.btn {
  padding: 0.85rem 1.75rem;
  border-radius: 50px;
  text-decoration: none;
  font-size: 1.1rem;
  font-weight: 600;
  letter-spacing: 0.5px;
  transition: all 0.3s ease;
  border: 2px solid transparent;
}

.btn-primary {
  background-color: var(--secondary, #42b983);
  color: white;
  box-shadow: 0 4px 12px rgba(66, 185, 131, 0.3);
}

/* Enhanced hover effects */
.btn-primary:hover {
  background-color: #3aa076;
  transform: translateY(-3px);
  box-shadow: 0 6px 15px rgba(66, 185, 131, 0.4);
}

/* Quick info section */
.quick-info {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 2rem;
  max-width: 1200px;
  margin: 0 auto 4rem auto;
  padding: 0 2rem;
}

.info-card {
  background-color: white;
  padding: 2rem;
  border-radius: 8px;
  text-align: center;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.info-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.12);
}

.info-card h3 {
  font-size: 1.4rem;
  margin-bottom: 0.75rem;
  color: #333;
}

.info-card p {
  color: #666;
  line-height: 1.6;
}

/* Better animations */
@keyframes slideDown {
  from {
    opacity: 0;
    transform: translateY(-30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes fadeIn {
  from {
    opacity: 0;
  }
  to {
    opacity: 1;
  }
}

/* Responsive adjustments */
@media (max-width: 768px) {
  .hero-title {
    font-size: 2.5rem;
  }
  
  .hero-subtitle {
    font-size: 1.25rem;
  }
  
  .cta-container {
    flex-direction: column;
    align-items: center;
    gap: 1rem;
  }
  
  .btn {
    width: 100%;
    max-width: 250px;
  }
  
  .quick-info {
    grid-template-columns: 1fr;
  }
}
</style>