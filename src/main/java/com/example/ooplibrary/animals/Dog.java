package com.example.ooplibrary.animals;

public class Dog extends Animal {
    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public String speak() {
        return "Woof!";
    }
}
