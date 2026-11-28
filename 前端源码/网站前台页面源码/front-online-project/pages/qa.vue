<template>  
    <div>  
      <button @click="fetchMovies">查询电影</button>  
      <ul v-if="movies.length">  
        <li v-for="movie in movies" :key="movie.id">{{ movie.title }}</li>  
      </ul>  
    </div>  
   </template>
   <script>  
   import axios from "axios";
   export default {  
    data() {  
      return {  
        ids: [1, 2, 4, 6], // 这里可以放置你想要查询的 id 列表  
        movies: [],  
      };  
    },  
    methods: {  
      async fetchMovies() {  
        try {  
          const response = await axios.post("/mIndex", {  
            ids: this.ids,  
          });  
          this.movies = response.data.list;  
        } catch (error) {  
          console.error("Error fetching movies:", error);  
        }  
      },  
    },  
   };  
   </script>  