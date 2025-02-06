import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useMenuStore = defineStore('menu', () => {
  const menuItems = ref([])
  const apiUrlBase = 'htpp://localhost:2800'

  async function getMenuItems() {
    let response = await fetch(apiUrlBase + '/api/getMenu')
    let json = await response.json()
    menuItems.value = json
  }

  return { menuItems, getMenuItems }

})
