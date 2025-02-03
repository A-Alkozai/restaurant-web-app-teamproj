import { createApp } from 'vue'

import App from './App.vue'
import MenuList from './views/MenuList.vue'

const app = createApp(App)
app.component('menu-list', MenuList)
app.mount('#app')
