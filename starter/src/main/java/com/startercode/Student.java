package com.startercode;

public class Student {

    private String name;
    private int age;

    public Student(String name, int age) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (age < 16 || age > 120) {
            throw new IllegalArgumentException(
                "Age must be between 16 and 120"
            );
        }

        this.name = name;
        this.age = age;
    }

    public void printDetails() {
        System.out.println(name + " is " + age + " years old.");
    }
}
