<template>
  <div class="full-page">

    <div class="auth-card">

      <h2 class="text-center mb-4">
        Login
      </h2>

      <input
        class="form-control mb-3"
        v-model="username"
        placeholder="Username">

      <input
        type="password"
        class="form-control mb-3"
        v-model="password"
        placeholder="Password">

      <button
        class="btn btn-primary w-100"
        @click="login">

        Login

      </button>

      <div class="text-center mt-3">

        <router-link to="/register">
          Create Account
        </router-link>

      </div>

      <div
        v-if="message"
        class="text-danger mt-3">

        {{ message }}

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
const password = ref('')
const message = ref('')

const login = async () => {

  try {

    const response = await api.post(
      '/auth/login',
      {
        username: username.value,
        password: password.value
      }
    )

    localStorage.setItem(
      'token',
      response.data.token
    )

    router.push('/dashboard')

  } catch (error) {

    message.value = 'Invalid username or password'
  }
}

</script>