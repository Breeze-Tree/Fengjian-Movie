<template>
  <div style="padding:30px;">
    <el-alert :closable="false" title="menu 2" />
  </div>
</template>

<!-- <template>
  <div>
    <video ref="videoPlayer" class="video-js" controls>
      <source :src="videoUrl" type="video/mp4" />
    </video>
  </div>
</template>

<script>
import videojs from 'video.js';
import 'video.js/dist/video-js.css';

export default {
  data() {
    return {
      videoUrl: 'https://www.ixigua.com/iframe/6831398088721039884?autoplay=0'
    };
 },
  mounted() {
    // 在组件挂载后初始化video.js播放器
    this.player = videojs(this.$refs.videoPlayer);
  },
  beforeDestroy() {
    // 在组件销毁前销毁video.js播放器
    if (this.player) {
      this.player.dispose();
    }
  }
};
</script> -->