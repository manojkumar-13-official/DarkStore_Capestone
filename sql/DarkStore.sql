create database capestone_darkstore;
use capestone_darkstore;
drop database capestone_darkstore;

-- ------ CD Darkstore ----- 
create table darkstore (
    id int auto_increment primary key,
    name varchar(100) not null,
    address varchar(255) not null,
    pincode varchar(10) not null,
    phone varchar(15) not null,
    status varchar(20) not null default 'open'
);

insert into darkstore (name, address, pincode, phone, status) values
('siruseri hub', 'siruseri, chennai', '603103', '9840100101', 'open'),
('anna nagar hub', 'anna nagar, chennai', '600102', '9840100102', 'open'),
('velachery hub', 'velachery, chennai', '600042', '9840100103', 'open'),
('adyar hub', 'adyar, chennai', '600020', '9840100104', 'open'),
('tambaram hub', 'tambaram, chennai', '600045', '9840100105', 'closed');

select * from darkstore;

-- ------ CD Customer ----- 
create table customer (
    id int auto_increment primary key,
    firstname varchar(50) not null,
    lastname varchar(50) not null,
    phone varchar(15) not null unique,
    address varchar(255) not null,
    pincode varchar(10) not null
);

insert into customer (firstname, lastname, phone, address, pincode) values
('arun', 'kumar', '9841200001', 'siruseri, chennai', '603103'),
('priya', 'sharma', '9841200002', 'anna nagar, chennai', '600102'),
('karthik', 'raja', '9841200003', 'velachery, chennai', '600042'),
('divya', 'nair', '9841200004', 'adyar, chennai', '600020'),
('vijay', 'anand', '9841200005', 'padur, chennai', '603103');

select * from customer;

-- -------- CD Product ---------
create table product (
    id int auto_increment primary key,
    name varchar(100) not null,
    price double not null,
    category varchar(50) not null,
    unit varchar(30) not null
);

insert into product (name, price, category, unit) values
('aavin full cream milk', 32.0, 'dairy', '500 ml'),
('brown sandwich bread', 45.0, 'bakery', '400 g'),
('farm fresh eggs', 84.0, 'dairy', '12 pcs'),
('ponni boiled rice', 320.0, 'grains', '5 kg'),
('sunflower cooking oil', 145.0, 'essentials', '1 l');

select * from product;

-- --------- CD Rider -------
create table rider (
    id int auto_increment primary key,
    darkstoreid int not null,
    firstname varchar(50) not null,
    lastname varchar(50) not null,
    phone varchar(15) not null unique,
    status varchar(20) not null default 'available',
    vehicletype varchar(30) not null,
    constraint fk_rider_dark_store foreign key (darkstoreid) references darkstore(id)
);

insert into rider (darkstoreid, firstname, lastname, phone, status, vehicletype) values
(1, 'suresh', 'babu', '9842300001', 'available', 'electric scooter'),
(1, 'ramesh', 'kannan', '9842300002', 'busy', 'bike'),
(2, 'deepak', 'raj', '9842300003', 'available', 'electric scooter'),
(3, 'vignesh', 'waran', '9842300004', 'available', 'bike'),
(4, 'mohan', 'das', '9842300005', 'available', 'cycle');

select * from rider;

-- -------- CD Coupon -----
create table coupon (
    id int auto_increment primary key,
    code varchar(30) not null unique,
    validity date not null,
    discount double not null,
    discounttype varchar(20) not null default 'flat',
    minamount double not null default 0.0
);

insert into coupon (code, validity, discount, discounttype, minamount) values
('save30', '2026-12-31', 30.0, 'flat', 150.0),
('welcome10', '2026-12-31', 10.0, 'percent', 200.0),
('mega100', '2026-12-31', 100.0, 'flat', 500.0),
('festive15', '2026-12-25', 15.0, 'percent', 300.0),
('old50', '2026-11-30', 50.0, 'flat', 250.0);

select * from coupon;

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

insert into orders (customerid, darkstoreid, riderid, couponid, deliveryaddress, subtotal, discountamount, totalamount, status, ordered_at, delivered_at) values
(1, 1, 1, 1, 'flat 4b, greenwood apts, siruseri', 154.0, 30.0, 124.0, 'delivered', '2026-12-16 09:15:00', '2026-12-16 09:32:00'),
(2, 2, 3, 2, 'no 12, 5th main road, anna nagar', 252.0, 25.2, 226.8, 'out_for_delivery', '2026-12-16 10:05:00', null),
(3, 3, null, 3, 'door 8, vgp selva nagar, velachery', 640.0, 100.0, 540.0, 'packed', '2026-12-16 10:30:00', null),
(4, 4, null, null, 'no 21, kasturba nagar, adyar', 145.0, 0.0, 145.0, 'placed', '2026-12-16 11:00:00', null),
(5, 1, null, null, 'plot 9, padur main road, siruseri', 90.0, 0.0, 90.0, 'cancelled', '2026-12-16 11:20:00', null);

select * from orders;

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

insert into orderitem (orderid, productid, stockbatchid, quantity, unitprice, subtotal) values
(1, 1, 1, 2, 32.0, 64.0),
(1, 2, 2, 2, 45.0, 90.0),
(2, 3, 3, 3, 84.0, 252.0),
(3, 4, 4, 2, 320.0, 640.0),
(4, 5, 5, 1, 145.0, 145.0);

select * from orderitem;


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

insert into stockbatch (productid, darkstoreid, batchnumber, quantityavailable, expirydate) values
(1, 1, 'bch-milk-01', 40, '2026-12-20'),
(2, 1, 'bch-brd-01', 25, '2026-12-22'),
(3, 2, 'bch-egg-01', 30, '2026-12-28'),
(4, 3, 'bch-rice-01', 8, '2027-06-30'),
(5, 4, 'bch-oil-01', 5, '2027-04-15');

select * from stockbatch;

