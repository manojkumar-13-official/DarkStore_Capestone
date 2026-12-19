# DarkStore Management System

A Maven-based Java console application backed by MySQL (JDBC) for managing quick-commerce dark stores, inventory stock batches, customers, riders, products, coupons, orders, and order items.

## Tech Stack

* **Language:** Java
* **Build Tool:** Apache Maven
* **Database:** MySQL (via JDBC / `mysql-connector-j`)
* **Configuration:** Classpath-based `db.properties` loaded using `java.util.Properties`

## Project Folder Structure

```text
Implementation/
└── darkstore/
    ├── pom.xml
    └── src/
        └── main/
            ├── java/
            │   └── org/example/
            │       ├── dao/
            │       │   ├── classes/
            │       │   │   ├── CouponDaoImpl.java
            │       │   │   ├── CustomerDaoImpl.java
            │       │   │   ├── DarkStoreDaoImpl.java
            │       │   │   ├── OrderItemServiceImpl.java
            │       │   │   ├── OrdersDaoImpl.java
            │       │   │   ├── ProductDaoImpl.java
            │       │   │   ├── RiderDaoImpl.java
            │       │   │   └── StockBatchDaoImpl.java
            │       │   └── interfaces/
            │       │       ├── CouponDao.java
            │       │       ├── CustomerDao.java
            │       │       ├── DarkStoreDao.java
            │       │       ├── OrderItemService.java
            │       │       ├── OrdersDao.java
            │       │       ├── ProductDao.java
            │       │       ├── RiderDao.java
            │       │       └── StockBatchDao.java
            │       ├── entity/
            │       │   ├── Coupon.java
            │       │   ├── Customer.java
            │       │   ├── DarkStore.java
            │       │   ├── OrderItem.java
            │       │   ├── Orders.java
            │       │   ├── Person.java
            │       │   ├── Product.java
            │       │   ├── Rider.java
            │       │   └── StockBatch.java
            │       ├── exception/
            │       ├── main/
            │       │   └── Main.java
            │       ├── operations/
            │       │   ├── CouponOperation.java
            │       │   ├── CustomerOperation.java
            │       │   ├── DarkStoreOperation.java
            │       │   ├── OrderItemOperation.java
            │       │   ├── OrderOperation.java
            │       │   ├── ProductOperation.java
            │       │   ├── RiderOperation.java
            │       │   └── StockBatchOperation.java
            │       ├── service/
            │       └── util/
            │           ├── DBConnUtil.java
            │           └── DBPropertyUtil.java
            └── resources/
                └── db.properties
```

## Database Schema (MySQL)

The database consists of 8 relational tables with `AUTO_INCREMENT` primary keys and foreign key constraints:

| Table | Description | Key Columns |
| :--- | :--- | :--- |
| `darkstore` | Dark store hubs | `id`, `name`, `address`, `pincode`, `phone`, `status` |
| `customer` | Registered customers | `id`, `firstname`, `lastname`, `phone`, `address`, `pincode` |
| `product` | Product catalog | `id`, `name`, `price`, `category`, `unit` |
| `rider` | Delivery riders per hub | `id`, `darkstoreid`, `firstname`, `lastname`, `phone`, `status`, `vehicletype` |
| `coupon` | Promo codes (`flat` / `percent`) | `id`, `code`, `validity`, `discount`, `discounttype`, `minamount` |
| `stockbatch` | Inventory batches with expiry | `id`, `productid`, `darkstoreid`, `batchnumber`, `quantityavailable`, `expirydate` |
| `orders` | Customer orders | `id`, `customerid`, `darkstoreid`, `riderid` (nullable), `couponid` (nullable), `deliveryaddress`, `subtotal`, `discountamount`, `totalamount`, `status`, `ordered_at`, `delivered_at` (nullable) |
| `orderitem` | Line items per order | `id`, `orderid`, `productid`, `stockbatchid`, `quantity`, `unitprice`, `subtotal` |

## Entity Architecture & Design

* **`Person` (Abstract Base Class):** Shared attributes (`id`, `firstName`, `lastName`, `phone`) inherited by `Customer` and `Rider`.
* **Validated Setters / Constructors:** All entities support default, no-ID (for `INSERT`), and full-ID (for `SELECT`/`UPDATE`) constructors.
* **Null Handling:** `Orders` uses wrapper types (`Integer riderId`, `Integer couponId`) and nullable `LocalDateTime deliveredAt`, mapped cleanly with `ps.setNull(...)` and `rs.wasNull()` in JDBC.

## Operations Implemented

All 8 entity modules support full console-driven **CRUD** operations with **dynamic partial updates** (press **Enter** on any prompt during an update to keep the existing value):

1. **Dark Store Operation (`DarkStoreOperation`)**
   * Display Dark Store by ID / Display all Dark Stores
   * Add new Dark Store (defaults `status` to `open` if left blank)
   * Dynamic update & Delete by ID

2. **Customer Operation (`CustomerOperation`)**
   * Display Customer by ID / Display all Customers
   * Add new Customer (`firstname`, `lastname`, `phone`, `address`, `pincode`)
   * Dynamic update & Delete by ID

3. **Product Operation (`ProductOperation`)**
   * Display Product by ID / Display all Products
   * Add new Product (`name`, `price`, `category`, `unit`)
   * Dynamic update & Delete by ID

4. **Rider Operation (`RiderOperation`)**
   * Display Rider by ID / Display all Riders
   * Add new Rider (defaults `status` to `available` if left blank)
   * Dynamic update & Delete by ID

5. **Coupon Operation (`CouponOperation`)**
   * Display Coupon by ID / Display Coupon by Code / Display all Coupons
   * Add new Coupon (defaults `discounttype` to `flat` and `minamount` to `0.0`)
   * Dynamic update & Delete by ID

6. **Stock Batch Operation (`StockBatchOperation`)**
   * Display Stock Batch by ID / Display all Stock Batches
   * Add new Stock Batch with `LocalDate` expiry handling (`yyyy-MM-dd`)
   * Dynamic update & Delete by ID

7. **Order Operation (`OrderOperation`)**
   * Display Order by ID / Display all Orders
   * Add new Order with nullable `riderid`, `couponid`, and `delivered_at` support
   * Auto-calculates `totalamount = subtotal - discountamount`
   * Dynamic update & Delete by ID

8. **Order Item Operation (`OrderItemOperation`)**
   * Display Order Item by ID / Display all Order Items
   * Add new Order Item with automatic `subtotal = quantity * unitprice` calculation
   * Dynamic update & Delete by ID

## Setup & Configuration

1. **Database Setup**
   * Create the MySQL database (`darkstore_db`) and set up the 8 relational tables listed above (ensure `stockbatch` is created before `orderitem`).

2. **Configure `src/main/resources/db.properties`**
   ```properties
   hostname=localhost
   port=3306
   dbname=darkstore_db
   username=root
   password=your_mysql_password
   ```

3. **Database Connectivity (`util` layer)**
   * `DBPropertyUtil.getConnectionString("db.properties")` loads settings from the Maven classpath via `getResourceAsStream`.
   * `DBConnUtil.getConnection()` manages the static MySQL JDBC `Connection`.

4. **Run the Application**
   * Run `org.example.main.Main` directly from IntelliJ IDEA, or via Maven:
     ```bash
     mvn compile exec:java -Dexec.mainClass="org.example.main.Main"
     ```