<template>
  <!-- 总容器 -->
  <div class="wrapper">
    <h1>体检预约-登录</h1>
    <section class="glass-card">
      <div class="input-box">
        <i class="fa fa-user-o"></i>
        <input type="text" placeholder="输入手机号" v-model="user.userId" />
      </div>
      <div class="input-box">
        <i class="fa fa-lock"></i>
        <input type="password" placeholder="输入登录密码" v-model="user.password" />
      </div>
      <div class="reg-box">
        <p @click="toRegister">注册</p>
        <p @click="toForget">忘记密码？</p>
      </div>
      <div class="button-box" @click="login">登录</div>
    </section>

    <footer>
      <div>
        <div class="line"></div>
        <p>有疑问请联系客服</p>
        <div class="line"></div>
      </div>
      <p>4008-XXX-XXX</p>
    </footer>
  </div>
</template>

<!-- ✅ 语法糖：直接写 script setup -->
<script setup>
import { reactive } from 'vue'
import axios from "../axios";
import { useRouter } from 'vue-router'
import { setSessionStorage } from '@/common'

// 路由
const router = useRouter()

// 响应式数据
const user = reactive({
  userId: '12345671111',
  password: 'Ac_12399'
})

// 点击提示音
const playClickSound = () => {
  const audio = new Audio('https://lf6-cdn-tos.bytecdntp.com/cdn/obj/open-platform-audio/tap.mp3')
  audio.volume = 0.3
  audio.play().catch(() => {})
}

// 登录方法
const login = () => {
  playClickSound()

  if (!user.userId) {
    alert('手机号不能为空')
    return
  }

  axios
    .post('/api/login', user)
    .then(response => {
      if (response.data.code === 200) {
        setSessionStorage('user', response.data.data)
        router.push('/index')
      } else {
        alert(response.data.message)
      }
    })
    .catch(error => {
      console.log('error:' + error)
    })
}

// 跳转注册
const toRegister = () => {
  playClickSound()
  window.location.href = 'register.html'
}

// 忘记密码
const toForget = () => {
  playClickSound()
  alert('请联系客服找回密码')
}
</script>

<style scoped>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
html,
body {
  height: 100%;
}

/* 背景渐变 + 磨砂玻璃底纹 */
.wrapper {
  width: 100%;
  min-height: 100vh;
  background: linear-gradient(135deg, #266c9f 0%, #277da1 50%, #7eb059 100%);
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 0 5vw;
  position: relative;
}

/* 装饰虚化光斑 */
.wrapper::before {
  content: '';
  position: absolute;
  width: 200px;
  height: 200px;
  background: rgba(255, 255, 255, 0.1);
  border-radius: 50%;
  top: 10%;
  left: 10%;
  filter: blur(40px);
}
.wrapper::after {
  content: '';
  position: absolute;
  width: 240px;
  height: 240px;
  background: rgba(126, 176, 89, 0.15);
  border-radius: 50%;
  bottom: 15%;
  right: 10%;
  filter: blur(50px);
}

h1 {
  text-align: center;
  color: #fff;
  font-size: 9.5vw;
  font-weight: 600;
  margin-top: 15vh;
  margin-bottom: 6vh;
  text-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  z-index: 2;
}

/* ✅ 磨砂玻璃卡片 */
.glass-card {
  width: 100%;
  max-width: 400px;
  background: rgba(255, 255, 255, 0.15);
  backdrop-filter: blur(12px);
  -webkit-backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.2);
  border-radius: 20px;
  padding: 8vw 6vw;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
  z-index: 2;
}

.input-box {
  width: 100%;
  height: 13vw;
  max-height: 50px;
  background: rgba(255, 255, 255, 0.2);
  border: 1px solid rgba(255, 255, 255, 0.3);
  border-radius: 12px;
  margin-top: 4vw;
  display: flex;
  align-items: center;
  padding: 0 3.5vw;
  transition: all 0.3s ease;
}
.input-box:focus-within {
  background: rgba(255, 255, 255, 0.32);
  border-color: rgba(255, 255, 255, 0.55);
}
.input-box i {
  margin-right: 10px;
  font-size: 5vw;
  color: rgba(255, 255, 255, 0.85);
}
.input-box input {
  flex: 1;
  background: transparent;
  border: none;
  outline: none;
  font-size: 4vw;
  color: #fff;
}
.input-box input::placeholder {
  color: rgba(255, 255, 255, 0.6);
}

.reg-box {
  width: 100%;
  display: flex;
  justify-content: space-between;
  margin-top: 5vw;
  margin-bottom: 4vw;
}
.reg-box p {
  font-size: 3.4vw;
  color: rgba(255, 255, 255, 0.9);
  cursor: pointer;
  transition: color 0.2s;
}
.reg-box p:hover {
  color: #fff;
  text-decoration: underline;
}

.button-box {
  width: 100%;
  height: 14vw;
  max-height: 55px;
  border-radius: 12px;
  background: rgba(255, 255, 255, 0.25);
  border: 1px solid rgba(255, 255, 255, 0.35);
  text-align: center;
  line-height: 14vw;
  font-size: 4.5vw;
  color: #fff;
  letter-spacing: 1vw;
  cursor: pointer;
  transition: all 0.25s ease;
}
.button-box:hover {
  background: rgba(255, 255, 255, 0.35);
}
.button-box:active {
  transform: scale(0.97);
}

footer {
  width: 100%;
  max-width: 400px;
  margin-top: auto;
  padding: 8vh 0 4vh;
  font-size: 3.6vw;
  color: rgba(255, 255, 255, 0.8);
  text-align: center;
  z-index: 2;
}
footer div {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  margin-bottom: 10px;
}
footer .line {
  width: 20vw;
  height: 1px;
  background: rgba(255, 255, 255, 0.3);
}
</style>