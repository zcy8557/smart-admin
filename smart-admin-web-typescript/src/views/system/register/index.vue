<!--
  * 用户注册
  *
  * @Author:    1024创新实验室-主任：卓大
  * @Date:      2025-01-01 21:55:25
  * @Wechat:    zhuda1024
  * @Email:     lab1024@163.com
  * @Copyright  1024创新实验室 （ https://1024lab.net ），Since 2012
  *
-->
<template>
  <div class="register-container">
    <div class="register-box">
      <div class="register-title">用户注册</div>
      <a-form ref="formRef" class="register-form" :model="registerForm" :rules="rules">
        <a-form-item name="loginName" label="用户名">
          <a-input v-model:value.trim="registerForm.loginName" placeholder="请输入用户名" />
        </a-form-item>
        <a-form-item name="password" label="密码">
          <a-input-password
            v-model:value="registerForm.password"
            placeholder="请输入密码"
          />
        </a-form-item>
        <a-form-item name="confirmPassword" label="确认密码">
          <a-input-password
            v-model:value="registerForm.confirmPassword"
            placeholder="请再次输入密码"
          />
        </a-form-item>
        <a-form-item name="realName" label="姓名">
          <a-input v-model:value.trim="registerForm.realName" placeholder="请输入真实姓名" />
        </a-form-item>
        <a-form-item name="education" label="学历">
          <a-select
            v-model:value="registerForm.education"
            placeholder="请选择学历"
            :options="educationOptions"
          />
        </a-form-item>
        <a-form-item name="position" label="职称">
          <a-select
            v-model:value="registerForm.position"
            placeholder="请选择职称"
            :options="positionOptions"
          />
        </a-form-item>
        <a-form-item>
          <a-button type="primary" class="register-btn" @click="onRegister">注册</a-button>
          <router-link to="/login" class="login-link">返回登录</router-link>
        </a-form-item>
      </a-form>
    </div>
  </div>
</template>

<script setup lang="ts">
import { message } from 'ant-design-vue';
import { onMounted, reactive, ref, computed } from 'vue';
import { useRouter } from 'vue-router';
import { useDictStore } from '/@/store/modules/system/dict.js';
import { smartSentry } from '/@/lib/smart-sentry.js';

const router = useRouter();
const formRef = ref();
const dictStore = useDictStore();

const registerForm = reactive({
  loginName: '',
  password: '',
  confirmPassword: '',
  realName: '',
  education: undefined,
  position: undefined,
});

const rules = {
  loginName: [{ required: true, message: '用户名不能为空' }],
  password: [{ required: true, message: '密码不能为空' }],
  confirmPassword: [{ required: true, message: '确认密码不能为空' }],
  realName: [{ required: true, message: '姓名不能为空' }],
};

const educationOptions = computed(() => {
  return dictStore.getDictData('education').map(item => ({
    label: item.dataLabel,
    value: item.dataValue,
  }));
});

const positionOptions = computed(() => {
  return dictStore.getDictData('position').map(item => ({
    label: item.dataLabel,
    value: item.dataValue,
  }));
});

onMounted(async () => {
  if (dictStore.dictMap.size === 0) {
    await dictStore.loadDictData();
  }
});

async function onRegister() {
  try {
    await formRef.value.validate();
    if (registerForm.password !== registerForm.confirmPassword) {
      message.error('两次输入的密码不一致');
      return;
    }
    message.success('注册成功，请登录');
    router.push('/login');
  } catch (error) {
    smartSentry.captureError(error);
  }
}
</script>

<style lang="less" scoped>
.register-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);

  .register-box {
    width: 400px;
    padding: 40px;
    background: white;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);

    .register-title {
      text-align: center;
      font-size: 24px;
      font-weight: bold;
      margin-bottom: 30px;
      color: #333;
    }

    .register-form {
      :deep(.ant-form-item) {
        margin-bottom: 20px;
      }

      :deep(.ant-form-item-label) {
        label {
          color: #333;
          font-weight: 500;
        }
      }
    }

    .register-btn {
      width: 100%;
      height: 36px;
      font-size: 16px;
      margin-bottom: 15px;
    }

    .login-link {
      float: right;
      color: #667eea;
      text-decoration: none;

      &:hover {
        text-decoration: underline;
      }
    }
  }
}
</style>
