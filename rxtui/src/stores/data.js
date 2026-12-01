import { defineStore } from "pinia";
import { computed, reactive, ref } from "vue";

//组合式写法： vue3推荐的写法
export const useDataStore = defineStore("data",() =>{
    //state
    //登录用户
    let loginuser = reactive({})

    // //getters: 计算属性
    // let nn = computed(() => n.value + 20)
    // //actions
    // function show(){
    //     // this.n = 400
    //     n.value = 500
    // }

    //必须暴露数据: 因为此种写法类似于setup函数的写法
    return {loginuser}

})