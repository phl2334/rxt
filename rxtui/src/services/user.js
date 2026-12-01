//做二次封装的: 针对业务逻辑的封装
import newAxios from '../util/index'

//针对用户定义一些方法

//获取所有的用户
function getAll(){
   //发送ajax请求
   return  newAxios.get("/users") ;
}

//获取单个用户
function getUserByQueryId(id){
    //发送ajax请求
    return  newAxios.get(`/users/user?id=${id}`) ;
 }

  //登录
async function login(userName,pass,type){
   
    //发送ajax请求
    return  newAxios.post("/user/login",null,{params: {userName,pass,type}}) ;
 }

 //获取单个用户
async function getUserByParamsId(id){
    //发送ajax请求
    return  newAxios.get(`/user/query/${id}`) ;
 }

  //添加用户
async function add(user){
   // console.log("user:::" , user)
    //发送ajax请求
   return  newAxios.post("/user/add",user) ;
 }

   //修改用户
function update(user){
    //发送ajax请求 put请求
    return  newAxios.put("/users/update",user) ;
 }

    //删除用户
function remove(id){
    //发送ajax请求  delete请求
    return  newAxios.delete(`/users/delete?id=${id}`,user) ;
 }

 let userservice = {
    getAll,
    getUserByQueryId,
    getUserByParamsId,
    add ,
    update,
    remove,
    login
 }

 export default userservice 