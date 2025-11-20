package com.example.ooplibrary.animals;

/**
 * Abstract Animal demonstrates abstraction and reuse.
 */
public abstract class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }

    // Behavior to implement by subclasses
    public abstract String speak();

    @Override
    public String toString() {
        return String.format("%s(name=%s, age=%d)", this.getClass().getSimpleName(), name, age);
    }
}
