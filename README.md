Vehicle Management System

Project Overview
This project is a simple Vehicle Management System written in Java.
The goal of the project is to show basic Object-Oriented Programming concepts.
It demonstrates inheritance, abstraction, composition, and method overriding.

The system has different types of vehicles such as Car, Motorcycle, and Truck.
All vehicles are based on one abstract class called Vehicle.

Class Structure

Vehicle
Vehicle is an abstract class.
It contains common fields like brand and year.
It has abstract methods startEngine() and stopEngine().
It also has a method displayInfo().

Car, Motorcycle, Truck
These classes extend the Vehicle class.
Each class overrides startEngine() and stopEngine().
This shows method overriding and inheritance.

Driver
The Driver class stores driver information.
Each vehicle has one driver.
One driver can be assigned to multiple vehicles.

How to Compile and Run

Open the project folder and run the following commands:

javac *.java
java Main

Program Behavior

The program creates different vehicle objects.
It stores them in an array of Vehicle objects.
A loop is used to start the engine, display information, and stop the engine.
Driver information is also displayed for each vehicle.

Reflection

Inheritance helped to reduce code duplication.
All vehicles share common properties from the Vehicle class.

Method overriding allowed each vehicle to have its own engine behavior.
Using abstract classes made the program structure clear and organized.
