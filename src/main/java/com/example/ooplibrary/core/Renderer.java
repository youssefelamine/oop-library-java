package com.example.ooplibrary.core;

import java.util.List;

/**
 * Renderer demonstrates polymorphism by accepting a list of Shape.
 */
public class Renderer {
    public static void renderShapes(List<Shape> shapes) {
        System.out.println("Rendering shapes:");
        for (Shape s : shapes) {
            System.out.println(" - " + s.describe());
        }
    }
}
