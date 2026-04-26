# Hotel Management System

A desktop-based **Hotel Management System** built using **Java Swing, JDBC, and MySQL** for managing room bookings, guest records, check-outs, room availability, and revenue analytics.

## Features

- Guest Check-In (Automatic room allocation)
- Guest Ledger (View all active bookings)
- Check-Out Management
- Room Status Tracking
- Revenue Analytics
- Swing GUI Interface
- MySQL Database Integration using JDBC

---

## Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- Eclipse IDE

---

## Project Structure

Single-file Swing project with modular JFrame-based components:

- `DBConnection` — Database connectivity
- `HotelManagementSystem_Project` — Main dashboard
- `CheckInGuest` — Room booking module
- `ViewGuests` — Reservation ledger
- `CheckOutGuest` — Guest checkout module
- `ViewRooms` — Room availability viewer
- `Analytics` — Revenue reporting

---

## Database Setup

Create database:

```sql
CREATE DATABASE hoteldb;
USE hoteldb;
```

### Rooms Table

```sql
CREATE TABLE rooms(
room_no INT PRIMARY KEY,
room_type VARCHAR(30),
price DOUBLE,
status VARCHAR(20)
);
```

### Reservations Table

```sql
CREATE TABLE reservations(
id INT PRIMARY KEY AUTO_INCREMENT,
guest_name VARCHAR(100),
room_no INT,
days INT,
bill DOUBLE
);
```

### Insert Room Data

```sql
INSERT INTO rooms VALUES
(101,'Standard',500,'Available'),
(102,'Standard',500,'Available'),
(103,'Standard',500,'Available'),
(104,'Standard',500,'Available'),
(105,'Standard',500,'Available'),
(106,'Standard',500,'Available'),
(107,'Standard',500,'Available'),
(108,'Standard',500,'Available'),
(109,'Standard',500,'Available'),
(110,'Standard',500,'Available'),

(201,'Deluxe',1000,'Available'),
(202,'Deluxe',1000,'Available'),
(203,'Deluxe',1000,'Available'),
(204,'Deluxe',1000,'Available'),
(205,'Deluxe',1000,'Available'),
(206,'Deluxe',1000,'Available'),
(207,'Deluxe',1000,'Available'),
(208,'Deluxe',1000,'Available'),
(209,'Deluxe',1000,'Available'),
(210,'Deluxe',1000,'Available'),

(301,'Suite',2000,'Available'),
(302,'Suite',2000,'Available'),
(303,'Suite',2000,'Available'),
(304,'Suite',2000,'Available'),
(305,'Suite',2000,'Available'),
(306,'Suite',2000,'Available'),
(307,'Suite',2000,'Available'),
(308,'Suite',2000,'Available'),
(309,'Suite',2000,'Available'),
(310,'Suite',2000,'Available');
```

---

## Configure Database Connection

Update credentials inside:

```java
DriverManager.getConnection(
"jdbc:mysql://localhost:3306/hoteldb",
"root",
"your_password"
);
```

---

## How to Run

Compile and run:

```bash
javac HotelManagementSystem_Project.java
java HotelManagementSystem_Project
```

Or run directly from Eclipse.

---

## Screens / Modules

- Dashboard  
- Check-In Window  
- Guest Ledger  
- Check-Out Form  
- Room Status Viewer  
- Analytics Report

---

## Sample Functionalities

### Check-In
- Select room type  
- Enter stay duration  
- System allocates first available room  
- Bill generated automatically

### Check-Out
- Enter room number  
- Reservation removed  
- Room marked available again

### Analytics
- Calculates total revenue from active bookings

---

## Future Enhancements

- Customer login system
- Online payment integration
- Booking date scheduling
- Room service billing
- Admin authentication
- PDF invoice generation

---

## Author

Developed by **Suhas S**

---

## License

For educational/academic use.
