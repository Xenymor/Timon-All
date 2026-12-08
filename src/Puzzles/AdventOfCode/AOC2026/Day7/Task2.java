package Puzzles.AdventOfCode.AOC2026.Day7;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.List;

public class Task2 {
    static void main() throws IOException {
        List<String> input = Files.readAllLines(Path.of("src/Puzzles/AdventOfCode/AOC2026/Day7/input.txt"));

        HashMap<String, Point> fixed = new HashMap<>();
        HashMap<String, List<Map.Entry<String, Point>>> relations = new HashMap<>();
        HashMap<String, List<Map.Entry<String, String>>> between = new HashMap<>();
        HashMap<String, List<Map.Entry<String, String>>> behind = new HashMap<>();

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
                between.computeIfAbsent(name, _ -> new ArrayList<>()).add(Map.entry(others[0], others[1]));
                behind.computeIfAbsent(others[0], _ -> new ArrayList<>()).add(Map.entry(others[1], name));
                behind.computeIfAbsent(others[1], _ -> new ArrayList<>()).add(Map.entry(others[0], name));
            } else if (line.contains("from")) {
                String[] parts = line.split(" is ");
                String name = parts[0];
                parts = parts[1].split(" from ");
                String[] coords = parts[0].split(",");
                Point offset = new Point(Integer.parseInt(coords[0]), Integer.parseInt(coords[1]));
                relations.computeIfAbsent(name, _ -> new ArrayList<>()).add(Map.entry(parts[1], offset));
                relations.computeIfAbsent(parts[1], _ -> new ArrayList<>()).add(Map.entry(name, new Point(-offset.x, -offset.y)));
            }
        }

        HashSet<String> blockedPoints = new HashSet<>();
        String toSearch = "X";
        blockedPoints.add(toSearch);
        Point xPos = find(toSearch, fixed, relations, between, behind, blockedPoints);
        blockedPoints.remove(toSearch);
        if (xPos == null) {
            System.out.println("Point not found");
        } else {
            System.out.println("X at " + xPos.x + "," + xPos.y);
        }
    }

    private static Point find(String toSearch, HashMap<String, Point> fixed, HashMap<String, List<Map.Entry<String, Point>>> relations, HashMap<String, List<Map.Entry<String, String>>> between, HashMap<String, List<Map.Entry<String, String>>> behind, HashSet<String> blockedPoints) {
        if (fixed.containsKey(toSearch)) {
            return fixed.get(toSearch);
        }

        if (relations.containsKey(toSearch)) {
            var relation = relations.get(toSearch);
            for (var current : relation) {
                String relative1 = current.getKey();
                if (blockedPoints.contains(relative1)) {
                    continue;
                }
                blockedPoints.add(relative1);
                Point relative = find(relative1, fixed, relations, between, behind, blockedPoints);
                blockedPoints.remove(relative1);
                if (relative != null) {
                    Point pos = new Point(relative.x + current.getValue().x, relative.y + current.getValue().y);
                    fixed.put(toSearch, pos);
                    return pos;
                }
            }
        }

        if (between.containsKey(toSearch)) {
            var relation = between.get(toSearch);
            for (var current : relation) {
                String relative1Name = current.getKey();
                String relative2Name = current.getValue();
                if (blockedPoints.contains(relative1Name) ||  blockedPoints.contains(relative2Name)) {
                    continue;
                }
                blockedPoints.add(relative1Name);
                Point relative1 = find(relative1Name, fixed, relations, between, behind, blockedPoints);
                blockedPoints.remove(relative1Name);
                blockedPoints.add(relative2Name);
                Point relative2 = find(relative2Name, fixed, relations, between, behind, blockedPoints);
                blockedPoints.remove(relative2Name);
                if (relative1 != null && relative2 != null) {
                    Point pos = new Point((relative1.x + relative2.x) / 2, (relative1.y + relative2.y) / 2);
                    fixed.put(toSearch, pos);
                    return pos;
                }
            }
        }

        if (behind.containsKey(toSearch)) {
            var relation = behind.get(toSearch);
            for (var current : relation) {
                String relative1Name = current.getKey();
                String relative2Name = current.getValue();
                if (blockedPoints.contains(relative1Name) ||  blockedPoints.contains(relative2Name)) {
                    continue;
                }
                blockedPoints.add(relative1Name);
                Point relative1 = find(relative1Name, fixed, relations, between, behind, blockedPoints);
                blockedPoints.remove(relative1Name);
                blockedPoints.add(relative2Name);
                Point relative2 = find(relative2Name, fixed, relations, between, behind, blockedPoints);
                blockedPoints.remove(relative2Name);
                if (relative1 != null && relative2 != null) {
                    Point pos = new Point((relative2.x - relative1.x) + relative2.x, (relative2.y - relative1.y) + relative2.y);
                    fixed.put(toSearch, pos);
                    return pos;
                }
            }
        }

        return null;
    }
}
