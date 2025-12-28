package model;

import interfaces.IStudy;

public final class Student extends Human implements IStudy {

    private String faculty;
    private final float scholarship;

    public Student(int age, String name, boolean male,
                   String faculty, float scholarship) {
        super(age, name, male);
        this.faculty = faculty;
        this.scholarship = scholarship;
    }

    @Override
    public void activity() {
        System.out.println("Student is studying");
    }

    @Override
    public void study() {
        System.out.println("Faculty: " + faculty);
    }

    @Override
    public void passExam() {
        System.out.println("Student passed exam");
    }

    public final void showScholarship() {
        System.out.println("Scholarship: " + scholarship);
    }
}