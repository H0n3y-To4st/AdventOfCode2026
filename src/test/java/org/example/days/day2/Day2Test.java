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
    void calculateProgramDistance() {
        String test = "roygbv";
        assertEquals(11, day2.stepCounter(test.toCharArray()));

        test = "vbgyor";
        assertEquals(30, day2.stepCounter(test.toCharArray()));

        test = "vvvvvv";
        assertEquals(35, day2.stepCounter(test.toCharArray()));
    }

    @Test
    void rearrangeProgramForLongestDistance() {
        String test = "rybryb";
        assertEquals("rrbbyy", String.valueOf(day2.sortForLongestDistance(test.toCharArray())));

        test = "vrvbvg";
        assertEquals("rvvvbg", String.valueOf(day2.sortForLongestDistance(test.toCharArray())));

        test = "groovyyoyo";
        assertEquals("rvgyyyoooo", String.valueOf(day2.sortForLongestDistance(test.toCharArray())));
    }

    @Test
    void calculateProgramLongestDistance() {
        String test = "rybryb";
        assertEquals(32, day2.stepCounter(day2.sortForLongestDistance(test.toCharArray())));

        test = "vrvbvg";
        assertEquals(33, day2.stepCounter(day2.sortForLongestDistance(test.toCharArray())));

        test = "groovyyoyo";
        assertEquals(55, day2.stepCounter(day2.sortForLongestDistance(test.toCharArray())));
    }
}
