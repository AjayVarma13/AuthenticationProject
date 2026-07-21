<template>

  <div class="full-page">

    <div class="auth-card">

      <h2 class="text-center mb-4">
        Create Account
      </h2>

      <input
        class="form-control mb-3"
        v-model="username"
        placeholder="Username">

      <input
        class="form-control mb-3"
        v-model="email"
        placeholder="Email">

      <input
        type="password"
        class="form-control mb-3"
        v-model="password"
        placeholder="Password">

      <button
        class="btn btn-success w-100"
        @click="registerUser">

        Register

      </button>

      <div class="text-center mt-3">

        <router-link to="/">
          Back To Login
        </router-link>

      </div>

    </div>

  </div>

</template>

<script setup>

import { ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../services/api'

const router = useRouter()

const username = ref('')
const email = ref('')
const password = ref('')

const registerUser = async () => {

  try {

    await api.post(
      '/auth/register',
      {
        username: username.value,
        email: email.value,
        password: password.value
      }
    )

    alert('Registration Successful')

    router.push('/')

  } catch (error) {

    alert('Registration Failed')
  }
}

</script>