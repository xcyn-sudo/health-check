<template>
  <!-- 总容器 -->
  <div class="wrapper">
    <header>
      <i class="fa fa-angle-left" onclick="history.go(-1)"></i>
      <p>我的预约</p>
      <div></div>
    </header>
    <div class="top-ban"></div>

    <ul>
      <li v-for="(order, index) in ordersArr" :key="order.orderId">
        <div class="left">
          <p>{{ order.orderDate }}</p>
          <p>{{ order.setmeal.name }}</p>
        </div>
        <div class="right" @click="cancelAppointment(index)">
          {{ order.showCancel == true ? "取消预约" : "" }}
        </div>
      </li>
    </ul>

    <div class="bottom-ban"></div>
    <Footer></Footer>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import axios from "../axios";
import { useRouter } from "vue-router";
import { getSessionStorage, setSessionStorage } from "@/common";
import dayjs from "dayjs";

// 路由
const router = useRouter();

// 响应式数据

const ordersArr = ref([]);

const cancelAppointment=(index)=>{
    //算法：1.先取消预约  2.跳转到取消成功页面
     axios
    .get("/api/cancelOrder/" + ordersArr.value[index].orderId)
    .then((response) => {
        if(response.data.code==200){
            alert('取消成功');
            //跳转到取消成功页面
            router.push('/appointmentCancel')
        }else{
            alert('取消失败');
            return;
        }
    }).catch((e)=>{
        console.log("e:"+e)
    });
}

// 查询订单数组方法
const loadOrdersArr = () => {
  axios
    .get("/api/listOrdersByUserId/" + getSessionStorage("user").userId)
    .then((response) => {
      if (response.data.code === 200) {
        ordersArr.value = response.data.data;
        //想：第一种情况：大于当前日期两天显示 取消预约   第二种情况：小于两天或者时间已过  不可取消或者已过期
        for (let i = 0; i < ordersArr.value.length; i++) {
          let order = ordersArr.value[i]; // 当前订单
          let checkTime = dayjs(order.orderDate); // 转成dayjs对象
          let now = dayjs(); // 当前时间

          // 规则：大于48小时 → 可取消
          if (checkTime.diff(now, "hour") >= 48) {
            order.showCancel = true;
          } else {
            order.showCancel = false;
          }

          //   if(ordersArr[i].orderDate.diff(dayjs(),'hour')>48){
          //     ordersArr[i].showCancel=true;
          //   }else{
          //     ordersArr[i].showCancel=false;
          //   }
        }
      } else {
        alert(response.data.message);
      }
    })
    .catch((error) => {
      console.log("error:" + error);
    });
};

loadOrdersArr();
</script>

<style scoped>
/*********************** 总容器 ***********************/
.wrapper {
  width: 100%;
  height: 100%;
  background-color: #f9f9f9;
}

/*********************** header ***********************/
header {
  width: 100%;
  height: 15.7vw;
  background-color: #fff;

  position: fixed;
  left: 0;
  top: 0;

  display: flex;
  align-items: center;
  justify-content: space-between;

  box-sizing: border-box;
  padding: 0 3.6vw;
}
header .fa {
  font-size: 8vw;
}

/*********************** footer ***********************/
footer {
  width: 100%;
  height: 14.2vw;
  box-sizing: border-box;
  border-top: solid 1px #e9e9e9;
  background-color: #fff;

  position: fixed;
  left: 0;
  bottom: 0;
}
footer ul {
  width: 100%;
  height: 14.2vw;
  display: flex;
  align-items: center;
  justify-content: space-around;
}
footer ul li {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;

  font-size: 3vw;
  color: #999;

  user-select: none;
  cursor: pointer;
}
footer ul li .fa {
  font-size: 5vw;
}

/*********************** common样式 ***********************/
.top-ban {
  width: 100%;
  height: 15.7vw;
}
.bottom-ban {
  width: 100%;
  height: 14.2vw;
}

/*********************** ul ***********************/
ul {
  width: 86vw;
  margin: 0 auto;
}
ul li {
  width: 100%;
  height: 14vw;
  border-bottom: solid 1px #eee;

  display: flex;
  justify-content: space-between;
  align-items: center;
}
ul li .left {
  user-select: none;
  cursor: pointer;
}
ul li .left p:first-child {
  color: #555;
  font-size: 3.3vw;
}
ul li .left p:last-child {
  color: #333;
  font-size: 4.2vw;
  font-weight: 600;
}
ul li .right {
  font-size: 4vw;
  color: #e6a23c;
}
</style>