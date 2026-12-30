package com.example.range;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RangeTest {
    @Test
    void insideAndOutside() {
        Range r = new Range(0, 10);
        assertTrue(r.contains(5));
        assertFalse(r.contains(11));
    }

    @Test
    void length() {
        assertEquals(10, new Range(0, 10).length());
    }

    @Test
    void badRange() {
        assertThrows(IllegalArgumentException.class, () -> new Range(5, 0));
    }

@Test
void endsIncluded() {
    Range r = new Range(0, 10);
    assertTrue(r.contains(0));
    assertTrue(r.contains(10));
}
}
