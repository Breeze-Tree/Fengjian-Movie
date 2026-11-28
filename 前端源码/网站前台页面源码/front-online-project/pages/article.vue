<template>
    <div>
      <span class="collect" v-on:click="collectclick">
        <i>
          <img
            style="width:20px;height:20px"
            :class="{ grayscale: isGray, png: png }"
            src="~assets/img/DM_20230826201220_001.png"
          >
        </i>
        <i>收藏</i>
      </span>
    </div>
  </template>
  
  <script>
  export default {
    data() {
      return {
        isGray: true, // 控制图片是否为灰度
        png: true // 控制图片是否显示png样式
      };
    },
    methods: {
      collectclick() {
        this.isGray = !this.isGray; // 切换图片颜色状态
      }
    }
  }
  </script>
  
  <style scoped>
  .grayscale {
    filter: grayscale(100%);
  }
  </style>