# Java OOP Practice

25 standalone Java programs covering object-oriented programming, from foundational syntax to small console-based applications. Each program contains a `main()` method and a reproducible example.

## Topics

- Classes, objects, constructors, encapsulation and access modifiers
- Inheritance, overloading, overriding and runtime polymorphism
- Abstract classes, interfaces, aggregation and composition
- Collections, enums, records, validation and custom exceptions

## Program index

| # | Program | Focus |
|---|---|---|
| 01 | [Student Management](src/StudentManagement.java) | Classes and objects |
| 02 | [Bank Account](src/BankAccountDemo.java) | Encapsulation |
| 03 | [Employee Details](src/EmployeeDetails.java) | Constructors and this |
| 04 | [Product Inventory](src/ProductInventory.java) | Constructor overloading |
| 05 | [Area Calculator](src/AreaCalculator.java) | Method overloading |
| 06 | [Vehicle System](src/VehicleSystem.java) | Single inheritance |
| 07 | [Employee Hierarchy](src/EmployeeHierarchy.java) | Multilevel inheritance |
| 08 | [Shape System](src/ShapeSystem.java) | Hierarchical inheritance |
| 09 | [Salary Calculator](src/SalaryCalculator.java) | Method overriding |
| 10 | [Notification System](src/NotificationSystem.java) | Runtime polymorphism |
| 11 | [ATM System](src/ATMSystem.java) | Abstract classes |
| 12 | [Payment Gateway](src/PaymentGateway.java) | Interfaces |
| 13 | [Smart Home Devices](src/SmartHomeDevices.java) | Multiple interfaces |
| 14 | [University System](src/UniversitySystem.java) | Aggregation |
| 15 | [Car and Engine](src/CarAndEngine.java) | Composition |
| 16 | [Employee ID Generator](src/EmployeeIdGenerator.java) | static and final |
| 17 | [Online Shopping Cart](src/OnlineShoppingCart.java) | OOP and ArrayList |
| 18 | [Contact Management](src/ContactManagement.java) | OOP and HashMap |
| 19 | [Order Status System](src/OrderStatusSystem.java) | Enums and state transitions |
| 20 | [Library Management](src/LibraryManagement.java) | Object relationships and collections |
| 21 | [Hotel Reservation](src/HotelReservation.java) | Encapsulation and validation |
| 22 | [Banking Transactions](src/BankingTransactions.java) | Custom checked exceptions |
| 23 | [Hospital Management](src/HospitalManagement.java) | Interacting classes and appointment scheduling |
| 24 | [Food Ordering System](src/FoodOrderingSystem.java) | Interfaces, composition and collections |
| 25 | [Parking Lot System](src/ParkingLotSystem.java) | Abstraction, polymorphism and encapsulation |

## Running locally

Requires JDK 17 or later. No external dependencies, build tools or database required.

From the repository root:

```bash
mkdir -p out
javac --release 17 -d out src/*.java
java -cp out BankAccountDemo
java -cp out ParkingLotSystem
```

Or run a single file directly (Java 17+):

```bash
java src/StudentManagement.java
```

To compile and run every demonstration on macOS, Linux or Git Bash:

```bash
bash run-all.sh
```

## Sample output: Parking Lot System

```text
Car slot: 1
Duplicate parking: -1
Bike slot: 2
Second car (full): -1
Car fee: Rs. 120
Second car (after exit): 1
```

## Scope and design decisions

Each file is independently runnable. Nested types keep related code together and avoid naming conflicts. The examples use fixed sample data for reproducibility, and the larger examples demonstrate selected success and rejection paths. Financial values are whole rupees for simplicity. Payment and notification integrations are simulated; data is stored in memory and lost on exit. These are learning demonstrations, not production applications.

## Ideas for further practice

- Add a menu-driven interface to Library Management or Parking Lot System.
- Split a larger program into separate classes and packages.
- Add JUnit tests for validation and failure cases.
- Add persistence using files or a database.
- Document your own design choices and improvements in this README.
