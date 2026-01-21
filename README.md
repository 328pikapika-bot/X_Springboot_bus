# X-SpringBoot

<p align="center">
  <img src="https://img.shields.io/badge/Spring%20Boot-2.7.14-brightgreen" alt="Spring Boot">
  <img src="https://img.shields.io/badge/Vue-2.6.14-blue" alt="Vue">
  <img src="https://img.shields.io/badge/MyBatis%20Plus-3.5.3-orange" alt="MyBatis Plus">
  <img src="https://img.shields.io/badge/License-MIT-yellow" alt="License">
</p>

> 一个基于 Spring Boot 2.7 + Vue 2.6 的前后端分离企业级管理系统脚手架

> 🔗 **原框架地址**：[https://github.com/yzcheng90/X-SpringBoot](https://github.com/yzcheng90/X-SpringBoot) | 作者：[yzcheng90](https://github.com/yzcheng90)

## 📖 项目介绍

X-SpringBoot 是一个轻量级的企业管理系统脚手架，采用前后端分离架构，提供完整的权限管理、代码生成、日志记录等基础功能，开箱即用，快速开发。本项目基于 [yzcheng90](https://github.com/yzcheng90) 的 [X-SpringBoot](https://github.com/yzcheng90/X-SpringBoot) 二次开发。

### ✨ 特性

- 🔐 **权限管理**：基于 RBAC 的用户、角色、菜单权限管理
- 🔑 **安全认证**：Spring Security + Token 认证机制
- 📝 **日志记录**：操作日志、登录日志自动记录
- 🛠️ **代码生成**：一键生成前后端 CRUD 代码
- 📱 **二维码生成**：支持生成带图标的二维码
- 📄 **PDF 导出**：支持页面导出为 PDF
- 🌐 **国际化**：支持中英文切换
- 🎨 **主题切换**：支持多种主题风格

## 🏗️ 技术架构

### 后端技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 2.7.14 | 核心框架 |
| Spring Security | 2.7.14 | 安全认证 |
| MyBatis Plus | 3.5.3 | ORM 框架 |
| MySQL | 8.0 | 数据库 |
| Redis | 5.0+ | 缓存/Token存储 |
| Hutool | 5.8.21 | 工具库 |
| Swagger | 3.0.0 | API 文档 |
| Velocity | 1.7 | 模板引擎 |

### 前端技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Vue | 2.6.14 | 核心框架 |
| Vue Router | 3.5.3 | 路由管理 |
| Vuex | 3.6.2 | 状态管理 |
| Element UI | 2.15.6 | UI 组件库 |
| Axios | 0.24.0 | HTTP 客户端 |
| ECharts | 5.2.2 | 数据可视化 |

## 📁 项目结构

```
x-springboot/
├── src/main/java/com/suke/czx/
│   ├── authentication/     # 安全认证模块
│   ├── common/             # 公共模块（工具类、异常、注解等）
│   ├── config/             # 配置类
│   ├── interceptor/        # 拦截器
│   └── modules/            # 业务模块
│       ├── sys/            # 系统管理（用户、角色、菜单、日志）
│       ├── gen/            # 代码生成器
│       ├── oss/            # 文件上传
│       ├── apk/            # APK管理
│       └── bus/            # 业务模块
├── src/main/resources/
│   ├── application.yml     # 主配置文件
│   ├── application-dev.yml # 开发环境配置
│   ├── application-pro.yml # 生产环境配置
│   └── mapper/             # MyBatis XML
├── x-springboot-ui/        # 前端项目
│   ├── src/
│   │   ├── api/            # API 接口
│   │   ├── views/          # 页面视图
│   │   ├── router/         # 路由配置
│   │   ├── store/          # 状态管理
│   │   └── utils/          # 工具函数
│   └── dist/               # 打包输出
└── doc/                    # 文档
    ├── x_springboot.sql    # 数据库脚本
    ├── 优化文档.md          # 优化记录
    └── 部署配置说明.md      # 部署说明
```

## 🚀 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+
- Redis 5.0+
- Node.js 12+

### 1. 克隆项目

```bash
git clone https://github.com/yzcheng90/X-SpringBoot.git
cd X-SpringBoot
```

### 2. 初始化数据库

```bash
# 创建数据库并导入数据
mysql -u root -p
CREATE DATABASE x_springboot DEFAULT CHARACTER SET utf8mb4;
USE x_springboot;
SOURCE doc/x_springboot.sql;
```

### 3. 修改配置

编辑 `src/main/resources/application-dev.yml`，配置数据库和 Redis 连接信息。

### 4. 启动后端

```bash
# 方式一：IDE 运行
# 运行 Application.java 主类

# 方式二：Maven 命令
mvn spring-boot:run
```

### 5. 启动前端

```bash
cd x-springboot-ui
npm install
npm run dev
```

### 6. 访问系统

- 前端地址：http://localhost:9999
- 后端接口：http://localhost:8081
- Swagger 文档：http://localhost:8081/swagger-ui/

**默认账号**：admin / 123456

## 🐳 Docker 部署

### 1. 创建环境变量文件

在服务器上创建 `.env` 文件：

```bash
# 数据库配置
DB_PASSWORD=your_password

# Redis配置
REDIS_PASSWORD=your_password
```

### 2. 启动服务

```bash
docker-compose up -d
```

详细部署说明请参考 [部署配置说明](doc/部署配置说明.md)

## 📸 系统截图

<details>
<summary>点击展开截图</summary>

### 登录页面
![登录页面](pic/20230122174113.png)

### 首页
![首页](pic/20230122174148.png)

### 用户管理
![用户管理](pic/20230122174204.png)

</details>

## 📋 功能模块

### 系统管理
- [x] 用户管理 - 用户增删改查、密码重置
- [x] 角色管理 - 角色权限分配
- [x] 菜单管理 - 动态菜单配置
- [x] 操作日志 - 系统操作记录
- [x] 登录日志 - 用户登录记录

### 开发工具
- [x] 代码生成 - 一键生成 CRUD 代码
- [x] 接口文档 - Swagger API 文档

### 业务功能
- [x] 二维码生成 - 生成带图标二维码
- [x] PDF 导出 - 页面导出 PDF
- [x] 文件上传 - 七牛云 OSS 集成

## 🔧 配置说明

### 环境变量

| 变量名 | 说明 | 默认值 |
|--------|------|--------|
| `DB_HOST` | 数据库主机 | localhost |
| `DB_PORT` | 数据库端口 | 3306 |
| `DB_NAME` | 数据库名称 | x_springboot |
| `DB_USERNAME` | 数据库用户名 | root |
| `DB_PASSWORD` | 数据库密码 | - |
| `REDIS_HOST` | Redis 主机 | localhost |
| `REDIS_PORT` | Redis 端口 | 6379 |
| `REDIS_PASSWORD` | Redis 密码 | - |

## 📝 更新日志

### v5.2 (2026-01)
- 修复密码验证逻辑错误
- 优化 CORS 跨域配置
- 敏感信息外部化配置
- 清理调试日志
- 完善项目文档

### v5.1
- Spring Boot 升级到 2.7.14
- MyBatis Plus 升级到 3.5.3

### v5.0
- Spring Boot 升级到 2.7.7
- 项目重构，精简代码
- 前端 UI 换成 Vue CLI

[查看完整更新日志](doc/updateLog.md)

## 🤝 参与贡献

1. Fork 本仓库
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 提交 Pull Request

## 📄 开源协议

本项目基于 [MIT](LICENSE) 协议开源。

## 🙏 致谢

- [X-SpringBoot 原框架](https://github.com/yzcheng90/X-SpringBoot) - 感谢 [yzcheng90](https://github.com/yzcheng90) 提供的优秀开源项目
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Vue.js](https://vuejs.org/)
- [Element UI](https://element.eleme.io/)
- [MyBatis Plus](https://baomidou.com/)

## 📧 联系方式

- 作者：cs
- 邮箱：1299492720@qq.com
- GitHub：[chenshuang](https://github.com/328pikapika-bot)

---

⭐ 如果这个项目对你有帮助，请给一个 Star 支持一下！
