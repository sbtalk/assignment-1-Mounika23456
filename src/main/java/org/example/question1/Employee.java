package org.example.question1;

public class Employee {
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String display() {
        return id+" "+name+" "+salary;
    }
}
