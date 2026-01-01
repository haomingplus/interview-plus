# Interview Plus - 技术面试题网站

## 项目简介
Interview Plus 是一个技术面试题分享与学习平台，用户可以发布、编辑、搜索技术文章，进行点赞、评论、收藏等互动操作。

## 技术栈

### 前端
- Vue 3 + Vite + TypeScript
- Element Plus（UI组件库）
- Pinia（状态管理）
- Vue Router 4
- Axios（HTTP客户端）
- md-editor-v3（Markdown编辑器）

### 后端
- JDK 17
- Spring Boot 3.5.9
- MyBatis-Plus 3.5.12
- MySQL 8.0
- Redis 7.x（Spring Data Redis + Lettuce）
- Spring Security 6.x + JWT (jjwt 0.12.x)
- 阿里云 OSS SDK
- 阿里云短信 SDK
- Knife4j 4.x（OpenAPI 3）
- Lombok
- MapStruct
- Hutool

## 项目结构

```
interview-plus/
├── interview-plus-backend/          # 后端项目
│   ├── src/main/java/com/interviewplus/
│   │   ├── InterviewPlusApplication.java
│   │   ├── config/                  # 配置类
│   │   ├── common/                  # 通用模块
│   │   │   ├── result/             # 统一响应
│   │   │   ├── exception/          # 异常处理
│   │   │   └── utils/              # 工具类
│   │   ├── security/               # 安全认证
│   │   └── module/                 # 业务模块
│   │       ├── user/               # 用户模块
│   │       ├── article/            # 文章模块
│   │       ├── category/           # 分类模块
│   │       ├── tag/                # 标签模块
│   │       ├── comment/            # 评论模块
│   │       └── interaction/        # 互动模块
│   └── src/main/resources/
│       ├── application.yml
│       ├── application-dev.yml
│       └── mapper/                 # MyBatis XML
│
└── interview-plus-frontend/         # 前端项目
    ├── src/
    │   ├── api/                    # API接口
    │   ├── assets/                 # 静态资源
    │   ├── components/             # 公共组件
    │   ├── views/                  # 页面视图
    │   ├── router/                 # 路由配置
    │   ├── stores/                 # Pinia状态
    │   ├── styles/                 # 全局样式
    │   ├── types/                  # TypeScript类型
    │   └── utils/                  # 工具函数
    └── index.html
```

## 数据库设计

详见 `docs/database-design.md`

## 快速开始

### 后端启动
```bash
cd interview-plus-backend
mvn spring-boot:run
```

### 前端启动
```bash
cd interview-plus-frontend
npm install
npm run dev
```

## 功能特性
- ✅ 用户登录注册（手机号/邮箱）
- ✅ 文章发布与编辑（Markdown支持）
- ✅ 文章搜索与列表
- ✅ 点赞、评论、收藏、分享
- ✅ 个人主页
- ✅ 系统设置
- ✅ 深色/浅色主题切换
