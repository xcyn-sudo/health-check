<template>
  <!-- 总容器 -->
  <div class="wrapper">
    <header>
      <i class="fa fa-angle-left" onclick="history.go(-1)"></i>
      <p>选择体检日期</p>
      <div></div>
    </header>
    <div class="top-ban"></div>

    <section>
      <div class="date-box">
        <i class="fa fa-caret-left" @click="substracMonth"></i>
        <p>{{ year }}年{{ month }}月</p>
        <i class="fa fa-caret-right" @click="addmonth"></i>
      </div>
      <table>
        <tr>
          <th>日</th>
          <th>一</th>
          <th>二</th>
          <th>三</th>
          <th>四</th>
          <th>五</th>
          <th>六</th>
        </tr>
      </table>
      <ul>
        <li v-for="(calendar, index) in calendarArr" :key="calendar.ymd">
          <p
            :class="{
              fontcolor: calendar.remainder != null && calendar.remainder > 0,
              pselect: calendar.check,
            }"
            @click="check(index)"
          >
            {{ calendar.day }}
          </p>
          <p>
            {{
              calendar.remainder != null && calendar.remainder > 0
                ? calendar.remainder
                : ""
            }}
          </p>
        </li>

        <!-- <li>
          <p>8</p>
          <p></p>
        </li>
       
        <li>
          <p class="fontcolor pselect">18</p>
          <p>余56</p>
        </li>
       
        <li>
          <p class="fontcolor">31</p>
          <p>余200</p>
        </li>-->
      </ul>
    </section>

    <div class="bottom-btn">
      <div></div>
      <div @click="next">下一步</div>
    </div>

    <div class="bottom-ban"></div>
    <Footer></Footer>
  </div>
</template>

<script>
import Footer from "@/components/Footer.vue";
import { reactive, toRefs } from "vue";
import axios from "../axios";
import { useRouter, useRoute } from "vue-router"; //1
import { getSessionStorage } from "@/common";
export default {
  setup() {
    const route = useRoute();
    const router = useRouter();

    const currDate = new Date(); //js内置对象：date

    const state = reactive({
      users:getSessionStorage('user'),
      hpId: route.query.hpId,
      smId: route.query.smId,
      year: currDate.getFullYear(),
      month: currDate.getMonth() + 1, //月份从0开始
      calendarArr: [], //日历数组
      selectedDay: "", //存放我们选中的日期
    });

    //写调用后端日历接口的脚本
    function loadCalendarData() {
      console.log("month:" + state.month);
      console.log(state.hpId + "," + state.year + "," + state.month);

      axios
        .post("/api/getCalendar", {
          //注意如果有requestBody  那么必须是post请求
          hpId: state.hpId,
          year: state.year,
          month: state.month,
        })
        .then(function (response) {
          state.calendarArr = response.data.data;

          for (let i = 0; i < state.calendarArr.length; i++) {
            //给每个日历加过一个属性，用来控制是否选中的样式
            state.calendarArr[i].check = false;

            if (
              state.calendarArr[i].ymd != null &&
              state.calendarArr[i].ymd != ""
            ) {
              state.calendarArr[i].day = parseInt(
                state.calendarArr[i].ymd.substring(8)
              );
            }
          }
        })
        .catch(function (e) {
          console.log(e);
        });
    }

    loadCalendarData();

    //加月份减月份操作
    function substracMonth() {
      if (state.month > 1) {
        state.month--;
      } else {
        state.year--;
        state.month = 12;
      }
      loadCalendarData();
    }

    function addmonth() {
      if (state.month < 12) {
        state.month++;
      } else {
        state.year++;
        state.month = 1;
      }
      loadCalendarData();
    }

    //选中日期的函数
    function check(index) {

      axios
        .post("/api/validateOrderDate", { userId: state.users.userId, orderDate: state.calendarArr[index].ymd })
        .then(function (response) {
          //alert(response.data.message);

          if (response.data.code == 200) {
            //把以往的选中样式清空
            for (let i = 0; i < state.calendarArr.length; i++) {
              state.calendarArr[i].check = false;
            }

            //2.改变日期的样式
            if (
              state.calendarArr[index].remainder != null &&
              state.calendarArr[index].remainder > 0
            ) {
              state.calendarArr[index].check = true;
              //1.把日期存起来
              state.selectedDay = state.calendarArr[index].ymd;
            }
            return;
          } else {
            alert("您当天已经有预约");
            return;
          }
        })
        .catch(function (e) {
          console.log("e:" + e);
        });
    }

    //下一步
    function next() {
      if (state.selectedDay != null && state.selectedDay != "") {
        //路由跳转
        router.push({
          path: "/confirmOrder",
          query: {
            hpId: state.hpId,
            smId: state.smId,
            selectedDay: state.selectedDay,
          },
        });
      } else {
        alert("请先选中体检日期");
      }
    }

    return {
      ...toRefs(state),
      loadCalendarData,
      substracMonth,
      addmonth,
      check,
      next,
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

/*********************** section ***********************/
section {
  width: 82vw;
  margin: 0 auto;
  margin-top: 12vw;
}
section .date-box {
  width: 100%;
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 4.5vw;
  font-weight: 600;
}
section .date-box p {
  color: #000;
}
section .date-box i {
  color: #999;
  user-select: none;
  cursor: pointer;
}
section table {
  width: 100%;
  font-size: 3.8vw;
}
section table tr th {
  text-align: center;
  font-weight: 600;
  line-height: 12vw;
}

section ul {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
}
section ul li {
  width: 14.28%;
  height: 12vw;
  font-weight: 600;
  color: #999;
}
section ul li p:first-child {
  width: 6vw;
  height: 6vw;
  margin: 0 auto;
  border-radius: 3vw;

  display: flex;
  justify-content: center;
  align-items: center;

  font-size: 4.2vw;

  user-select: none;
  cursor: pointer;
}
section ul li p:last-child {
  font-size: 3vw;
  font-weight: 300;
  text-align: center;
  user-select: none;
}

.fontcolor {
  color: #333;
}

.pselect {
  background-color: #fb902b;
  color: #fff;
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
.bottom-btn div:first-child {
  flex: 2;
}
.bottom-btn div:last-child {
  flex: 1;
  background-color: #117c94;
  text-align: center;
  line-height: 12vw;
  font-size: 5vw;
  color: #fff;

  user-select: none;
  cursor: pointer;
}
</style>