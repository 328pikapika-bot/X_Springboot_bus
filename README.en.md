# X-SpringBoot

<p align="center">
  <img src="https://img.shields.io/badge/Spring%20Boot-2.7.14-brightgreen" alt="Spring Boot">
  <img src="https://img.shields.io/badge/Vue-2.6.14-blue" alt="Vue">
  <img src="https://img.shields.io/badge/MyBatis%20Plus-3.5.3-orange" alt="MyBatis Plus">
  <img src="https://img.shields.io/badge/License-MIT-yellow" alt="License">
</p>

[中文文档](README.md)

> A lightweight enterprise management system scaffold based on Spring Boot 2.7 + Vue 2.6

## 📖 Introduction

X-SpringBoot is a lightweight enterprise management system scaffold with separated frontend and backend architecture. It provides complete permission management, code generation, logging and other basic functions, ready to use out of the box.

### ✨ Features

- 🔐 **Permission Management**: RBAC-based user, role, menu permission management
- 🔑 **Security Authentication**: Spring Security + Token authentication
- 📝 **Logging**: Automatic operation and login log recording
- 🛠️ **Code Generation**: One-click generation of CRUD code
- 📱 **QR Code Generation**: Support generating QR codes with icons
- 📄 **PDF Export**: Support exporting pages to PDF
- 🌐 **Internationalization**: Support Chinese and English switching
- 🎨 **Theme Switching**: Support multiple theme styles

## 🏗️ Technology Stack

### Backend

| Technology | Version | Description |
|------------|---------|-------------|
| Spring Boot | 2.7.14 | Core Framework |
| Spring Security | 2.7.14 | Security |
| MyBatis Plus | 3.5.3 | ORM Framework |
| MySQL | 8.0 | Database |
| Redis | 5.0+ | Cache/Token Storage |
| Hutool | 5.8.21 | Utility Library |
| Swagger | 3.0.0 | API Documentation |

### Frontend

| Technology | Version | Description |
|------------|---------|-------------|
| Vue | 2.6.14 | Core Framework |
| Vue Router | 3.5.3 | Routing |
| Vuex | 3.6.2 | State Management |
| Element UI | 2.15.6 | UI Components |
| Axios | 0.24.0 | HTTP Client |
| ECharts | 5.2.2 | Data Visualization |

## 🚀 Quick Start

### Requirements

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+
- Redis 5.0+
- Node.js 12+

### 1. Clone Repository

```bash
git clone https://github.com/yzcheng90/X-SpringBoot.git
cd X-SpringBoot
```

### 2. Initialize Database

```bash
mysql -u root -p
CREATE DATABASE x_springboot DEFAULT CHARACTER SET utf8mb4;
USE x_springboot;
SOURCE doc/x_springboot.sql;
```

### 3. Configure Application

Edit `src/main/resources/application-dev.yml` to configure database and Redis connection.

### 4. Start Backend

```bash
mvn spring-boot:run
```

### 5. Start Frontend

```bash
cd x-springboot-ui
npm install
npm run dev
```

### 6. Access System

- Frontend: http://localhost:9999
- Backend API: http://localhost:8081
- Swagger: http://localhost:8081/swagger-ui/

**Default Account**: admin / 123456

## 🐳 Docker Deployment

### 1. Create Environment File

Create `.env` file on server:

```bash
DB_PASSWORD=your_password
REDIS_PASSWORD=your_password
```

### 2. Start Services

```bash
docker-compose up -d
```

## 📋 Modules

### System Management
- [x] User Management
- [x] Role Management
- [x] Menu Management
- [x] Operation Logs
- [x] Login Logs

### Development Tools
- [x] Code Generator
- [x] API Documentation

### Business Functions
- [x] QR Code Generation
- [x] PDF Export
- [x] File Upload (Qiniu Cloud)

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the [MIT](LICENSE) License.

## 📧 Contact

- Author: czx
- Email: object_czx@163.com
- GitHub: [yzcheng90](https://github.com/yzcheng90)

---

⭐ If this project helps you, please give it a Star!
