<template>
  <!-- 总容器 -->
  <div class="wrapper">
    <header>
      <i class="fa fa-angle-left" onclick="history.go(-1)"></i>
      <p>确认您的订单</p>
      <div></div>
    </header>
    <div class="top-ban"></div>

    <section>
      <div class="title">
        <p>体检人信息</p>
      </div>
      <table>
        <tr>
          <td>姓名:</td>
          <td>{{ users.realName }}</td>
        </tr>
        <tr>
          <td>证件号码:</td>
          <td>{{ users.identityCard }}</td>
        </tr>
        <tr>
          <td>出生日期:</td>
          <td>{{ users.birthday }}</td>
        </tr>
        <tr>
          <td>手机号码:</td>
          <td>{{ users.userId }}</td>
        </tr>
      </table>
      <div class="title">
        <p>体检日期</p>
      </div>
      <table>
        <tr>
          <td>{{ orderDate }}</td>
        </tr>
      </table>
      <div class="title">
        <p>体检机构</p>
      </div>
      <table>
        <tr>
          <td colspan="2">沈阳熙康云医院-和平院区</td>
        </tr>
        <tr>
          <td>营业时间:</td>
          <td>{{ hospital.businessHours }}</td>
        </tr>
        <tr>
          <td>采血截止:</td>
          <td>{{ hospital.deadline }}</td>
        </tr>
        <tr>
          <td>机构电话:</td>
          <td>{{ hospital.telephone }}</td>
        </tr>
        <tr>
          <td>机构地址:</td>
          <td>{{ hospital.address }}</td>
        </tr>
      </table>
      <div class="title">
        <p>套餐类型</p>
      </div>
      <table>
        <tr>
          <td>{{ setmeal.name }}</td>
        </tr>
      </table>
    </section>

    <div class="bottom-btn">
      <div class="first">
        实付款: <span>￥{{ setmeal.price }}</span>
      </div>
      <div class="last" @click="toPay">确认支付</div>
    </div>

    <div class="bottom-ban"></div>
    <Footer></Footer>
  </div>
</template>

<script>
import { reactive, toRefs } from "vue";
import axios from "../axios";
import { useRouter, useRoute } from "vue-router"; //1
import { getSessionStorage } from "@/common";
export default {
  setup() {
    const route = useRoute();
    const router = useRouter();

    const state = reactive({
      hpId: route.query.hpId,
      smId: route.query.smId,
      orderDate: route.query.selectedDay, // 接收上一个页面传过来的三个数据
      users: getSessionStorage("user"), //从session域中获取当前用户数据
      hospital: {}, //这两个数据是一会儿要渲染到页面用的
      setmeal: {},
    });

    //1.需要套餐详情数据
    function loadHospital() {
      axios
        .get("/api/getHospitalById/" + state.hpId)
        .then(function (response) {
          state.hospital = response.data.data;
        })
        .catch(function (e) {
          console.log("e:" + e);
        });
    }

    //2.需要医院详情数据
    function loadSetmeal() {
      axios
        .get("/api/getSetmealById/" + state.smId)
        .then(function (response) {
          state.setmeal = response.data.data;
        })
        .catch(function (e) {
          console.log("e:" + e);
        });
    }

    loadHospital();
    loadSetmeal(); //一定要调用

    //去支付
    function toPay() {
      axios
        .post("/api/createOrder", {
          orderDate: state.orderDate,
          userId: state.users.userId,
          hpId: state.hpId,
          smId: state.smId,
          state: 1,
        })
        .then(function (response) {
          alert(response.data.message);
          //路由跳转
          router.push("/appointmentSuccess");
        })
        .catch(function (e) {
          console.log("e:" + e);
        });
    }

    return {
      loadHospital,
      loadSetmeal,
      ...toRefs(state),
      toPay,
    };
  },
};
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

/*********************** common样式 ***********************/
.top-ban {
  width: 100%;
  height: 15.7vw;
}
.bottom-ban {
  width: 100%;
  height: 26.2vw;
}

/*********************** section ***********************/
section {
  width: 86vw;
  margin: 0 auto;
}
section .title {
  width: 100%;
  height: 12vw;
  border-bottom: solid 1px #eee;

  display: flex;
  align-items: center;
}
section .title p {
  height: 3.4vw;
  line-height: 3.4vw;
  font-size: 4.2vw;
  font-weight: 600;
  box-sizing: border-box;
  padding-left: 3vw;
  border-left: solid 2px #127a90;
}
section table {
  font-size: 3.6vw;
  color: #555;
  margin-top: 2vw;
}
section table tr {
  line-height: 8vw;
}
section table tr td:first-child {
  width: 22%;
}

/*********************** bottom-btn ***********************/
.bottom-btn {
  width: 100%;
  height: 12vw;
  background-color: #fff;

  position: fixed;
  left: 0;
  bottom: 14.2vw;

  display: flex;
}
.bottom-btn .first {
  flex: 2;
  line-height: 12vw;
  font-size: 4.6vw;
  box-sizing: border-box;
  padding-left: 6vw;
}
.bottom-btn .first span {
  color: #f77b2d;
}
.bottom-btn .last {
  flex: 1;
  background-color: #117c94;
  line-height: 12vw;
  text-align: center;
  font-size: 5vw;
  color: #fff;

  user-select: none;
  cursor: pointer;
}
</style>