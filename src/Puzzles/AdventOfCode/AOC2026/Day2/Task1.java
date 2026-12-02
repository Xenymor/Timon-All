package Puzzles.AdventOfCode.AOC2026.Day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Task1 {
    static void main() throws IOException {
        String line = Files.readAllLines(Path.of("src/Puzzles/AdventOfCode/AOC2026/Day2/input.txt")).getFirst();

        char[] charArray = line.toCharArray();
        int[] targets = new int[charArray.length];

        for (int i = 0; i < charArray.length; i++) {
            int num;
            switch (charArray[i]) {
                case 'r' -> num = 0;
                case 'o' -> num = 1;
                case 'y' -> num = 2;
                case 'g' -> num = 3;
                case 'b' -> num = 4;
                case 'v' -> num = 5;
                default -> throw new IllegalStateException("Unexpected value: " + charArray[i]);
            }
            targets[i] = num;
        }

        int stepCount = 0;
        int currNum = 0;
        for (int target : targets) {
            int length = target - currNum;
            currNum = target;
            if (length < 1) {
                length += 6;
            }
            stepCount += length;
        }

        System.out.println(stepCount);
    }
}
