//做二次封装的: 针对业务逻辑的封装
import newAxios from '../util/index'

//获取所有的商品和需求
function getAll(){
   //发送ajax请求
   return  newAxios.get("/order/list") ;
}

//获取所有的商品
function getAllOrders(key){
   if(key == "")
      key = ""
   //发送ajax请求
   return  newAxios.get(`/order/query/${key}`) ;
}

 let orderservice = {
    getAll,
    getAllOrders,
 }

 export default orderservice 