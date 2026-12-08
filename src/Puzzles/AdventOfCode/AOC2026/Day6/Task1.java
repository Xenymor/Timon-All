package Puzzles.AdventOfCode.AOC2026.Day6;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Task1 {
    static void main() throws IOException {
        List<String> pointStrings = Files.readAllLines(Path.of("src/Puzzles/AdventOfCode/AOC2026/Day6/input.txt"));

        HashMap<Integer, Set<Integer>> adjacencyMatrix = new HashMap<>();

        for (String pointString : pointStrings) {
            String[] parts = pointString.split("-");
            int id = Integer.parseInt(parts[0]);
            String[] neighbours = parts[1].split(",");
            Set<Integer> neighbourSet = adjacencyMatrix.computeIfAbsent(id, _ -> new HashSet<>());
            for (String neighbour : neighbours) {
                int neighbourId = Integer.parseInt(neighbour);
                neighbourSet.add(neighbourId);
                adjacencyMatrix.computeIfAbsent(neighbourId, _ -> new HashSet<>()).add(id);
            }
        }

        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> visited = new HashSet<>();
        Integer first = adjacencyMatrix.keySet().stream().findFirst().get();
        queue.add(first);
        visited.add(first);

        int firstCorner = -1;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int i : adjacencyMatrix.get(curr)) {
                if (!visited.contains(i)) {
                    visited.add(i);
                    queue.add(i);
                    firstCorner = i;
                }
            }
        }

        visited.clear();
        queue.add(firstCorner);
        visited.add(firstCorner);

        int secondCorner = -1;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int i : adjacencyMatrix.get(curr)) {
                if (!visited.contains(i)) {
                    visited.add(i);
                    queue.add(i);
                    secondCorner = i;
                }
            }
        }

        visited.clear();
        queue.add(firstCorner);
        visited.add(firstCorner);
        queue.add(secondCorner);
        visited.add(secondCorner);

        int thirdCorner = -1;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int i : adjacencyMatrix.get(curr)) {
                if (!visited.contains(i)) {
                    visited.add(i);
                    queue.add(i);
                    thirdCorner = i;
                }
            }
        }

        visited.clear();
        queue.add(firstCorner);
        visited.add(firstCorner);
        queue.add(secondCorner);
        visited.add(secondCorner);
        queue.add(thirdCorner);
        visited.add(thirdCorner);

        int fourthCorner = -1;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int i : adjacencyMatrix.get(curr)) {
                if (!visited.contains(i)) {
                    visited.add(i);
                    queue.add(i);
                    fourthCorner = i;
                }
            }
        }

        visited.clear();
        queue.add(firstCorner);
        visited.add(firstCorner);
        queue.add(secondCorner);
        visited.add(secondCorner);
        queue.add(thirdCorner);
        visited.add(thirdCorner);
        queue.add(fourthCorner);
        visited.add(fourthCorner);

        int middle = -1;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int i : adjacencyMatrix.get(curr)) {
                if (!visited.contains(i)) {
                    visited.add(i);
                    queue.add(i);
                    middle = i;
                }
            }
        }

        System.out.println(middle);
    }
}
