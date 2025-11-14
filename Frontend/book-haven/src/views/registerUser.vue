<template>
  <v-card
    class="mx-auto"
    max-width="344"
    title="User Registration"
  >
    <v-container>
      <v-text-field
        v-model="first"
        color="primary"
        label="Enter your name"
        variant="underlined"
      ></v-text-field>

      <v-text-field
        v-model="email"
        color="primary"
        label="Email"
        variant="underlined"
      ></v-text-field>

      <v-text-field
        v-model="password"
        color="primary"
        label="Password"
        placeholder="Enter your password"
        variant="underlined"
        type="password"
  ></v-text-field>

  <v-text-field
    v-model="confirmPassword"
    color="primary"
    label="Re-type Password"
    placeholder="Enter your password"
    variant="underlined"
    type="password"
    :error-messages="passwordError"
    @input="checkPasswordMatch"
  ></v-text-field>

      <v-checkbox
        v-model="terms"
        color="secondary"
        label="I agree to site terms and conditions"
      ></v-checkbox>
    </v-container>

    <v-divider></v-divider>

    <v-card-actions>
      <v-spacer></v-spacer>

      <v-btn color="success">
        Complete Registration

        <v-icon icon="mdi-chevron-right" end></v-icon>
      </v-btn>
    </v-card-actions>
  </v-card>
</template>
<script setup>
import { ref, watch } from 'vue'

const first = ref(null)
const email = ref(null)
const password = ref(null)
const confirmPassword = ref(null)
const passwordError = ref('')
const terms = ref(false)

const checkPasswordMatch = () => {
  if (confirmPassword.value && password.value !== confirmPassword.value) {
    passwordError.value = 'Passwords do not match'
  } else {
    passwordError.value = ''
  }
}

// Optional: Auto-check whenever confirmPassword changes
watch(confirmPassword, () => {
  checkPasswordMatch()
})
</script>