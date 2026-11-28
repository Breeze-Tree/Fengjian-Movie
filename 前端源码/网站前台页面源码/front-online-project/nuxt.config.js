module.exports = {
  /*
  ** Headers of the page
  */
  head: {
    title: 'fjzy',
    meta: [
      { charset: 'utf-8' },
      { name: 'viewport', content: 'width=device-width, initial-scale=1' },
      { hid: 'description', name: 'description', content: 'description' }
    ],
    link: [
      { rel: 'icon', type: 'image/x-icon', href: '/favicon.ico' }
    ]
  },
  /*
  ** Customize the progress bar color
  */
  loading: { color: '#3B8070' },
  // modules: [
  //   'element-ui/nuxt'
  // ],
  /*
  ** Build configuration
  */
  build: {
    /*
    ** Run ESLint on save
    */
    // transpile: [/^element-ui/],
    extend (config, { isDev, isClient }) {
      if (isDev && isClient) {
        config.module.rules.push({
          enforce: 'pre',
          test: /\.(js|vue)$/,
          loader: 'eslint-loader',
          exclude: /(node_modules)/
        })
      }
    }
  },
  // css: [
  //   'element-ui/lib/theme-chalk/index.css'
  // ],
  plugins: [
        { src: '~/plugins/nuxt-swiper-plugin.js', ssr: false },
        { src: '~/plugins/ai-assistant.client.js', ssr: false, mode: 'client' }
      ],
      css: [
        'swiper/dist/css/swiper.css'
      ]
}

