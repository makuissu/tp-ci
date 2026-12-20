package com.tp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void testAdd() { assertEquals(6, new App().add(2, 3)); }
}