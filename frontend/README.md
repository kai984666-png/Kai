# 票务购票平台 - 前端

基于 Vue 3 + Vite 的前端项目

## 技术栈

- Vue 3 (Composition API)
- Vite
- Vue Router 4
- Pinia (状态管理)
- Axios (HTTP请求)

## 项目结构

```
frontend/
├── src/
│   ├── api/              # API接口封装
│   ├── components/       # 公共组件
│   ├── router/          # 路由配置
│   ├── stores/          # Pinia状态管理
│   ├── utils/           # 工具函数
│   ├── views/           # 页面组件
│   ├── App.vue          # 根组件
│   ├── main.js          # 入口文件
│   └── style.css        # 全局样式
├── index.html
├── package.json
└── vite.config.js
```

## 安装依赖

```bash
npm install
```

## 开发

```bash
npm run dev
```

访问 http://localhost:3000

## 构建

```bash
npm run build
```

## 预览

```bash
npm run preview
```

## 页面路由

- `/` - 首页（票务列表）
- `/login` - 登录
- `/register` - 注册
- `/wishlist` - 想看列表
- `/orders` - 我的票夹（订单）
- `/profile` - 个人中心



