package org.example.days.day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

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

    public int countAlignedSquares(String[] matrix) {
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

    public int countAlignedAndRotatedSquares(String[] matrix) {
        int count = 0;
        Set<String> squares = new HashSet<>();

        // Row and column lookup
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length(); j++) {
                if (matrix[i].charAt(j) != '#') {
                    continue;
                }

                for (int k = 0; k < matrix.length; k++) {
                    for (int l = 0; l < matrix[k].length(); l++) {
                        if (matrix[k].charAt(l) != '#') {
                            continue;
                        }

                        if (i == k && j == l) {
                            continue;
                        }

                        int dx = l - j;
                        int dy = k - i;

                        // check both rotation directions
                        // don't repeat the same calculation twice, saves sanity
                        for (int direction : new int[]{-1, 1}) {
                            // get the vectors we need
                            // to rotate a vector by 90 degrees, swap the coords and negate one
                            // (dx,dy) → (dy,−dx), clockwise and anticlockwise respectively
                            int rotatedDx = direction * dy;
                            int rotatedDy = direction * -dx;

                            // calculate what the other 2 corners would be
                            int x3 = i + rotatedDy;
                            int y3 = j + rotatedDx;

                            int x4 = k + rotatedDy;
                            int y4 = l + rotatedDx;

                            // Check for valid bounds
                            if (x3 < 0 || x3 >= matrix.length ||
                                    y3 < 0 || y3 >= matrix[0].length() ||
                                    x4 < 0 || x4 >= matrix.length ||
                                    y4 < 0 || y4 >= matrix[0].length()) {
                                continue;
                            }

                            // Confirm for trees at both points
                            if (matrix[x3].charAt(y3) != '#' ||
                                    matrix[x4].charAt(y4) != '#') {
                                continue;
                            }

                            // So we can avoid the same square being counted twice
                            int[][] points = {
                                    {i, j}, {k, l}, {x3, y3}, {x4, y4}
                            };

                            // Comparator
                            // sort the points before recording them, prevents recording duplicate squares
                            // if we were to start at a different point
                            Arrays.sort(points, (a, b) -> {
                                if (a[0] != b[0]) {
                                    return Integer.compare(a[0], b[0]);
                                }
                                return Integer.compare(a[1], b[1]);
                            });

                            // create a unique ID for the square found
                            String key = Arrays.deepToString(points);

                            // Using hashset to avoid duplicates
                            // cannot use hashmap here
                            if (squares.add(key)) {
                                count++;
                            }
                        }
                    }
                }
            }
        }
        return count;
    }
}
