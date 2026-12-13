package com.learning;

public class Person {

    private String name;
    private String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void displayPersonDetail() {
        System.out.println("Person Name: " + name);
        System.out.println("Person Email: " + email);
    }
}
