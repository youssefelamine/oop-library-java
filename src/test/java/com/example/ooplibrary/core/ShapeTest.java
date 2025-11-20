package com.example.ooplibrary.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShapeTest {
    @Test
    void circleAreaAndPerimeter() {
        Circle c = new Circle(1.0);
        assertEquals(Math.PI, c.area(), 1e-9);
        assertEquals(2 * Math.PI, c.perimeter(), 1e-9);
    }

    @Test
    void rectangleAreaAndPerimeter() {
        Rectangle r = new Rectangle(2, 3);
        assertEquals(6.0, r.area(), 1e-9);
        assertEquals(10.0, r.perimeter(), 1e-9);
    }
}
