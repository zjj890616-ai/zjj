# Spring Boot + MyBatis-Plus 多数据源示例

## 说明
- 使用 Spring Boot 3 + MyBatis-Plus。
- 配置两个数据源：`primary` 与 `secondary`。
- `MapperScan` 分别绑定到各自的 `SqlSessionTemplate`。

## 运行
```bash
./mvnw spring-boot:run
```

## 示例接口
- `GET /users/primary`
- `GET /users/secondary`

> 注意：当前使用 H2 内存数据库作为示例，启动后可自行创建表与数据。
