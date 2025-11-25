<template>
  <v-card
    class="mx-auto"
    max-width="344"
    title="User Registration"
  >
  <v-form ref="registerForm" v-model="registerForm">
    <v-container>
      <v-text-field
        v-model="name"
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

      <v-btn color="success" @click="userRegister">
        Complete Registration

        <v-icon icon="mdi-chevron-right" end></v-icon>
      </v-btn>
    </v-card-actions>
    </v-form>
  </v-card>
</template>

<script>
import utils from '@/utils/utils';

export default {
  name: "writerRegister",

  data() {
    return {
      name: "",
      email: "",
      password: "",
      confirmPassword: "",
      terms: false,
      message: "",
      
      
      errorAlert: false,
      loading: false,
      
      rules: {
        required: value => !!value || 'This field is required',
        email: value => /.+@.+\..+/.test(value) || 'Email must be valid',
        minLength: value => value.length >= 8 || 'Password must be at least 8 characters',
        passwordMatch: value => value === this.password || 'Passwords do not match',
        terms: value => value === true || 'You must agree to the terms and conditions'
      }
    };
  },

  methods: {
    async userRegister() {
      //const { valid } = await this.$refs.registerForm.validate();

          // API Call
          const resp = await utils.http.post("/user/register", {
            name: this.name,
            gmail: this.email,
            password: this.password,
          });
          
          if (resp.status === 200) {
            const data = await resp.json();
            if (data) {
              console.log("setLoginUser", data);
              
            
          }
          else {
            console.log("error");
          }
  }
}
      }
    }
</script>