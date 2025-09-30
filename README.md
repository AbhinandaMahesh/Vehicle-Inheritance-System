# Vehicle-Inheritance-System
A comprehensive Java demonstration of object-oriented programming concepts including inheritance, polymorphism, method overriding, and final classes/methods.  
📖 Overview
📖 Overview
This project implements a vehicle management system that showcases various types of inheritance in Java. It serves as an educational example for understanding core OOP principles through a practical vehicle hierarchy.

🏗️ Project Structure
Class Hierarchy
text
Vehicle (Base Class)
├── Car (Single Inheritance)
│   └── ElectricCar (Multilevel Inheritance)
├── Bike (Hierarchical Inheritance)
└── Truck (Final Class - Hierarchical Inheritance)
🎯 Features Demonstrated
1. Inheritance Types
Single Inheritance: Vehicle → Car

Multilevel Inheritance: Vehicle → Car → ElectricCar

Hierarchical Inheritance: Multiple classes (Car, Bike, Truck) inheriting from Vehicle

2. OOP Concepts
Method Overriding: Custom start() implementations in each subclass

Constructor Chaining: Using super() for parent constructor calls

Final Keyword:

Final class (Truck - cannot be extended)

Final method (horn() - cannot be overridden)

Final variable (wheels - constant value)

Dynamic Method Dispatch: Runtime polymorphism using parent references

3. Key Methods
start(): Overridden in each subclass to demonstrate polymorphism

horn(): Final method with consistent behavior across all vehicles

Constructor calls showing inheritance chain

🚀 Code Examples
Single Inheritance
java
Car c1 = new Car("Toyota", 5);
c1.start(); // Calls Car's overridden start method
Multilevel Inheritance
java
ElectricCar e1 = new ElectricCar("Tesla", 5, 100);
e1.start(); // ElectricCar's specific implementation
Runtime Polymorphism
java
Vehicle ref = new Car("Honda", 5);
ref.start(); // Dynamically calls Car's start method at runtime
📊 Output Example
text
--- Demonstrating Inheritance and Polymorphism ---
Vehicle constructor called
Car constructor called
Toyota Car with 5 seats is starting...
Beep beep!

--- Dynamic Method Dispatch ---
Toyota Car with 5 seats is starting...
Tesla ElectricCar with battery 100 kWh is starting silently...
🛠️ Technologies Used
Java (Core OOP features)

Object-Oriented Programming Principles

Inheritance & Polymorphism

📁 File Structure
text
vehicle-inheritance-system/
├── VehicleManagement.java
├── README.md
└── (compiled .class files)
🚦 How to Run
Compile the Java file:

bash
javac VehicleManagement.java
Run the program:

bash
java VehicleManagement
💡 Learning Outcomes
After exploring this project, you'll understand:

How to implement different types of inheritance in Java

The practical use of method overriding and the @Override annotation

When and why to use final classes and methods

How dynamic method dispatch enables runtime polymorphism

Constructor chaining using super()

The difference between method overriding and method overloading

🔧 Potential Extensions
Add more vehicle types (Motorcycle, Bus, etc.)

Implement interfaces for additional behaviors

Add exception handling for invalid inputs

Create a vehicle management system with CRUD operations

Implement comparable interface for sorting vehicles

👨‍💻 Author
This project serves as an educational demonstration of Java inheritance concepts suitable for students and developers learning object-oriented programming.


