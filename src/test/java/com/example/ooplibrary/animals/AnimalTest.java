package com.example.ooplibrary.animals;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AnimalTest {
    @Test
    void dogAndCatSpeak() {
        Dog d = new Dog("Buddy", 2);
        Cat c = new Cat("Luna", 1);
        assertEquals("Woof!", d.speak());
        assertEquals("Meow", c.speak());
    }
}
