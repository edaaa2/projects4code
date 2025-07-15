import Vue from 'vue'
import Vuex from 'vuex'
import {logout} from '@/api/api'

Vue.use(Vuex)

export default new Vuex.Store({
    state: {
        HOST: 'http://localhost:8080',
    },
    getters: {},
    mutations: {},
    actions: {
        logout() {
            return new Promise(resolve => {
                logout().then(() => {

                })
                resolve()
            })
        }
    },
    modules: {}
})
