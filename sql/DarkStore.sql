create database capestone_darkstore;
use capestone_darkstore;

-- ------ CD Darkstore ----- 
create table darkstore (
    id int auto_increment primary key,
    name varchar(100) not null,
    address varchar(255) not null,
    pincode varchar(10) not null,
    phone varchar(15) not null,
    status varchar(20) not null default 'open'
);

-- ------ CD Customer ----- 
create table customer (
    id int auto_increment primary key,
    fname varchar(50) not null,
    lname varchar(50) not null,
    phone varchar(15) not null unique,
    address varchar(255) not null,
    pincode varchar(10) not null
);

-- -------- CD Product ---------
create table product (
    id int auto_increment primary key,
    name varchar(100) not null,
    price double not null,
    category varchar(50) not null,
    unit varchar(30) not null
);

-- --------- CD Rider -------
create table rider (
    id int auto_increment primary key,
    darkstoreid int not null,
    fname varchar(50) not null,
    lname varchar(50) not null,
    phone varchar(15) not null unique,
    status varchar(20) not null default 'available',
    vehicletype varchar(30) not null,
    constraint fk_rider_dark_store foreign key (darkstoreid) references darkstore(id)
);

-- -------- CD Coupon -----
create table coupon (
    id int auto_increment primary key,
    code varchar(30) not null unique,
    validity date not null,
    discount double not null,
    discounttype varchar(20) not null default 'flat',
    minamount double not null default 0.0
);

-- ------- CD Order ------------
create table orders(
    id int auto_increment primary key,
    customerid int not null,
    darkstoreid int not null,
    riderid int null,
    couponid int null,
    deliveryaddress varchar(255) not null,
    subtotal double not null,
    discountamount double not null default 0.0,
    totalamount double not null,
    status varchar(30) not null default 'placed',
    ordered_at datetime not null default current_timestamp,
    delivered_at datetime null,
    constraint fk_orders_customer foreign key (customerid) references customer(id),
    constraint fk_orders_dark_store foreign key (darkstoreid) references darkstore(id),
    constraint fk_orders_rider foreign key (riderid) references rider(id),
    constraint fk_orders_coupon foreign key (couponid) references coupon(id)
);

-- ---------- CD OrderItem --------------
create table orderitem (
    id int auto_increment primary key,
    orderid int not null,
    productid int not null,
    stockbatchid int not null,
    quantity int not null,
    unitprice double not null,
    subtotal double not null,
    constraint fk_order_item_orders foreign key (orderid) references orders(id) on delete cascade,
    constraint fk_order_item_product foreign key (productid) references product(id),
    constraint fk_order_item_stock_batch foreign key (stockbatchid) references stockbatch(id)
);


-- --------- CD StockBatch ------------
create table stockbatch (
    id int auto_increment primary key,
    productid int not null,
    darkstoreid int not null,
    batchnumber varchar(50) not null,
    quantityavailable int not null,
    expirydate date not null,
    constraint fk_stock_batch_product foreign key (productid) references product(id),
    constraint fk_stock_batch_dark_store foreign key (darkstoreid) references darkstore(id)
);