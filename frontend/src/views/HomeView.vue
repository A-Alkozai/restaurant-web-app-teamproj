<script setup>
import { onMounted, ref } from 'vue';

// Controls the fade-in page transition
const isLoaded = ref(false);

// Simulate initial page load animation
onMounted(() => {
  setTimeout(() => {
    isLoaded.value = true;
  }, 300);
});
</script>

<template>
  <div class="home-page" :class="{ 'loaded': isLoaded }">
    <!-- Main hero section with background image -->
    <section class="hero-section" aria-label="Welcome to Oaxaca restaurant">
      <div class="hero-content">
        <h1 class="hero-title">Welcome to OAXACA</h1>
        <p class="hero-subtitle">The Best Mexican Restaurant in Egham</p>
        
        <!-- Primary call-to-action -->
        <div class="cta-container">
          <router-link to="/menu" class="btn btn-primary">
            Explore Our Menu
            <span class="hover-effect" aria-hidden="true"></span>
          </router-link>
        </div>
      </div>
    </section>

    <!-- Information cards grid -->
    <section class="quick-info">
      <div class="info-card">
        <h3>Opening Hours</h3>
        <p>Mon-Thu: 4pm-10pm<br>Fri-Sun: 4pm-10pm</p>
      </div>
      
      <div class="info-card">
        <h3>Our Location</h3>
        <p>199 High Street<br>Egham, TW20 9EX</p>
      </div>
      
      <div class="info-card">
        <h3>Contact Us</h3>
        <p>01784 123456<br>oaxaca@restaurant.com</p>
      </div>
    </section>
  </div>
</template>

<style scoped>
/* Base page styles */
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

/* Hero section styling */
.hero-section {
  background-image: url('https://via.placeholder.com/1600x900'); /* TODO: Replace with actual restaurant image */
  background-size: cover;
  background-position: center;
  background-attachment: fixed;
  min-height: 85vh;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  position: relative;
  overflow: hidden;
  margin-bottom: 2rem;
}

/* Dark overlay for text contrast */
.hero-section::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(to bottom, rgba(0,0,0,0.4), rgba(0,0,0,0.8));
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

/* Responsive typography using modern clamp() */
.hero-title {
  font-size: clamp(2.5rem, 8vw, 4rem);
  margin-bottom: 1rem;
  font-weight: 800;
  letter-spacing: -1px;
  text-shadow: 2px 2px 4px rgba(0,0,0,0.5);
  animation: slideDown 1s ease-out;
}

.hero-subtitle {
  font-size: clamp(1.25rem, 4vw, 1.75rem);
  margin-bottom: 2.5rem;
  font-weight: 300;
  text-shadow: 1px 1px 3px rgba(0,0,0,0.5);
  animation: slideDown 1.2s ease-out;
}

/* Call-to-action button styling */
.cta-container {
  display: flex;
  justify-content: center;
  margin-bottom: 2rem;
  animation: fadeIn 1.5s ease-out;
}

.btn-primary {
  position: relative;
  padding: 0.85rem 2.5rem;
  border-radius: 50px;
  font-size: 1.1rem;
  font-weight: 600;
  background-color: var(--secondary);
  color: white;
  overflow: hidden;
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

/* Button hover effect layer */
.hover-effect {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(255,255,255,0.1);
  opacity: 0;
  transition: opacity 0.3s ease;
}

/* Interactive states */
.btn-primary:hover {
  transform: translateY(-3px);
  box-shadow: 0 6px 15px rgba(66, 185, 131, 0.4);
}

.btn-primary:hover .hover-effect {
  opacity: 1;
}

/* Information cards grid layout */
.quick-info {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 2rem;
  max-width: 1200px;
  margin: 0 auto 4rem auto;
  padding: 0 2rem;
}

/* Individual card styling */
.info-card {
  background-color: white;
  padding: 2rem;
  border-radius: 12px;
  text-align: center;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
  transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.1);
}

/* Card hover animation */
.info-card:hover {
  transform: translateY(-8px) scale(1.02);
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.12);
}

/* Typography for card content */
.info-card h3 {
  font-size: 1.4rem;
  margin-bottom: 0.75rem;
  color: var(--primary);
}

.info-card p {
  color: #666;
  line-height: 1.6;
  font-size: 0.95rem;
}

/* Keyframe animations */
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
</style>


