# Kira - Beauty Products Website

A modern e-commerce platform for beauty and cosmetic products built with microservices architecture.

## Overview

Kira is a beauty products e-commerce website designed to provide users with an elegant shopping experience for cosmetics, skincare, and beauty accessories. The platform is built using a microservices architecture for scalability and maintainability.

## Design

The UI/UX design is available on Figma:
[View Design](https://www.figma.com/design/jgTnXi7YutURlGcc8ttBsD/beauty-products-website?node-id=46-3423&p=f&t=EkpxBsTWpIwebUfQ-0)

## Features

- Multi-vendor marketplace platform
- Vendor registration and management
- Product catalog browsing with categories
- Advanced search and filtering
- Shopping cart and checkout
- User authentication and authorization (JWT)
- Order management and tracking
- Payment processing with commission handling
- Product reviews and ratings
- Vendor dashboard and analytics
- Admin dashboard
- Email and SMS notifications
- Responsive design for mobile and desktop

## Tech Stack

- **Backend**: Java 17, Spring Boot 3.x
- **Architecture**: Microservices
- **Database**: PostgreSQL
- **API Gateway**: Spring Cloud Gateway
- **Service Discovery**: Eureka Server
- **Authentication**: JWT (JSON Web Tokens)
- **Message Queue**: RabbitMQ / Kafka (optional)
- **Caching**: Redis (optional)
- **Frontend**: React / Angular / Vue.js (to be determined)

## Microservices Architecture

1. **API Gateway**: Entry point for all client requests, routing, and load balancing
2. **Discovery Service (Eureka)**: Service registry and discovery
3. **Auth Service**: Authentication, authorization, and JWT token management
4. **User Service**: User profile management and user data
5. **Vendor Service**: Vendor registration, profile management, and vendor dashboard
6. **Product Service**: Product catalog, inventory, categories, and brands
7. **Order Service**: Shopping cart, order processing, and order management
8. **Payment Service**: Payment processing and vendor payouts
9. **Review Service**: Product reviews, ratings, and feedback
10. **Notification Service**: Email and SMS notifications

## Prerequisites

- Java 17 or higher
- Maven 3.8+
- PostgreSQL 14+
- Docker & Docker Compose (optional)
- Node.js 18+ (for frontend)

## Project Structure

```
kira_application/
├── api-gateway/
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
├── discovery-service/
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
├── auth-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/kira/auth/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── dto/
│   │   │   │   ├── security/
│   │   │   │   └── AuthServiceApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
├── user-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/kira/user/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── dto/
│   │   │   │   └── UserServiceApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
├── vendor-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/kira/vendor/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── dto/
│   │   │   │   └── VendorServiceApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
├── product-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/kira/product/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── dto/
│   │   │   │   └── ProductServiceApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
├── order-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/kira/order/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── dto/
│   │   │   │   └── OrderServiceApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
├── payment-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/kira/payment/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── dto/
│   │   │   │   └── PaymentServiceApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
├── review-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/kira/review/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── dto/
│   │   │   │   └── ReviewServiceApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
├── notification-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/kira/notification/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── dto/
│   │   │   │   └── NotificationServiceApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
├── frontend/
│   ├── src/
│   ├── public/
│   └── package.json
├── docker-compose.yml
├── pom.xml (parent)
└── README.md
```

## Database Schema

Each microservice has its own PostgreSQL database:

- **auth_db**: Authentication tokens, refresh tokens, sessions
- **user_db**: User accounts, profiles, addresses
- **vendor_db**: Vendor profiles, business details, commission rates, vendor status
- **product_db**: Products, inventory, categories, brands, product details
- **order_db**: Shopping carts, cart items, orders, order items, shipping
- **payment_db**: Payment transactions, payment methods, vendor payouts
- **review_db**: Product reviews, ratings, review responses

## Getting Started

### Installation

```bash
# Clone the repository
git clone https://github.com/yourusername/kira_application.git

# Navigate to project directory
cd kira_application
```

### Running with Docker Compose

```bash
# Start all services
docker-compose up -d

# Stop all services
docker-compose down
```

### Running Manually

#### 1. Start PostgreSQL

```bash
# Using Docker
docker run --name kira-postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres:14
```

#### 2. Start Discovery Service

```bash
cd discovery-service
mvn spring-boot:run
```

#### 3. Start Auth Service

```bash
cd auth-service
mvn spring-boot:run
```

#### 4. Start API Gateway

```bash
cd api-gateway
mvn spring-boot:run
```

#### 5. Start Microservices

```bash
# User Service
cd user-service
mvn spring-boot:run

# Vendor Service
cd vendor-service
mvn spring-boot:run

# Product Service
cd product-service
mvn spring-boot:run

# Order Service
cd order-service
mvn spring-boot:run

# Payment Service
cd payment-service
mvn spring-boot:run

# Review Service
cd review-service
mvn spring-boot:run

# Notification Service
cd notification-service
mvn spring-boot:run
```

#### 6. Start Frontend

```bash
cd frontend
npm install
npm start
```

## API Endpoints

### API Gateway
- Base URL: `http://localhost:8080`

### Auth Service
- `POST /api/auth/register` - Register new user/vendor
- `POST /api/auth/login` - User login
- `POST /api/auth/refresh` - Refresh JWT token
- `POST /api/auth/logout` - User logout
- `POST /api/auth/forgot-password` - Request password reset
- `POST /api/auth/reset-password` - Reset password

### User Service
- `GET /api/users/profile` - Get user profile
- `PUT /api/users/profile` - Update user profile
- `GET /api/users/{id}` - Get user by ID (Admin)
- `GET /api/users` - Get all users (Admin)
- `DELETE /api/users/{id}` - Delete user (Admin)

### Vendor Service
- `POST /api/vendors/register` - Register as vendor
- `GET /api/vendors/profile` - Get vendor profile
- `PUT /api/vendors/profile` - Update vendor profile
- `GET /api/vendors/{id}` - Get vendor details
- `GET /api/vendors` - Get all vendors (Admin)
- `PUT /api/vendors/{id}/status` - Approve/suspend vendor (Admin)
- `GET /api/vendors/dashboard` - Get vendor dashboard stats
- `GET /api/vendors/orders` - Get vendor orders
- `GET /api/vendors/payouts` - Get vendor payout history

### Product Service
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/vendor/{vendorId}` - Get products by vendor
- `GET /api/products/category/{category}` - Get products by category
- `GET /api/products/search` - Search products
- `POST /api/products` - Create product (Vendor)
- `PUT /api/products/{id}` - Update product (Vendor/Admin)
- `DELETE /api/products/{id}` - Delete product (Vendor/Admin)
- `PUT /api/products/{id}/approve` - Approve product (Admin)
- `GET /api/categories` - Get all categories
- `POST /api/categories` - Create category (Admin)
- `GET /api/brands` - Get all brands
- `POST /api/brands` - Create brand (Admin)

### Order Service
- `GET /api/cart` - Get user cart
- `POST /api/cart/items` - Add item to cart
- `PUT /api/cart/items/{id}` - Update cart item quantity
- `DELETE /api/cart/items/{id}` - Remove item from cart
- `DELETE /api/cart` - Clear cart
- `POST /api/orders` - Create order from cart
- `GET /api/orders` - Get user orders
- `GET /api/orders/{id}` - Get order by ID
- `PUT /api/orders/{id}/status` - Update order status (Admin)
- `PUT /api/orders/{id}/cancel` - Cancel order

### Payment Service
- `POST /api/payments` - Process payment
- `GET /api/payments/{id}` - Get payment details
- `POST /api/payments/payouts` - Process vendor payouts (Admin)
- `GET /api/payments/vendor/{vendorId}` - Get vendor payment history

### Review Service
- `GET /api/reviews/product/{productId}` - Get product reviews
- `POST /api/reviews` - Create review
- `PUT /api/reviews/{id}` - Update review
- `DELETE /api/reviews/{id}` - Delete review
- `POST /api/reviews/{id}/helpful` - Mark review as helpful
- `POST /api/reviews/{id}/report` - Report review
- `GET /api/reviews/user/{userId}` - Get user reviews
- `POST /api/reviews/{id}/response` - Vendor response to review (Vendor)

### Notification Service
- `POST /api/notifications/email` - Send email notification
- `POST /api/notifications/sms` - Send SMS notification
- `GET /api/notifications/user/{userId}` - Get user notifications

## Configuration

Each service has its own `application.yml` configuration file:

```yaml
server:
  port: 8081

spring:
  application:
    name: user-service
  datasource:
    url: jdbc:postgresql://localhost:5432/user_db
    username: postgres
    password: postgres
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
```

## Environment Variables

Create a `.env` file in the root directory:

```env
POSTGRES_USER=postgres
POSTGRES_PASSWORD=postgres
POSTGRES_HOST=localhost
POSTGRES_PORT=5432

JWT_SECRET=your-secret-key
JWT_EXPIRATION=86400000

STRIPE_API_KEY=your-stripe-key
SMTP_HOST=smtp.gmail.com
SMTP_PORT=587
SMTP_USERNAME=your-email
SMTP_PASSWORD=your-password
```

## Testing

```bash
# Run tests for all services
mvn test

# Run tests for specific service
cd user-service
mvn test
```

## Deployment

### Docker Build

```bash
# Build all services
docker-compose build

# Build specific service
docker build -t kira/user-service ./user-service
```

### AWS Deployment (Optional)

- Deploy microservices on AWS ECS/EKS
- Use AWS RDS for PostgreSQL
- Use AWS S3 for static assets
- Use AWS CloudFront for CDN

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Contact

Project Link: [https://github.com/yourusername/kira_application](https://github.com/yourusername/kira_application)
