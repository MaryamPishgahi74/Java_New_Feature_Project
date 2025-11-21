package org.example.java25.constructor;

public class Employee extends Person {

    final String name;
    final int age;

    Employee(String name, int age) {
        super(age);  // باید اول باشه!
        if (age < 18 || age > 67)
            throw new IllegalArgumentException("Age invalid");
        this.name = name;
    }
}


