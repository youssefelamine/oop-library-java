package com.example.ooplibrary.core;

/**
 * Rectangle demonstrates encapsulation and basic geometry.
 */
public class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        setWidth(width);
        setHeight(height);
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }

    public void setWidth(double width) {
        if (width < 0) throw new IllegalArgumentException("width must be >= 0");
        this.width = width;
    }

    public void setHeight(double height) {
        if (height < 0) throw new IllegalArgumentException("height must be >= 0");
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }
}
