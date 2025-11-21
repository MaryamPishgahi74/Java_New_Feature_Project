package org.example.java25.constructor;

public class Employee2 extends Person {
    final String name;
    final int age;

    Employee2(String name, int age) {
        if (age < 18 || age > 67)
            throw new IllegalArgumentException("Age must be between 18 and 67");
        super(age);  // حالا می‌تونه بعد validation باشه!
        this.name = name;
    }

}
