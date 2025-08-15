<template>
  <div class="bg">
    <div style="width: 350px; background-color: #fff; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1); padding: 40px 20px">
      <el-form ref="formRef" :model="data.form" :rules="data.rules">
        <div style="margin-bottom: 40px; text-align: center; font-weight: bold; font-size: 24px">用户注册</div>
        <el-form-item prop="username">
          <el-input size="large" v-model="data.form.username" autocomplete="off" prefix-icon="User" placeholder="请输入账号" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input size="large" show-password v-model="data.form.password" autocomplete="off" prefix-icon="Lock" placeholder="请输入密码" />
        </el-form-item>
        <el-form-item prop="role">
          <el-select size="large" style="width: 100%" v-model="data.form.role">
            <el-option label="管理员" value="admin"></el-option>
            <el-option label="个人用户" value="personal"></el-option>
            <el-option label="企业用户" value="enterprise"></el-option>
            <el-option label="航司用户" value="airline"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="nickName">
          <el-input size="large" v-model="data.form.nickName" autocomplete="off" placeholder="请输入昵称（可选）" />
        </el-form-item>
        <el-form-item prop="mobile">
          <el-input size="large" v-model="data.form.mobile" autocomplete="off" placeholder="请输入手机号（可选）" />
        </el-form-item>
        <el-form-item prop="email">
          <el-input size="large" v-model="data.form.email" autocomplete="off" placeholder="请输入邮箱（可选）" />
        </el-form-item>
        <el-form-item prop="gender">
          <el-select size="large" style="width: 100%" v-model="data.form.gender" placeholder="请选择性别（可选）">
            <el-option label="男" value="male"></el-option>
            <el-option label="女" value="female"></el-option>
            <el-option label="保密" value="secret"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="avatarUrl">
          <el-input size="large" v-model="data.form.avatarUrl" autocomplete="off" placeholder="头像URL（可选）" />
        </el-form-item>
        <el-form-item prop="province">
          <el-input size="large" v-model="data.form.province" autocomplete="off" placeholder="省份（可选）" />
        </el-form-item>
        <el-form-item prop="city">
          <el-input size="large" v-model="data.form.city" autocomplete="off" placeholder="城市（可选）" />
        </el-form-item>
        <el-form-item prop="address">
          <el-input size="large" v-model="data.form.address" autocomplete="off" placeholder="地址（可选）" />
        </el-form-item>
        <el-form-item prop="birthday">
          <el-date-picker v-model="data.form.birthday" type="date" placeholder="请选择生日（可选）" style="width: 100%" />
        </el-form-item>
        <div style="margin-bottom: 20px">
          <el-button style="width: 100%" size="large" type="primary" @click="register">注册</el-button>
        </div>
        <div style="text-align: right">
          已有账号？请 <a style="color: #274afa" href="/login">登录</a>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import router from "@/router/index.js";

const formRef = ref()
const data = reactive({
  dialogVisible: true,
  form: {
    role: 'personal',
    username: '',
    password: '',
    nickName: '',
    mobile: '',
    email: '',
    gender: '',
    avatarUrl: '',
    province: '',
    city: '',
    address: '',
    birthday: ''
  },
  rules: {
    username: [
      { required: true, message: '请输入账号', trigger: 'blur' },
      { min: 3, message: '账号最少3位', trigger: 'blur' },
    ],
    password: [
      { required: true, message: '请输入密码', trigger: 'blur' }
    ],
    role: [
      { required: true, message: '请选择角色', trigger: 'change' }
    ]
  }
})

const register = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      request.post('/user/register', {
        username: data.form.username,
        password: data.form.password,
        registerSource: data.form.role,
        nickName: data.form.nickName,
        mobile: data.form.mobile,
        email: data.form.email,
        gender: data.form.gender,
        avatarUrl: data.form.avatarUrl,
        province: data.form.province,
        city: data.form.city,
        address: data.form.address,
        birthday: data.form.birthday,
        status: 1,
        recordStatus: 1,
        version: 1,
        sortPriority: 0,
        remarks: ''
      }).then(res => {
        if (res.code === '200') {
          ElMessage.success('注册成功')
          router.push('/login')
        } else {
          ElMessage.error(res.msg)
        }
      })
    }
  })
}
</script>

<style scoped>
.bg {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  overflow: hidden;
  background-image: url("@/assets/imgs/bg.jpg");
  background-size: cover;
}
</style>