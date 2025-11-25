<template>
  <div>{{ message }}</div>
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
        v-model="author"
        color="primary"
        label="Enter your author name"
        variant="underlined"
      ></v-text-field>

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
        :error-messages="recoverEmail && email && email === recoverEmail ? 'Recovery email must be different from main email' : ''"      ></v-text-field>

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
        :error-messages="confirmPassword && password !== confirmPassword ? 'Passwords do not match' : ''"      ></v-text-field>

      <v-select
        v-model="gender"
        :items="genderOptions"
        label="Gender"
        variant="underlined"
        color="primary"
      ></v-select>

      <v-checkbox
        v-model="terms"
        color="secondary"
        label="I agree to site terms and conditions"
      ></v-checkbox>
    </v-container>

    <v-divider></v-divider>

    <v-card-actions>
      <v-spacer></v-spacer>

      <v-btn color="success" @click="writerRegister()">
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
      author: "",
      email: "",
      recoverEmail: "",
      password: "",
      confirmPassword: "",
      gender: "",
      terms: false,
      message: "",
      
      genderOptions: ["Male", "Female", "Prefer not to say"],
      
      errorAlert: false,
      loading: false,
      
      rules: {
        required: value => !!value || 'This field is required',
        email: value => /.+@.+\..+/.test(value) || 'Email must be valid',
        minLength: value => value.length >= 8 || 'Password must be at least 8 characters',
        passwordMatch: value => value === this.password || 'Passwords do not match',
        differentEmail: value => value !== this.email || 'Recovery email must be different from main email',
        terms: value => value === true || 'You must agree to the terms and conditions'
      }
    };
  },

  methods: {
    async writerRegister() {
      const { valid } = await this.$refs.registerForm.validate();
      
      if (valid) {
        this.errorAlert = false;

        try {
          this.loading = true;

          // API Call
          const resp = await utils.http.post("/writer/register", {
            name: this.name,
            author: this.author,
            gmail: this.email,
            recoverEmail: this.recoverEmail,
            password: this.password,
            gender: this.gender
          });
          
          if (resp.status === 200) {
            const data = await resp.json();
            if (data) {
              this.$store.commit("setLoginWriter", data);
              
              if (data.role === "writer") {
                this.$router.push({ path: "/writer" });
              } else {
                this.$router.push({ path: "/" });
              }
            }
          } else {
            this.errorAlert = true;
          }
        } catch (error) {
          console.error("Registration error:", error);
          this.errorAlert = true;
        } finally {
          this.loading = false;
        }
      }
    },
  },
}
</script>