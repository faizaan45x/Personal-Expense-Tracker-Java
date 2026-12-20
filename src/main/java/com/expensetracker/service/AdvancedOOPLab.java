package com.expensetracker.service;

interface Printable {
    void printDetails();
}

abstract class LabPerson {
    protected String name;
    protected int age;

    public LabPerson(String name) {
        this(name, 0);
    }

    public LabPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void showRole();

    public void showInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public final void showInstitute() {
        System.out.println("Institute: Advanced Programming Lab");
    }
}

class LabStudent extends LabPerson implements Printable {
    private final int studentId;

    public LabStudent(String name, int age, int studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    @Override
    public void showRole() {
        System.out.println(name + " is a Student.");
    }

    @Override
    public void printDetails() {
        System.out.println("Student ID: " + studentId);
    }

    // Method Overloading
    public void study() {
        System.out.println(name + " is studying.");
    }

    public void study(String subject) {
        System.out.println(name + " is studying " + subject + ".");
    }

    // Inner Class
    class StudentCard {
        public void displayCard() {
            System.out.println("Student Card: " + name
                    + " | ID: " + studentId);
        }
    }
}

class GraduateStudent extends LabStudent {
    public GraduateStudent(String name, int age, int studentId) {
        super(name, age, studentId);
    }

    @Override
    public void showRole() {
        System.out.println(name + " is a Graduate Student.");
    }
}

final class LabUtility {
    public static void showMessage() {
        System.out.println("Final class demonstration successful.");
    }
}

public class AdvancedOOPLab {

    // Constructor Overloading
    public AdvancedOOPLab() {
        System.out.println("Default constructor called.");
    }

    public AdvancedOOPLab(String message) {
        System.out.println(message);
    }

    public static void main(String[] args) {

        System.out.println("===== ADVANCED OOP LAB =====");

        // Constructor Overloading
        AdvancedOOPLab demo1 = new AdvancedOOPLab();
        AdvancedOOPLab demo2 =
                new AdvancedOOPLab("Parameterized constructor called.");

        // Creating objects
        LabStudent student =
                new LabStudent("Rahim", 22, 34201);

        student.showInfo();
        student.showInstitute();

        // Method Overloading
        student.study();
        student.study("Java Programming");

        // Interface
        student.printDetails();

        // Inner Class
        LabStudent.StudentCard card = student.new StudentCard();
        card.displayCard();

        // Multilevel Inheritance and Runtime Polymorphism
        LabPerson person = new GraduateStudent("Karim", 24, 34202);
        person.showRole();
        person.showInfo();

        // Abstract Class reference
        LabPerson anotherPerson = student;
        anotherPerson.showRole();

        // Final class
        LabUtility.showMessage();

        System.out.println("===== OOP DEMO COMPLETED =====");
    }
}