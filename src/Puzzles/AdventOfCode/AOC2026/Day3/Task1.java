package Puzzles.AdventOfCode.AOC2026.Day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Task1 {
    static void main() throws IOException {
        List<String> input = Files.readAllLines(Path.of("src/Puzzles/AdventOfCode/AOC2026/Day3/input.txt"));

        HashMap<Integer, HashSet<Integer>> xy = new HashMap<>(input.size());
        HashMap<Integer, HashSet<Integer>> yx = new HashMap<>(input.size());

        for (int y = 0; y < input.size(); y++) {
            String line = input.get(y);

            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == '#') {
                    xy.computeIfAbsent(x, _ -> new HashSet<>()).add(y);
                    yx.computeIfAbsent(y, _ -> new HashSet<>()).add(x);
                }
            }
        }

        Integer[] yValues = xy.keySet().toArray(new Integer[0]);

        int squareCount = 0;
        for (int k = 0; k < yValues.length; k++) {
            Integer y = yValues[k];

            Integer[] xValues = yx.get(y).toArray(new Integer[0]);

            for (int i = 0; i < xValues.length - 1; i++) {
                Integer x1 = xValues[i];
                for (int j = i + 1; j < xValues.length; j++) {
                    Integer x2 = xValues[j];

                    int dist = Math.abs(x1 - x2);
                    int newY = k + dist;

                    if (!yx.containsKey(newY)) {
                        continue;
                    }

                    HashSet<Integer> xValues1 = yx.get(newY);

                    if (xValues1.contains(x1) && xValues1.contains(x2)) {
                        squareCount++;
                    }
                }
            }
        }

        System.out.println(squareCount);
    }
}
