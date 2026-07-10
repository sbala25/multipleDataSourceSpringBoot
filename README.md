# Multi Database Spring Boot

A Spring Boot project demonstrating how to connect and work with
**multiple databases** in a single application.

## 🚀 Features

-   MySQL integration using Spring Data JPA
-   PostgreSQL integration using Spring Data JPA
-   PostgreSQL 2 integration (Tenant) using Spring Data JPA
-   Three MongoDB Atlas connections using Spring Data MongoDB
-   Independent configuration for every datasource
-   RESTful CRUD APIs for every database
-   Clean package structure
-   Lombok support
-   Maven project

## 🛠️ Technologies

-   Java 21
-   Spring Boot
-   Spring Data JPA
-   Spring Data MongoDB
-   MySQL
-   PostgreSQL
-   MongoDB Atlas
-   Maven
-   Lombok

## 📂 Project Structure

``` text
src/main/java
│
├── config
│   ├── MysqlConfig
│   ├── PostgreSqlConfig
│   ├── PostgreSql2Config
│   ├── Mongo1Config
│   ├── Mongo2Config
│   └── Mongo3Config
│
├── mysql
├── postgres
├── postgres2
├── mongo1
├── mongo2
└── mongo3
```

## 🗄️ Databases

  Database          Technology            Resource
  ----------------- --------------------- ----------
  MySQL             Spring Data JPA       Student
  PostgreSQL        Spring Data JPA       Employee
  PostgreSQL 2      Spring Data JPA       Tenant
  MongoDB Atlas 1   Spring Data MongoDB   User
  MongoDB Atlas 2   Spring Data MongoDB   Product
  MongoDB Atlas 3   Spring Data MongoDB   Order

## ⚙️ Configuration

Configure your database credentials in `application.properties`.

``` properties
mysql.datasource.url=
mysql.datasource.username=
mysql.datasource.password=

postgres.datasource.url=
postgres.datasource.username=
postgres.datasource.password=

postgres2.datasource.url=
postgres2.datasource.username=
postgres2.datasource.password=

mongodb1.uri=
mongodb1.database=

mongodb2.uri=
mongodb2.database=

mongodb3.uri=
mongodb3.database=
```

## ▶️ Run

``` bash
mvn clean install
mvn spring-boot:run
```

Application URL:

``` text
http://localhost:8080
```

## 📡 REST APIs

### MySQL (Student)

-   GET /students
-   GET /students/{id}
-   POST /students
-   PUT /students/{id}
-   DELETE /students/{id}

### PostgreSQL (Employee)

-   GET /employees
-   GET /employees/{id}
-   POST /employees
-   PUT /employees/{id}
-   DELETE /employees/{id}

### PostgreSQL 2 (Tenant)

-   GET /tenants
-   GET /tenants/{id}
-   POST /tenants
-   PUT /tenants/{id}
-   DELETE /tenants/{id}

### MongoDB Atlas 1 (User)

-   GET /users
-   GET /users/{id}
-   POST /users
-   PUT /users/{id}
-   DELETE /users/{id}

### MongoDB Atlas 2 (Product)

-   GET /products
-   GET /products/{id}
-   POST /products
-   PUT /products/{id}
-   DELETE /products/{id}

### MongoDB Atlas 3 (Order)

-   GET /orders
-   GET /orders/{id}
-   POST /orders
-   PUT /orders/{id}
-   DELETE /orders/{id}

## 📁 Bruno API Collection

A Bruno collection is included to test all APIs.

Location:

``` text
multipleDataSource_bruno/
```

### Included Collections

-   MySQL CRUD APIs (Student)
-   PostgreSQL CRUD APIs (Employee)
-   PostgreSQL 2 CRUD APIs (Tenant)
-   MongoDB Atlas 1 CRUD APIs (User)
-   MongoDB Atlas 2 CRUD APIs (Product)
-   MongoDB Atlas 3 CRUD APIs (Order)

### Usage

1.  Install Bruno.
2.  Open Bruno.
3.  Choose **Open Collection**.
4.  Select the `multipleDataSource_bruno` folder from the project root.
5.  Run the API requests.

> Ensure the application is running and all databases are available
> before testing.

## 📌 Highlights

-   Multiple DataSources
-   Multiple EntityManagerFactory configurations
-   Multiple TransactionManager configurations
-   Multiple MongoTemplate configurations
-   Repository isolation
-   Enterprise-friendly architecture

## 🤝 Contributing

Contributions are welcome.

## 📄 License

MIT License.
