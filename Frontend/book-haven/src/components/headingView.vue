<template>
<v-app-bar app color="light-blue" dense dark>
   <a class="navtitle" href="/">Book</a>
   
   <v-spacer></v-spacer>
<router-link class="mx-2 navlink" to="/">Home</router-link>

<span v-if="isLogin"></span>
<router-link v-if="!isLogin" class="mx-2 navlink" to="/register">Acount Registeration</router-link>

<span v-if="!isLogin">|</span>
<router-link v-if="!isLogin" class="mx-2 navlink" to="/login">Login</router-link>

<span v-if="isLogin"></span>
<a v-if="isLogin" class="mx-2 navlink" @click="logout()">Logout</a>
</v-app-bar>

</template>

<script>

export default{
    name:"heading",

    data:() =>({
        loginUser: {},
        isLogin: false,
    }),

    created(){
        this.loginUser=this.$store.state.loginUser;
        this.$store.watch(
            ()=> {
                return this.$store.state.loginUser;

            },
            (newVal, oldVal) => {
                this.loginUser=newVal;
            },
            {
                deep:true,
            }
        );
        this.isLogin=this.$store.state.isLogin;
        this.$store.watch(
            ()=> {
                return this.$store.state.isLogin;
            },
            (newVal, oldVal)=> {
                this.isLogin=newVal;
            },
           {
            deep: true,
           } 
        );
    },
    methods: {
        logout(){
            this.$store.commit("logout");
            if(this.$route.path !="/"){
                this.$route.push({path:"/"});
            }
        },
    },
}

</script>

<style scoped>

.navlink{
    color:aliceblue !important;
    text-decoration: none;
}

.navlink:hover{
    cursor: pointer;
    text-decoration: underline;
}

.navtittle{
    color:bisque !important;
    text-decoration: none;
    cursor: pointer !important;
}

</style>