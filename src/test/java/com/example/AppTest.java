package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test
    void testAdd() {
        App app = new App();
        assertEquals(5, app.add(2, 3));
        assertEquals(0, app.add(-1, 1));
    }

    @Test
    void testGreet() {
        App app = new App();
        assertEquals("Hello, World!", app.greet("World"));
        assertEquals("Hello, Maven!", app.greet("Maven"));
    }
}
