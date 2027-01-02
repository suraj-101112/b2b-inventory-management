# B2B Inventory Management System

A web-based B2B inventory management system built with Java, Spring Boot, React and MySQL. Administrators can manage products, suppliers, retailers, stock, orders and payments, and view business reports from a single dashboard.

The project started as a Java + JDBC console application (in `src`) and was extended with a REST API backend and a React frontend.

## Live Demo

- Website: https://b2b-inventory-web.vercel.app
- Demo login: `demo` / `demo123`
- Hosting: Vercel (frontend and backend), TiDB Cloud (database)

## Features

- Admin login
- Products: add, edit, delete (with supplier dropdown)
- Suppliers and retailers: add, edit, delete
- Inventory: add stock, set quantity, low-stock highlighting
- Orders: create orders for a retailer and update order status
- Payments: record payments against an order and update payment status
- Reports: totals for products, suppliers, retailers, orders and payments, plus stock and payment reports

## Tech Stack

- Backend: Java, Spring Boot, Spring JDBC, REST API
- Frontend: React (Vite), HTML, CSS, JavaScript
- Database: MySQL
- Console version: Java, JDBC

## Project Structure

```
backend/    Spring Boot REST API
frontend/   React application
database/   MySQL script (tables and sample data)
src/        Original Java console application
lib/        MySQL connector for the console application
start.bat   Starts backend and frontend together (Windows)
```

## How to Run

### Prerequisites

- JDK 21 or newer
- Node.js
- MySQL 8

### 1. Set up the database

Import the script into MySQL (MySQL Workbench, or the command line):

```
mysql -u root -p < database/b2b_inventory.sql
```

### 2. Set the database password

The password is read from an environment variable, so it is never stored in the code. On Windows:

```
setx DB_PASSWORD "your_mysql_password"
```

Open a new terminal after this.

### 3. Install frontend packages (first time only)

```
cd frontend
npm install
```

### 4. Start the application

Windows: double-click `start.bat` (or run `.\start.bat`).

Or start each part manually in two terminals:

```
cd backend
.\mvnw.cmd spring-boot:run
```

```
cd frontend
npm run dev
```

Open http://localhost:5173

### Demo login

- Username: `demo`
- Password: `demo123`

## Screenshots

<!-- Add screenshots here, for example:
![Login](screenshots/login.png)
![Products](screenshots/products.png)
![Reports](screenshots/reports.png)
-->

## Future Improvements

- Order items with automatic stock deduction (the `order_details` table already exists)
- JWT authentication and password hashing
- Search, filters and pagination
- Charts on the reports page

## Developer

Suraj Survase ([GitHub](https://github.com/suraj-101112))