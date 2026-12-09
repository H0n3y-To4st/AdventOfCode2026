package org.example.days.day2;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day2Test {

    private static Day2 day2;

    @BeforeAll
    static void setup() {
        day2 = new Day2();
    }

    @Test
    void AOCExampleTest1() {
        String test = "roygbv";
        assertEquals(11, day2.solution(test.toCharArray()));
    }

    @Test
    void AOCExampleTest2() {
        String test = "vbgyor";
        assertEquals(30, day2.solution(test.toCharArray()));
    }

    @Test
    void AOCExampleTest3() {
        String test = "vvvvvv";
        assertEquals(35, day2.solution(test.toCharArray()));
    }
}