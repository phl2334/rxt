//做一次封装 : 针对axios对象本身的封装
import axios from 'axios'

let newAxios = axios.create({
    baseURL: '/api',   
    timeout:20000
})

export default newAxios