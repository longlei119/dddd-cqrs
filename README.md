# E-commerce DDD Clean Architecture

严格按照DDD分层架构设计的电商平台，通过Maven模块实现完全的依赖隔离。

## 架构设计

### 模块结构

```
ecommerce-ddd-clean/
├── domain/          # 领域层 - 纯领域模型，无外部依赖
├── application/     # 应用层 - 用例编排，依赖domain
├── infrastructure/  # 基础设施层 - 技术实现，依赖domain+application  
├── interfaces/      # 接口层 - 外部接口，依赖application
└── bootstrap/       # 启动模块 - 组装依赖，依赖所有模块
```

### 依赖关系

```
bootstrap → interfaces → application → domain
         ↘ infrastructure ↗
```

## 核心特性

### 1. 严格的依赖隔离
- **Domain层**：零外部依赖，纯Java代码
- **Application层**：只依赖Domain层
- **Infrastructure层**：实现技术细节，不被其他层依赖
- **Interfaces层**：处理外部请求，只依赖Application层

### 2. 纯净的领域模型
- 聚合根：`Order`
- 值对象：`OrderId`, `Money`, `ShippingAddress`等
- 领域事件：`OrderCreated`, `OrderPaid`等
- 仓储接口：纯领域概念，不依赖技术框架

### 3. 清晰的职责分离
- **Command**：处理写操作
- **Query**：处理读操作和复杂查询
- **Event**：处理领域事件

## 快速开始

### 1. 构建项目
```bash
mvn clean compile
```

### 2. 运行应用
```bash
cd bootstrap
mvn spring-boot:run
```

### 3. 访问接口
- API文档：http://localhost:8080/swagger-ui.html
- H2控制台：http://localhost:8080/h2-console

## API示例

### 创建订单
```bash
POST /api/orders
{
  "userId": "user123",
  "items": [
    {
      "productId": "prod001",
      "productName": "商品1",
      "quantity": 2,
      "unitPrice": 99.99
    }
  ],
  "shippingAddress": {
    "receiverName": "张三",
    "receiverPhone": "13800138000",
    "province": "北京市",
    "city": "北京市",
    "district": "朝阳区",
    "detailAddress": "某某街道123号"
  }
}
```

### 支付订单
```bash
POST /api/orders/{orderId}/pay?userId=user123
```

### 查询用户订单
```bash
GET /api/orders/user/{userId}?page=0&size=20
```

## 设计原则

### 1. 依赖倒置
- 高层模块不依赖低层模块
- 抽象不依赖具体实现
- Repository接口定义在Domain层

### 2. 单一职责
- 每个模块职责明确
- 命令查询分离(CQRS)
- 领域事件解耦

### 3. 开闭原则
- 通过接口扩展功能
- 基础设施层可替换
- 支持多种实现方式

## 技术栈

- **Java 17**
- **Spring Boot 3.2**
- **Spring Data JPA**
- **H2 Database** (开发环境)
- **Maven** (构建工具)
- **OpenAPI 3** (API文档)

## 测试

```bash
# 运行所有测试
mvn test

# 运行特定模块测试
mvn test -pl domain
mvn test -pl application
```

## 扩展指南

### 添加新聚合
1. 在Domain层创建聚合根和相关对象
2. 在Application层添加应用服务
3. 在Infrastructure层实现仓储
4. 在Interfaces层添加REST接口

### 集成外部系统
1. 在Domain层定义接口
2. 在Infrastructure层实现适配器
3. 通过依赖注入使用

这个架构确保了各层之间的完全隔离，符合DDD的核心原则。