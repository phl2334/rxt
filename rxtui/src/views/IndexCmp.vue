<template>
    <div id = "indexcmp">
        <!-- 左边的商品列表 -->
        <div class = "left">
            <div class = "searchinput">
                <el-input v-model="key" style="width: 280px;height: 35px;" @keydown.enter = "search" />
                <div class = "icon" @click="search"><el-icon color = "white"><Search /></el-icon></div>
            </div>
            <!-- 热门搜索-->
            <div class = "searchtext">
                 热门搜索: 
                 <span @click = "search('苹果')">苹果</span>&nbsp;&nbsp;&nbsp;
                 <span @click="search('新疆哈密瓜')">新疆哈蜜瓜</span>&nbsp;&nbsp;&nbsp;
                 <span @click="search('樱桃')">樱桃</span>&nbsp;&nbsp;&nbsp;
            </div>
             <!-- 商品列表 -->
            <div class = "list">
                <div v-if = "list.length == 0">
                       库中暂时没有商品
                </div>
                <div else>
                     <li v-for = "p in list" :key = "p.orderId">
                        <OrderCmp :order = "p"></OrderCmp>
                    </li>
                </div>
            </div>
        </div>
       

        <!-- 右边的热门信息 -->
        <div class = "right">
            <div class = "btn">
                  <button>免费发布信息</button>
            </div>
            <div class = "hotinfo">
                近期热门信息
            </div>
            <div class = "list">

            </div>
        </div>
    </div>
</template>

<script setup>
import { Search } from '@element-plus/icons-vue'
import orderservice from '@/services/order';
import { onMounted ,reactive,ref } from 'vue';
import OrderCmp from '@/components/OrderCmp.vue';

//定义搜索关键字
let key = ref("")
//定义数组，存放3个商品
let list = reactive([])

let listinfo = reactive([])

//在钩子函数中查询数据
onMounted(async () =>{
    //发送请求获取数据
    let ps = (await orderservice.getAll()).data

    for(let i = 0 ;i<7;i++){
        listinfo.push(ps.obj[i].content)
    }
    
    for(let i = 0 ;i<3;i++){
        list.push(ps.obj[i])
    }

    console.log("listinfo:" ,listinfo);
})

//搜索商品
let search = async (content) =>{
     console.log("content::" , content , typeof(content));

     if(typeof(content) == "string")
        key.value = content
     
      //查询商品
      let ps = (await orderservice.getAllOrders(key.value)).data

      if(ps.obj.length > 3)
         ps.obj.length = 3 

      //在添加新的数据之前，应先清空list中原来的数据
      list.length = 0 
      for(let i = 0 ;i<ps.obj.length;i++){
        list.push(ps.obj[i])
      }

      console.log("ps:::" , ps.obj);
      
}
</script>

<style lang="scss" scoped>
#indexcmp{
    width: 100%;
    height: 650px;
    display: flex;
    justify-content: space-between;
    padding-left: 70px;
    padding-right: 30px;
    box-sizing: border-box;

    .left {
        width: 74%;
        height: 100%;
        display: flex;
        flex-direction: column;
        background-color: pink;
        align-items: start;
        padding-top: 10px;
        padding-left: 20px;
        box-sizing: border-box;

        .searchinput{
            display: flex;

            .icon {
                width: 35px;
                height: 35px;
                border-radius: 5px;
                background-color: #668D2F;
                line-height: 35px;
                cursor: pointer;
            }
        }

        .searchtext{
            font-size: 15px;
            font-weight: 500;
            margin-top: 5px;
            margin-bottom: 10px;

            span {
                color: #1544bb ;
                cursor: pointer;
            }
        }

        .list {
            width: 100%;
            height: 100%;

            li {
                list-style-type: none;
                margin-top: 10px;
                margin-bottom: 15px;
            }

        }
    }

    .right {
        width: 24%;
        height: 100%;
        border: 2px solid blue  ;
        background-color: pink;

       .btn {
          width: 100%;
          height: 80px;
          text-align: center;
          line-height: 80px;

          button {
            width: 150px;
            height: 35px;
            color: white ;
            background-color: #99B63A;
            border-radius: 5px;
            border-width: 0px;
            font-size: 15px;
          }
       }

       .hotinfo {
            width: 100%;
            text-align: left;
            padding-left: 10px;
            font-size: 20px;
            font-weight: 500;
       }
    }
}
</style>