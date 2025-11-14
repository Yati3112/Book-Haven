<template>
  <div>

<v-row>
  <v-col cols="2">
    <v-card class="mx-auto">
      <v-navigation-drawer permanent>
        <v-list dense nav>
          <v-list-item 
          v-for="(cat, index) in bookCategoryList":key="index"
          link
          @click="onClickCategory(cat)">
        <v-list-item-content>
          <v-list-item-title>{{ cat.name }}</v-list-item-title>
        </v-list-item-content>
        </v-list-item>
        </v-list>
      </v-navigation-drawer>
    </v-card>
  </v-col>


<v-col cols="10">
  <v-row>
    <v-col cols="3" v-for="(book, index) in bookList" :key="index">
      <v-card @click="goToBookDetails(book)" height="450">
        <v-card-text>
         
          <div class="text-h6">{{ book.title }}</div>
          <div class="text-body-1">{{ book.budget }}</div>
          <div v-show="book.adult" class="text-body-1">Adult</div>
        </v-card-text>
      </v-card>
    </v-col>
  </v-row>
</v-col>
</v-row>

  </div>
  </template>

  <script>
import utils from "../utils/utils";

export default{
  name: "home",

  components: {},
  date(){
    return{
      localDomain: utils.constant.localDomain,

      catList:[],
      bookList:[],

      bookCategoryList:[],
    };
  },

  async created(){
    await this.fetchBookCategories();
    await this.fetchBook();
  },

  methods:{
    async fetchBook(){
      const resp= await utils.http.get("/book");
      if (resp && resp.status === 200){
        const data = await resp.json();
        if(date) {
          this.bookList=data;
        }
      }
    },

    async fetchBookCategories(){
      const resp=await utils.http.get("/admin/category");
      if(resp && resp.status===200){
        const data= await resp.json();

        if(data) {
          this.bookCategoryList=data;
        }
      }
    },
      goToBookDetails(book) {
        this.$route.push({
          path:"/book_details/" + book.id,

        });
      },

      async onClickCategory(cat){
        const resp=await utils.http.get("/book/category/" + cat.id);
        if(resp && resp.status===200){
          const data= await resp.json();
          if (data){
            this.bookList = data;
          }
        }
      },
    },
  };

</script>