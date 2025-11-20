package com.example.ooplibrary;

import com.example.ooplibrary.animals.Animal;
import com.example.ooplibrary.animals.Cat;
import com.example.ooplibrary.animals.Dog;
import com.example.ooplibrary.core.Circle;
import com.example.ooplibrary.core.Rectangle;
import com.example.ooplibrary.core.Renderer;

import java.util.ArrayList;
import java.util.List;

/**
 * Small demo to show how to use the library classes.
 */
public class LibraryDemo {
    public static void main(String[] args) {
        // Shapes
        List<com.example.ooplibrary.core.Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(2.5));
        shapes.add(new Rectangle(3, 4));
        Renderer.renderShapes(shapes);

        // Animals
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog("Rex", 5));
        animals.add(new Cat("Whiskers", 3));

        System.out.println("\nAnimals:");
        for (Animal a : animals) {
            System.out.printf(" - %s says: %s\n", a, a.speak());
        }
    }
}
