# Difference Between Objects and Classes

## Overview

This repository demonstrates the conceptual difference between **classes** and **objects** in Java. It includes both a written explanation and a working Java program that shows how classes act as blueprints and how objects are created and used from those blueprints.

This project was created using **Visual Studio Code** as the IDE and Java as the programming language.

---

## Objects and Classes: Definitions and Conceptual Differences

In object-oriented programming, **classes** and **objects** are fundamental concepts that work together but serve different purposes.

A **class** is a blueprint or template that defines the structure and behavior of something. It specifies what data an object will contain (fields) and what actions it can perform (methods). A class itself does not represent a usable entity; instead, it provides a definition that other parts of a program can use to create objects. Classes help organize code and allow developers to model real-world concepts in a structured way.

An **object** is an actual instance created from a class. When an object is created, it occupies memory and contains its own specific data values while still following the structure defined by the class. Multiple objects can be created from the same class, and each object can store different data while sharing the same behavior.

The key conceptual difference is that a **class defines what something is**, while an **object represents a real instance of that definition**. A class exists at the design level, while objects exist at runtime and are what a program actively works with.

---

## Java Demonstration in This Repository

This project includes a simple Java program that demonstrates the difference between classes and objects:

- A class is defined to represent a general concept.
- Multiple objects are created from that class.
- Each object stores different data while using the same methods.
- Modifying one object does not affect the others, showing that each object has its own independent state.

---

## File Descriptions

- **`src/Car.java`**  
  Defines the `Car` class, which acts as a blueprint. It contains fields, a constructor, and methods that describe the structure and behavior shared by all car objects.

- **`src/Main.java`**  
  Contains the `main` method. This file creates multiple `Car` objects and demonstrates how objects are instantiated from a class and how they operate independently.

- **`README.md`**  
  Provides the written explanation of objects and classes and describes the purpose and structure of this repository.

---

## Conclusion

This repository demonstrates how classes and objects work together in Java. The class defines the structure and behavior, while objects are the actual instances created from that definition. Understanding this distinction is essential for writing effective object-oriented programs in Java.
