package org.example.days.day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Day3 {

    public String readFile() {
        try {
            return Files.readString(Paths.get("./src/main/java/org/example/days/day3/input.txt"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String[] generateMatrix(String text) {
            return text.split("\n");
    }

    public int countSquares(String[] matrix) {
        int count = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length(); j++) {
                if (matrix[i].charAt(j) != '#') {
                    continue;
                }

                for (int k = j + 1; k < matrix[i].length(); k++) {

                    if (matrix[i].charAt(k) != '#') {
                        continue;
                    }

                    int distance = k - j;
                    int bottomRow = i + distance;

                    if (bottomRow >= matrix.length) {
                        continue;
                    }
                    if (k >= matrix[bottomRow].length()) {
                        continue;
                    }
                    if (j >= matrix[bottomRow].length()) {
                        continue;
                    }
                    if (matrix[bottomRow].charAt(j) == '#' && matrix[bottomRow].charAt(k) == '#') {
                        count++;
                    }
                }
            }
        }

        return count;
    }
}
