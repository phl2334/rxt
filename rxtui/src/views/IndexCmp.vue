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
                       <hr>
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
              <p>1、福建闽南泉州官桥正宗农家手工自制地瓜粉红薯淀粉番薯粉无添加剂</p>
              <p>2、新疆小红杏吊干杏新鲜杏子农产品应季1斤装水果特甜小白杏净重4斤</p>
              <p>3、云南特产冬季水果大香蕉新鲜当季10斤农产品直销土特产农家孕妇水</p>
              <p>4、山东大葱新鲜5斤时令蔬菜东北香葱包邮蘸酱铁杆章丘10号助农产品</p>
              <p>5、高端消费人群厨房食材 大别山野生羊肚菌干货煲汤菌菇类特产50克</p>
              <p>6、东北鸡心果5斤锦绣海棠果特产玫瑰小苹果花红沙果孕妇新鲜水果。原产地直发，酸甜可口</p>
              <p>7、白溪豆腐干香干湖南新化特产农家石磨手工风味柴火烟熏非武冈豆干</p>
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
    display: flex;
    justify-content: space-between;
    padding-left: 70px;
    padding-right: 30px;
    padding-top: 20px;
    padding-bottom: 50px;
    box-sizing: border-box;
    background-color: #F9F9F9;

    .left {
        width: 74%;
        height: 100%;
        display: flex;
        flex-direction: column;
        align-items: start;
        padding-top: 10px;
        padding-left: 20px;
        box-sizing: border-box;
        border: white solid 1px;
        background-color: white;
        border-radius: 10px;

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
      background-color: white;
      border-radius: 10px;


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
  .list {
    max-width: 500px;
    font-size: 14px;
    color: #333333;
    line-height: 1.8;
    padding: 10px;
  }
  .list p {
    margin: 0 0 12px 0;
    text-align: justify;
    word-wrap: break-word;
  }
}
</style>