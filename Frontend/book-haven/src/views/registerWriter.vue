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
        v-model="last"
        color="primary"
        label="Enter your author name"
        variant="underlined"
      ></v-text-field>

      <template>
  <v-text-field
    v-model="email"
    color="primary"
    label="Email"
    variant="underlined"
    type="email"
  ></v-text-field>

  <v-text-field
    v-model="recoverEmail"
    color="primary"
    label="Recover Email"
    variant="underlined"
    type="email"
    :error-messages="emailError"
  ></v-text-field>
</template>

      <v-text-field
        v-model="password"
        color="primary"
        label="Password"
        placeholder="Enter your password"
        variant="underlined"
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
const recoverEmail = ref(null)
const emailError = ref('')
const password = ref(null)
const confirmPassword = ref(null)
const passwordError = ref('')
const terms = ref(false)

const checkEmailMatch = () => {
  if (recoverEmail.value && email.value !== recoverEmail.value) {
    emailError.value = 'Emails do not match'
  } else {
    emailError.value = ''
  }
}

const checkPasswordMatch = () => {
  if (confirmPassword.value && password.value !== confirmPassword.value) {
    passwordError.value = 'Passwords do not match'
  } else {
    passwordError.value = ''
  }
}

// Auto-check when typing
watch(recoverEmail, () => {
  checkEmailMatch()
})

watch(confirmPassword, () => {
  checkPasswordMatch()
})
</script>