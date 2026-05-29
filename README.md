# 多滋味餐饮管理系统

一个基于 Spring Boot + Vue 3 的前后端分离餐饮管理系统，包含管理后台和用户门户两个端，支持基于用户的协同过滤推荐算法。

![系统截图1](picture/c2da4119ac8f9d9aca51bcb8b05a084a.png)

![系统截图2](picture/464e8e14982385a1281a0c8a0e9c14c4.png)

![系统截图3](picture/76a796e1c3becc342da506044fb7e8e5.png)

## 技术栈

### 后端
- Java 17
- Spring Boot 3.2.5
- Spring Security + JWT 认证
- MyBatis Plus 3.5.5
- MySQL 8.0
- Lombok

### 前端
- Vue 3 + Composition API
- Vue Router 4
- Pinia 状态管理
- Element Plus UI 组件库
- ECharts 数据可视化
- Axios HTTP 请求
- Vite 构建工具

## 项目结构

```
catering-management-system/
├── backend/                         # 后端项目
│   ├── mvnw / mvnw.cmd             # Maven Wrapper 脚本
│   ├── .mvn/                        # Maven Wrapper 配置
│   ├── src/main/java/com/catering/
│   │   ├── CateringApplication.java # 启动类
│   │   ├── config/                  # 配置类（Security、CORS、MyBatis等）
│   │   ├── controller/              # 控制器层
│   │   ├── service/                 # 业务逻辑层
│   │   │   └── impl/               # 服务实现
│   │   ├── entity/                  # 数据库实体
│   │   ├── mapper/                  # MyBatis Mapper 接口
│   │   ├── dto/                     # 数据传输对象
│   │   ├── vo/                      # 视图对象
│   │   ├── common/                  # 公共类（统一响应等）
│   │   ├── exception/               # 全局异常处理
│   │   └── util/                    # 工具类（JWT等）
│   └── src/main/resources/
│       ├── application.yml          # 应用配置
│       └── sql/init.sql             # 数据库初始化脚本
├── frontend/                        # 前端项目
│   ├── src/
│   │   ├── api/                     # API 请求封装
│   │   ├── assets/                  # 静态资源
│   │   ├── components/              # 公共组件
│   │   ├── layout/                  # 布局组件（MainLayout、UserLayout）
│   │   ├── router/                  # 路由配置
│   │   ├── store/                   # Pinia 状态管理
│   │   ├── utils/                   # 工具函数
│   │   └── views/                   # 页面组件
│   │       ├── login/               # 登录/注册页
│   │       ├── dashboard/           # 管理后台首页
│   │       ├── admin/               # 管理员管理
│   │       ├── dish/                # 菜品管理（菜品、评价、收藏、订单）
│   │       ├── supplier/            # 供应商管理
│   │       ├── announcement/        # 公告管理
│   │       ├── forum/               # 论坛管理
│   │       ├── carousel/            # 轮播图管理
│   │       ├── singlePage/          # 单页数据管理
│   │       ├── user/                # 用户管理
│   │       ├── baseData/            # 基础数据管理
│   │       ├── profile/             # 个人中心（后台）
│   │       └── portal/              # 用户门户
│   │           ├── HomePage.vue     # 门户首页
│   │           ├── DishList.vue     # 菜品列表
│   │           ├── DishDetail.vue   # 菜品详情（含推荐）
│   │           ├── ForumPage.vue    # 论坛
│   │           ├── AnnouncementPage.vue # 公告
│   │           ├── HotelIntro.vue   # 酒店介绍
│   │           ├── ContactUs.vue    # 联系我们
│   │           └── personal/        # 个人中心（门户）
│   │               ├── Profile.vue  # 个人信息
│   │               ├── Favorites.vue # 我的收藏
│   │               └── Orders.vue   # 我的订单
│   ├── package.json
│   └── vite.config.js
├── picture/                         # 项目截图/图片资源
├── .gitignore                       # Git 忽略规则
└── README.md
```

## 快速开始

### 1. 环境准备

| 环境 | 版本要求 |
|------|---------|
| JDK | 17+ |
| Maven | 3.6+（可选，项目已包含 Maven Wrapper） |
| Node.js | 18+ |
| MySQL | 8.0+ |

### 2. 初始化数据库

```bash
# 登录 MySQL（默认用户名 pan，密码 12345678）
mysql -u pan -p 12345678

# 执行初始化脚本
source E:/catering-management-system/backend/src/main/resources/sql/init.sql
```

### 3. 数据库配置

项目默认数据库配置如下（位于 `backend/src/main/resources/application.yml`）：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/catering_system?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true
    username: pan
    password: 12345678
```

如需修改，请编辑 `application.yml` 中对应的 `username` 和 `password`。

### 4. 启动后端

**方式一：IntelliJ IDEA 启动（推荐）**

1. 使用 IntelliJ IDEA 打开 `backend` 目录
2. 找到 `CateringApplication.java`（路径：`backend/src/main/java/com/catering/CateringApplication.java`）
3. 点击 `CateringApplication` 类右上角的运行按钮 ▶ 启动
4. 后端将运行在 http://localhost:8080

**方式二：VS Code 启动**

1. 用 VS Code 打开项目根目录 `catering-management-system`
2. 安装 Java 扩展包（Extension Pack for Java）
3. 在资源管理器中打开 `backend/src/main/java/com/catering/CateringApplication.java`
4. 点击 `main` 方法上方的 `Run` 按钮启动，或右键选择 `Run Java`
5. 后端将运行在 http://localhost:8080

**方式三：命令行启动**

```bash
cd E:/catering-management-system/backend
# 使用 Maven Wrapper（无需全局安装 Maven）
./mvnw spring-boot:run

# 如果已全局安装 Maven，也可以直接使用
mvn spring-boot:run
```

### 5. 启动前端

**方式一：VS Code 启动（推荐）**

1. 用 VS Code 打开项目根目录 `catering-management-system`
2. 打开终端（快捷键 `` Ctrl+` ``），执行以下命令：

```bash
cd frontend
npm install    # 首次运行需安装依赖
npm run dev
```

3. 或者直接在 `frontend/package.json` 中点击 `dev` 脚本旁的运行按钮 ▶

**方式二：任意终端启动**

```bash
cd E:/catering-management-system/frontend
npm install    # 首次运行需安装依赖
npm run dev    # 在 package.json 中定义的 dev 脚本
```

前端将运行在 http://localhost:5173

### 6. 停止前后端

**停止后端：**

- **IntelliJ IDEA**：点击底部 `Run` 面板的红色停止按钮 ■
- **VS Code**：在终端中按 `Ctrl + C`，或点击调试工具栏的停止按钮
- **命令行**：在运行后端的终端窗口按 `Ctrl + C`

**停止前端：**

- **VS Code 终端**：在运行前端的终端中按 `Ctrl + C`
- **命令行**：在运行前端的终端窗口按 `Ctrl + C`

### 7. 访问系统

打开浏览器访问 http://localhost:5173

## 预置账号

系统内置以下 5 个账号：

| 角色 | 用户名 | 密码 | 说明 |
|------|--------|------|------|
| 管理员 | admin | admin123 | 拥有全部后台管理权限 |
| 员工 | employee | emp123 | 可管理菜品、订单等业务数据 |
| 用户 | user1 | 123456 | 普通用户，可浏览门户、收藏、下单 |
| 用户 | user2 | 123456 | 普通用户 |

- 管理员/员工登录后进入 **管理后台**
- 用户登录后进入 **用户门户**
- 用户端支持在线注册新账号

## 功能模块

### 一、管理后台（管理员/员工）

#### 首页仪表盘
- 营业数据统计（销售额、订单数、用户数等）
- ECharts 可视化图表展示

#### 菜品管理
- **菜品列表**：支持按编号、名称、类型查询，管理菜品上下架状态
- **菜品评价**：查看和管理用户对菜品的评价
- **菜品收藏**：查看用户的收藏数据
- **菜品订单**：订单列表管理，支持更新订单状态（待付款 → 已付款 → 已完成/已取消）

#### 管理员管理
- 管理员账号的增删改查
- 角色权限控制（仅管理员可操作）

#### 用户管理
- 用户账号的增删改查
- 用户状态启用/禁用

#### 供应商管理
- 供应商信息的增删改查

#### 公告信息管理
- 系统公告的发布、编辑、删除

#### 论坛管理
- 论坛帖子的审核与管理

#### 轮播图管理
- 门户首页轮播图的配置

#### 单页数据管理
- 酒店介绍、联系我们等静态页面内容管理

#### 基础数据管理
- 系统基础字典数据维护

#### 个人中心
- 查看/修改个人信息
- 修改登录密码

### 二、用户门户（普通用户）

#### 首页
- 轮播图展示
- 热门菜品推荐
- 最新公告浏览

#### 菜品浏览
- **菜品列表**：按类型筛选、搜索菜品
- **菜品详情**：查看菜品图片、价格、描述、库存等信息
- **智能推荐**：基于用户的协同过滤算法，根据当前菜品推荐相似口味的菜品

#### 协同过滤推荐算法

系统采用 **基于用户的协同过滤（User-Based Collaborative Filtering）** 算法为用户推荐菜品：

**算法流程：**
1. 获取收藏了当前菜品的所有用户集合 S
2. 查询集合 S 中每个用户的其他收藏菜品
3. 统计每个候选菜品被集合 S 中用户收藏的次数（共现次数）
4. 排除当前菜品和当前用户已收藏的菜品
5. 按收藏次数降序排列，返回 Top N 推荐结果

**回退策略：** 当协同过滤数据不足时，自动降级为按点击量排序的热门菜品推荐。

#### 论坛
- 浏览论坛帖子

#### 公告
- 查看系统公告

#### 酒店介绍
- 了解餐厅信息

#### 联系我们
- 查看联系方式

#### 个人中心
- **个人信息**：查看和修改个人资料
- **我的收藏**：管理收藏的菜品
- **我的订单**：查看订单记录和状态

## 系统角色

| 角色 | 角色值 | 访问端 | 权限说明 |
|------|--------|--------|---------|
| 管理员 | 1 | 管理后台 | 全部权限，可管理管理员和用户 |
| 员工 | 2 | 管理后台 | 业务管理权限，不可管理管理员和用户 |
| 用户 | 3 | 用户门户 | 浏览、收藏、下单、发帖等 |

## API 接口

### 认证接口
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/register` - 用户注册
- `GET /api/auth/info` - 获取当前用户信息

### 用户管理
- `GET /api/users` - 查询用户列表
- `POST /api/users` - 新增用户
- `PUT /api/users/{id}` - 修改用户
- `DELETE /api/users/{id}` - 删除用户
- `PUT /api/users/password` - 修改密码

### 菜品管理
- `GET /api/dishes` - 查询菜品列表
- `GET /api/dishes/{id}` - 获取菜品详情
- `POST /api/dishes` - 新增菜品
- `PUT /api/dishes/{id}` - 修改菜品
- `DELETE /api/dishes/{id}` - 删除菜品
- `PUT /api/dishes/{id}/status` - 上下架
- `GET /api/dishes/{id}/recommend` - 获取协同过滤推荐

### 菜品类型
- `GET /api/dish-types` - 查询类型列表

### 菜品评价
- `GET /api/dish-comments` - 查询评价列表
- `POST /api/dish-comments` - 发表评价
- `DELETE /api/dish-comments/{id}` - 删除评价

### 菜品收藏
- `GET /api/dish-favorites` - 查询收藏列表
- `POST /api/dish-favorites` - 收藏菜品
- `DELETE /api/dish-favorites/{id}` - 取消收藏

### 菜品订单
- `GET /api/dish-orders` - 查询订单列表
- `POST /api/dish-orders` - 创建订单
- `PUT /api/dish-orders/{id}/status` - 更新订单状态

### 供应商管理
- `GET /api/suppliers` - 查询供应商列表
- `POST /api/suppliers` - 新增供应商
- `PUT /api/suppliers/{id}` - 修改供应商
- `DELETE /api/suppliers/{id}` - 删除供应商

### 公告管理
- `GET /api/announcements` - 查询公告列表
- `POST /api/announcements` - 新增公告
- `PUT /api/announcements/{id}` - 修改公告
- `DELETE /api/announcements/{id}` - 删除公告

### 论坛管理
- `GET /api/forum-posts` - 查询帖子列表
- `POST /api/forum-posts` - 新增帖子
- `PUT /api/forum-posts/{id}` - 修改帖子
- `DELETE /api/forum-posts/{id}` - 删除帖子

### 轮播图管理
- `GET /api/carousels` - 查询轮播图列表
- `POST /api/carousels` - 新增轮播图
- `PUT /api/carousels/{id}` - 修改轮播图
- `DELETE /api/carousels/{id}` - 删除轮播图

### 文件上传
- `POST /api/upload` - 上传图片文件

### 单页数据
- `GET /api/single-pages` - 查询单页列表
- `GET /api/single-pages/key/{pageKey}` - 按标识查询
- `POST /api/single-pages` - 新增单页
- `PUT /api/single-pages/{id}` - 修改单页
- `DELETE /api/single-pages/{id}` - 删除单页

### 基础数据
- `GET /api/base-data` - 查询数据列表
- `GET /api/base-data/type/{dataType}` - 按类型查询
- `POST /api/base-data` - 新增数据
- `PUT /api/base-data/{id}` - 修改数据
- `DELETE /api/base-data/{id}` - 删除数据

## 注意事项

1. 首次运行前请确保 MySQL 数据库已创建并执行 `init.sql` 初始化脚本
2. 默认数据库密码为 `12345678`，生产环境部署时务必修改
3. 前端开发服务器已配置代理，会将 `/api` 请求自动转发到后端 http://localhost:8080
4. JWT 密钥配置在 `application.yml` 中，生产环境请更换
5. 系统采用逻辑删除，删除数据不会物理删除数据库记录
6. 后端已包含 Maven Wrapper（`mvnw`），无需全局安装 Maven 即可构建项目
