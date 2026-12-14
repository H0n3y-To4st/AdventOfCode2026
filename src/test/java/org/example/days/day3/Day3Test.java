package org.example.days.day3;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day3Test {

    private static Day3 day3;

    @BeforeAll
    static void setup() {
        day3 = new Day3();
    }

    @Test
    void oneSquareTest() {
        String map =
                "#...#\n" +
                ".....\n" +
                ".....\n" +
                ".....\n" +
                "#...#";

        String[] matrix = day3.generateMatrix(map);
        int squaresCount = day3.countAlignedAndRotatedSquares(matrix);

        assertEquals(1, squaresCount);
    }

    @Test
    void squaresNoSpacingTest() {
        String map =    "#####\n" +
                        "#####\n" +
                        "#####\n" +
                        "#####\n" +
                        "#####";

        String[] matrix = day3.generateMatrix(map);
        int squaresCount = day3.countAlignedAndRotatedSquares(matrix);

        assertEquals(50, squaresCount);
    }

    @Test
    void squaresWithSpacingTest() {
        String map =
                "#.#.#\n" +
                ".....\n" +
                "#.#.#\n" +
                ".....\n" +
                "#.#.#";

        String[] matrix = day3.generateMatrix(map);
        int squaresCount = day3.countAlignedAndRotatedSquares(matrix);

        assertEquals(6, squaresCount);
    }

    @Test
    void noSquaresTest() {
        String map =
                "#...\n" +
                "....\n" +
                "....\n" +
                "...#";

        String[] matrix = day3.generateMatrix(map);
        int squaresCount = day3.countAlignedAndRotatedSquares(matrix);

        assertEquals(0, squaresCount);
    }

    @Test
    void rotatedSquareTest() {
        String map =
                        "..#..\n" +
                        ".....\n" +
                        "#...#\n" +
                        ".....\n" +
                        "..#..";

        String[] matrix = day3.generateMatrix(map);
        int squaresCount = day3.countAlignedAndRotatedSquares(matrix);

        assertEquals(1, squaresCount);
    }

    @Test
    void rotatedSquareAndAlignedTest() {
        String map =
                        "#..#..#\n" +
                        ".......\n" +
                        ".......\n" +
                        "#..#..#\n" +
                        ".......\n" +
                        ".......\n" +
                        "#..#..#";

        String[] matrix = day3.generateMatrix(map);
        int squaresCount = day3.countAlignedAndRotatedSquares(matrix);

        assertEquals(6, squaresCount);
    }

    @Test
    void rotatedSquaresAndAlignedTest() {
        String map =
                        "#.###\n" +
                        ".##.#\n" +
                        "##.##\n" +
                        ".#.#.\n" +
                        ".##.#";

        String[] matrix = day3.generateMatrix(map);
        int squaresCount = day3.countAlignedAndRotatedSquares(matrix);

        assertEquals(5, squaresCount);
    }
}
