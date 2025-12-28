package model;

import interfaces.IWork;
import interfaces.IStudy;

public class Employee extends Human implements IWork, IStudy {

    private String job;
    private float salary;

    public Employee(int age, String name, boolean male,
                    String job, float salary) {
        super(age, name, male);
        this.job = job;
        this.salary = salary;
    }

    @Override
    public void activity() {
        System.out.println("Employee is working");
    }

    @Override
    public void work() {
        System.out.println("Job: " + job);
    }

    @Override
    public void showSalary() {
        System.out.println("Salary: " + salary);
    }

    @Override
    public void study() {
        System.out.println("Employee studies after work");
    }

    @Override
    public void passExam() {
        System.out.println("Employee passed exam");
    }
}