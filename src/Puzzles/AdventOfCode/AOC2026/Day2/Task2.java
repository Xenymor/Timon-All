package Puzzles.AdventOfCode.AOC2026.Day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Task2 {

    public static final int COLOR_COUNT = 6;

    static void main() throws IOException {
        String line = Files.readAllLines(Path.of("src/Puzzles/AdventOfCode/AOC2026/Day2/input.txt")).getFirst();

        char[] charArray = line.toCharArray();
        int[] targetCounts = new int[COLOR_COUNT];
        int stepCount = charArray.length;

        for (char c : charArray) {
            int num;
            switch (c) {
                case 'r' -> num = 0;
                case 'o' -> num = 1;
                case 'y' -> num = 2;
                case 'g' -> num = 3;
                case 'b' -> num = 4;
                case 'v' -> num = 5;
                default -> throw new IllegalStateException("Unexpected value: " + c);
            }
            targetCounts[num]++;
        }

        int distance = 0;
        int currNum = 0;

        for (int currStepCount = 0; currStepCount < stepCount; currStepCount++) {
            int index = currNum;
            while (targetCounts[index] <= 0) {
                index = (index - 1 + COLOR_COUNT) % COLOR_COUNT;
            }

            targetCounts[index]--;
            int length = index - currNum;
            currNum = index;
            if (length < 1) {
                length += 6;
            }
            distance += length;
        }

        System.out.println(distance);
    }
}
