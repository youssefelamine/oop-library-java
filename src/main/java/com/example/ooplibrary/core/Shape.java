package com.example.ooplibrary.core;

/**
 * A simple Shape interface demonstrating abstraction.
 */
public interface Shape {
    double area();
    double perimeter();

    default String describe() {
        return String.format("%s: area=%.4f, perimeter=%.4f", this.getClass().getSimpleName(), area(), perimeter());
    }
}
