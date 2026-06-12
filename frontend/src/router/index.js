import { createRouter, createWebHistory } from 'vue-router'
import Login from '@/views/Login.vue'
import Index from '@/views/Index.vue'
import Appointment from '@/views/Appointment.vue'
import Hospital from '@/views/Hospital.vue'
import Setmeal from '@/views/Setmeal.vue'
import SelectDate from '@/views/SelectDate.vue'
import SelectDate2 from '@/views/SelectDate2.vue'
import ConfirmOrder from '@/views/ConfirmOrder.vue'
import AppointmentSuccess from '@/views/AppointmentSuccess.vue'
import AppointmentList from '@/views/AppointmentList.vue'
import AppointmentCancel from '@/views/AppointmentCancel.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [

    {
      path: '/',
      name: 'home',
      component: Login
    },
    {
      path: '/login',
      name: 'login',
      component: Login
    },
    {
      path: '/index',
      name: 'index',
      component: Index
    }, {
      path: '/appointment',
      name: 'appointment',
      component: Appointment
    },
    {
      path:'/hospital',
      name:'hospital',
      component:Hospital
    },
    {
      path:'/setmeal',
      name:'setmeal',
      component:Setmeal
    },
    {
      path:'/selectDate',
      name:'selectDate',
      component:SelectDate
    },
    {
      path:'/selectDate2',
      name:'selectDate2',
      component:SelectDate2
    },
    {
      path:'/confirmOrder',
      name:'confirmOrder',
      component:ConfirmOrder
    },{
      path:'/appointmentSuccess',
      name:'appointmentSuccess',
      component:AppointmentSuccess
    },{
      path:'/appointmentList',
      name:'appointmentList',
      component:AppointmentList
    },{
      path:'/appointmentCancel',
      name:'appointmentCancel',
      component:AppointmentCancel
    }
  ],
})

export default router
