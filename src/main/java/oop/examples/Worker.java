package oop.examples;

public class Worker {
    String name;
    String position;
    int salary;


    Worker(String name, String position, int salary) {
        this.name = name;
        this.position = position;
        this.salary = salary;
    }
    Worker() {
        name = "Petr";
        position = "Mechanic";
        salary = 50_000;
    }

    String showInfo() {
        System.out.println(name + "-" + position + " Зарплата: " + salary);
        return name + "-" + position + " Зарплата: " + salary;
    }
}
