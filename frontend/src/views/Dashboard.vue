<template>

  <div class="container mt-5">

    <h2>
      Welcome To Dashboard
    </h2>

    <p>
      Login Successful ✅
    </p>

    <button
      class="btn btn-danger"
      @click="logout">

      Logout

    </button>

  </div>

</template>

<script setup>

import { useRouter } from 'vue-router'

const router = useRouter()

const logout = () => {

  localStorage.removeItem('token')

  router.push('/')
}

</script>