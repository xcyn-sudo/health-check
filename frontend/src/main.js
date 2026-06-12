import './assets/main.css'

import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import Footer from './components/Footer.vue'
import 'font-awesome/css/font-awesome.min.css'

const app = createApp(App)

app.use(router)

app.component('Footer',Footer)

app.mount('#app')
