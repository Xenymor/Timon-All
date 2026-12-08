package Puzzles.AdventOfCode.AOC2026.Day3;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.List;

public class Task2 {
    static void main() throws IOException {
        List<String> input = Files.readAllLines(Path.of("src/Puzzles/AdventOfCode/AOC2026/Day3/input.txt"));

        HashMap<Integer, HashSet<Integer>> xy = new HashMap<>(input.size());

        List<Point> points = new ArrayList<>();

        for (int y = 0; y < input.size(); y++) {
            String line = input.get(y);

            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == '#') {
                    xy.computeIfAbsent(x, _ -> new HashSet<>()).add(y);

                    points.add(new Point(x, y));
                }
            }
        }

        HashSet<Integer> defaultValue = new HashSet<>();

        int squareCount = 0;
        for (int i = 0; i < points.size(); i++) {
            Point first = points.get(i);

            for (int j = i + 1; j < points.size(); j++) {
                Point second = points.get(j);

                int dX = second.x - first.x;
                int dY = second.y - first.y;

                Point third1 = new Point(first.x + dY, first.y - dX);
                Point third2 = new Point(first.x - dY, first.y + dX);

                Point fourth1 = new Point(second.x + dY, second.y - dX);
                Point fourth2 = new Point(second.x - dY, second.y + dX);

                if (xy.getOrDefault(third1.x, defaultValue).contains(third1.y) &&  xy.getOrDefault(fourth1.x, defaultValue).contains(fourth1.y)) {
                    squareCount++;
                }

                if (xy.getOrDefault(third2.x, defaultValue).contains(third2.y) && xy.getOrDefault(fourth2.x, defaultValue).contains(fourth2.y)) {
                    squareCount++;
                }
            }
        }

        System.out.println(squareCount/4);
    }
}
