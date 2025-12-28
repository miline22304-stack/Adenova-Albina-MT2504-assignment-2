package model;

public abstract class Human {

    protected int age;
    protected String name;
    protected boolean male;

    public Human(int age, String name, boolean male) {
        this.age = age;
        this.name = name;
        this.male = male;
    }

    public void sayHello() {
        System.out.println("Hi, my name is " + name);
    }

    public abstract void activity();
}