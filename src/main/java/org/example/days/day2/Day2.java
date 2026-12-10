package org.example.days.day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.stream.Collectors;

public class Day2 {

    /*
    The waypoints appear in a repeating pattern of six colors:
    red (r), orange (o), yellow (y), green (g), blue (b), and violet (v). The robot starts at a red waypoint.
     */

    public char[] readFile() {
        try {
            String text = Files.readString(Paths.get("./src/main/java/org/example/days/day2/input.txt"));
            return text.trim().toCharArray();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    //we are transversing a looping pattern of roygbv...
    public int stepCounter(char[] program) {
        int currentPos = 0;
        char currentSpace = 'r';
        int steps = 0;

        while (currentPos < program.length) {
            currentSpace = nextWaypoint(currentSpace);
            if (program[currentPos] == currentSpace) {
                currentPos++;
            }
            steps++;
        }
        return steps;
    }

    public char[] sortForLongestDistance(char[] program) {
        String pattern = "rvbgyo"; // desired pattern, reverse order of original pattern except for r
        int[] rank = new int[122]; //store as unicode values, example: 'y' = 121 and is the highest we expect here
        for (int i = 0; i < pattern.length(); i++) {
            rank[pattern.charAt(i)] = i;
        }
        Character[] chars = new String(program).chars()
                .mapToObj(c -> (char) c).toArray(Character[]::new);

        Arrays.sort(chars, (a, b) -> rank[a] - rank[b]);

        return Arrays.stream(chars)
                .map(Object::toString)
                .collect(Collectors.joining())
                .toCharArray();
    }

    public char nextWaypoint(char current) {
        switch (current) {
            case 'r':
                current = 'o';
                break;
            case 'o':
                current = 'y';
                break;
            case 'y':
                current = 'g';
                break;
            case 'g':
                current = 'b';
                break;
            case 'b':
                current = 'v';
                break;
            case 'v':
                current = 'r';
                break;
        }
        return current;
    }
}