# QuickBite Microservices

Hệ thống backend microservices cho QuickBite sử dụng **Java 17**, **Spring Boot**, **Gradle** và **PostgreSQL**, được đóng gói bằng **Docker**.

## Danh sách Services

| Service | Port mặc định | Database PostgreSQL | Docker Image |
| :--- | :--- | :--- | :--- |
| `user-service` | `8081` | `quickbite_users` | `quickbite-user-service:latest` |
| `restaurant-service` | `8082` | `quickbite_restaurants` | `quickbite-restaurant-service:latest` |
| `order-service` | `8083` | `quickbite_orders` | `quickbite-order-service:latest` |
| `notification-service` | `8084` | `quickbite_notifications` | `quickbite-notification-service:latest` |

## Cấu trúc mỗi Service

```text
<service-name>/
├── Dockerfile
├── .dockerignore
├── build.gradle
├── settings.gradle
├── gradlew / gradlew.bat
├── gradle/wrapper/
└── src/
    ├── main/
    │   ├── java/com/quickbite/<module>/
    │   │   ├── config/
    │   │   ├── controller/
    │   │   ├── dto/
    │   │   ├── entity/
    │   │   ├── repository/
    │   │   ├── service/
    │   │   └── *ServiceApplication.java
    │   └── resources/application.yml
    └── test/
```

## Build & Đóng gói Docker Image

Thực hiện lần lượt trong từng thư mục service (ví dụ với `user-service`):

```bash
cd user-service
./gradlew bootJar
docker build -t quickbite-user-service:latest .
```

Trên Windows PowerShell:

```powershell
cd user-service
.\gradlew.bat bootJar
docker build -t quickbite-user-service:latest .
```

Kiểm tra danh sách images đã build:

```bash
docker images | grep quickbite
```
