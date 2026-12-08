package Puzzles.AdventOfCode.AOC2026.Day7;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task1 {
    static void main() throws IOException {
        List<String> input = Files.readAllLines(Path.of("src/Puzzles/AdventOfCode/AOC2026/Day7/input.txt"));

        HashMap<String, Point> fixed = new HashMap<>();
        HashMap<String, Map.Entry<String, Point>> relations = new HashMap<>();
        HashMap<String, Map.Entry<String, String>> between = new HashMap<>();

        for (String line : input) {
            if (line.contains("is at")) {
                String[] parts = line.split(" is at ");
                String name = parts[0];
                String[] coords = parts[1].split(",");
                fixed.put(name, new Point(Integer.parseInt(coords[0]), Integer.parseInt(coords[1])));
            } else if (line.contains("is between")) {
                String[] parts = line.split(" is between ");
                String name = parts[0];
                String[] others = parts[1].split(" and ");
                between.put(name, Map.entry(others[0], others[1]));
            } else if (line.contains("from")) {
                String[] parts = line.split(" is ");
                String name = parts[0];
                parts = parts[1].split(" from ");
                String[] coords = parts[0].split(",");
                relations.put(name, Map.entry(parts[1], new Point(Integer.parseInt(coords[0]), Integer.parseInt(coords[1]))));
            }
        }

        Point pos = find("SHOVEL", fixed, relations, between);
        System.out.println("SHOVEL at " + pos.x + "," + pos.y);
    }

    private static Point find(String toSearch, HashMap<String, Point> fixed, HashMap<String, Map.Entry<String, Point>> relations, HashMap<String, Map.Entry<String, String>> between) {
        if (fixed.containsKey(toSearch)) {
            return fixed.get(toSearch);
        }

        if (relations.containsKey(toSearch)) {
            var relation = relations.get(toSearch);
            Point relative = find(relation.getKey(), fixed, relations, between);
            Point pos = new Point(relative.x + relation.getValue().x, relative.y + relation.getValue().y);
            fixed.put(toSearch, pos);
            return pos;
        }

        if (between.containsKey(toSearch)) {
            var relation = between.get(toSearch);
            Point relative1 = find(relation.getKey(), fixed, relations, between);
            Point relative2 = find(relation.getValue(), fixed, relations, between);
            Point pos = new Point((relative1.x + relative2.x) / 2, (relative1.y + relative2.y) / 2);
            fixed.put(toSearch, pos);
            return pos;
        }

        throw new IllegalArgumentException(toSearch + " has no relations");
    }
}
