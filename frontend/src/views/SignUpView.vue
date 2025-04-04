<script setup>
import { ref, computed } from "vue";
import { useRouter } from "vue-router";
import axios from "@/utils/axios";

let firstname = "";
let lastname = "";
let email = "";
let password = ref("");
let confirmPassword = "";
let showPassword = ref(false);
const router = useRouter();

const showMessage = ref(false);
const message = ref('');

// Password strength related refs
const strengthPercentage = ref(0);
const strengthText = ref("");
const strengthClass = ref("");

// Computed property for password requirements
const passwordRequirements = computed(() => {
  return {
    hasMinLength: password.value.length >= 8,
    hasUpperCase: /[A-Z]/.test(password.value),
    hasNumber: /[0-9]/.test(password.value),
    hasSpecialChar: /[^A-Za-z0-9]/.test(password.value)
  };
});

// Check password strength
const checkPasswordStrength = () => {
  let strength = 0;
  const length = password.value.length;
  
  // Length contributes up to 50% of total score
  strength += Math.min(50, (length * 5));
  
  // Complexity contributes remaining 50%
  if (length > 0) {
    if (passwordRequirements.value.hasUpperCase) strength += 10;
    if (passwordRequirements.value.hasNumber) strength += 10;
    if (passwordRequirements.value.hasSpecialChar) strength += 10;
    if (length > 8) strength += 20;
  }
  
  // Ensure score doesn't exceed 100%
  strengthPercentage.value = Math.min(100, strength);
  
  // Set strength level text and color class
  if (strength < 40) {
    strengthText.value = "Weak";
    strengthClass.value = "weak";
  } else if (strength < 70) {
    strengthText.value = "Medium";
    strengthClass.value = "medium";
  } else {
    strengthText.value = "Strong";
    strengthClass.value = "strong";
  }
};

const signUp = async () => {
  if (password.value !== confirmPassword) {
    alert("Passwords do not match!");
    return;
  }
  try {
    const response = await axios.post(`/auth/register`, {
      firstname: firstname,
      lastname: lastname,
      username: email,
      password: password.value,
      role: "CUSTOMER", // Default role for signup
    });
    if (response.status === 200) {
      message.value = "Account Registered Successfully!";
      showMessage.value = true;
      
      // Hide message and redirect after delay
      setTimeout(() => {
        showMessage.value = false;
        router.push("/login");
      }, 1000);
    }
  } catch (error) {
    console.log(error);
    const errorMessage =
      error.response?.data?.message || "An error occurred during registration";
    alert(errorMessage);
  }
};
</script>

<template>
  <p v-if="showMessage" class="cart-message">{{ message }}</p>
  <div class="signup-container">
    <div class="signup-card">
      <h2>Sign Up</h2>
      <form @submit.prevent="signUp">
        <div class="input-group">
          <input
            type="text"
            v-model="firstname"
            placeholder="First Name"
            required
          />
        </div>
        <div class="input-group">
          <input
            type="text"
            v-model="lastname"
            placeholder="Last Name"
            required
          />
        </div>
        <div class="input-group">
          <input type="email" v-model="email" placeholder="Email" required />
        </div>
        <div class="input-group">
          <input
            :type="showPassword ? 'text' : 'password'"
            v-model="password"
            @input="checkPasswordStrength"
            placeholder="Password"
            required
          />
          <!-- Password strength meter -->
          <div class="password-strength" v-if="password.length > 0">
            <div 
              class="strength-meter" 
              :class="strengthClass"
              :style="{ width: strengthPercentage + '%' }"
              aria-hidden="true"
            ></div>
            <span class="strength-text">{{ strengthText }}</span>
          </div>
        </div>
        <div class="input-group">
          <input
            :type="showPassword ? 'text' : 'password'"
            v-model="confirmPassword"
            placeholder="Confirm Password"
            required
          />
        </div>
        <div class="password-info">
          <p>Password must be at least 8 characters and must contain:</p>
          <ul>
            <li :class="{ 'requirement-met': passwordRequirements.hasUpperCase }">
              At least 1 uppercase character
            </li>
            <li :class="{ 'requirement-met': passwordRequirements.hasNumber }">
              At least 1 numerical character (0 to 9)
            </li>
            <li :class="{ 'requirement-met': passwordRequirements.hasSpecialChar }">
              At least 1 special character
            </li>
          </ul>
        </div>
        <div class="checkbox-group">
          <input type="checkbox" id="showPassword" v-model="showPassword" />
          <label for="showPassword">Show Password</label>
        </div>
        <button type="submit" class="signup-btn">SIGN UP</button>
      </form>
      <p class="login-link">
        Already have an account? <router-link to="/login">Login</router-link>
      </p>
    </div>
  </div>
</template>

<style scoped>
/* Background */
.signup-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: linear-gradient(
    to right,
    var(--secondary),
    var(--secondary-hover)
  );
}

/* Sign-Up Card */
.signup-card {
  background: white;
  padding: 2rem;
  border-radius: var(--border-radius);
  box-shadow: var(--shadow);
  text-align: center;
  width: 350px;
}

/* Input Fields */
.input-group input {
  width: 100%;
  padding: 12px;
  margin: 10px 0;
  border: 1px solid #ccc;
  border-radius: var(--border-radius);
  font-size: 1rem;
  outline: none;
}

/* Checkbox */
.checkbox-group {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 0.9rem;
  margin: 10px 0;
}

/* Sign Up Button */
.signup-btn {
  background: var(--secondary);
  color: white;
  border: none;
  padding: 12px;
  width: 100%;
  font-size: 1rem;
  border-radius: var(--border-radius);
  cursor: pointer;
  transition: 0.3s;
}

.signup-btn:hover {
  background: var(--secondary-hover);
}

/* Links */
.login-link {
  margin-top: 10px;
  font-size: 0.9rem;
}

.login-link a {
  color: var(--secondary);
  text-decoration: none;
}

.login-link a:hover {
  text-decoration: underline;
}

.password-info {
  text-align: left;
  font-size: 0.8rem;
  margin: 10px 0;
}

.password-info ul {
  margin: 5px 0 0 20px;
}

.password-info li {
  color: #666;
}

.password-info li.requirement-met {
  color: #3aa076;
  font-weight: bold;
}

/* Password strength meter */
.password-strength {
  margin-top: -5px;
  margin-bottom: 10px;
  height: 5px;
  background: #f0f0f0;
  border-radius: 3px;
  overflow: hidden;
  position: relative;
}

.strength-meter {
  height: 100%;
  transition: width 0.3s ease, background 0.3s ease;
}

/* Strength level colors */
.strength-meter.weak {
  background: #ff4d4d; /* Red for weak */
}

.strength-meter.medium {
  background: #ffa500; /* Orange for medium */
}

.strength-meter.strong {
  background: #3aa076; /* Green for strong */
}

.strength-text {
  display: block;
  font-size: 0.8rem;
  color: #666;
  text-align: right;
  margin-top: 3px;
}

.cart-message {
  position: fixed;
  inset: 0px;
  height: 3rem;
  width: fit-content;
  margin: auto;
  background-color: #4CAF50;
  color: white;
  padding: 10px 10px;
  text-align: center;
  border-radius: 5px;
  z-index: 2;
  box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.3);
}
</style>