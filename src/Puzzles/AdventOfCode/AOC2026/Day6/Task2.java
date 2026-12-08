package Puzzles.AdventOfCode.AOC2026.Day6;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Task2 {
    static void main() throws IOException {
        List<String> pointStrings = Files.readAllLines(Path.of("src/Puzzles/AdventOfCode/AOC2026/Day6/input.txt"));

        HashMap<Integer, Set<Integer>> adjacencyMatrix = createAdjacencyMatrix(pointStrings);

        int nodeCount = adjacencyMatrix.size();

        HashMap<Integer, Point> idToCoords = new HashMap<>();
        HashSet<Point> usedCoords = new HashSet<>();
        Queue<Integer> queue = new ArrayDeque<>();

        Queue<Integer> tempQueue = new ArrayDeque<>();
        Set<Integer> visited = new HashSet<>();


        int first = 1;
        visited.add(first);
        tempQueue.add(first);
        idToCoords.put(first, new Point(47, 30));
        usedCoords.add(idToCoords.get(first));

        int second = 2;
        visited.add(second);
        tempQueue.add(second);
        idToCoords.put(second, new Point(29, 59));
        usedCoords.add(idToCoords.get(second));

        int third = 3;
        visited.add(third);
        tempQueue.add(third);
        idToCoords.put(third, new Point(56, 35));
        usedCoords.add(idToCoords.get(third));


        while (!tempQueue.isEmpty()) {
            int curr = tempQueue.poll();
            for (int neighbour : adjacencyMatrix.get(curr)) {
                if (!visited.contains(neighbour)) {
                    visited.add(neighbour);
                    tempQueue.add(neighbour);
                    queue.add(neighbour);
                }
            }
        }

        boolean possible = createGrid(idToCoords, usedCoords, queue, adjacencyMatrix, nodeCount, 3);

        if (!possible) {
            System.out.println("Verschissen");
            return;
        }

        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        HashMap<Point, Integer> coordsToId = new HashMap<>();

        for (Map.Entry<Integer, Point> entry : idToCoords.entrySet()) {
            int id = entry.getKey();
            Point point = entry.getValue();

            minX = Math.min(minX, point.x);
            maxX = Math.max(maxX, point.x);
            minY = Math.min(minY, point.y);
            maxY = Math.max(maxY, point.y);
            coordsToId.put(point, id);
        }

        int middleX = (maxX - minX) / 2 + minX;
        int middleY = (maxY - minY) / 2 + minY;
        System.out.println("Middle at (" + middleX + "|" + middleY + ")");
        System.out.println("Middle ID: " + coordsToId.get(new Point(middleX, middleY)));
        System.out.println("ID 2026 at: " + idToCoords.get(2026).toString());
    }

    private static boolean createGrid(HashMap<Integer, Point> idToCoords, HashSet<Point> usedCoords, Queue<Integer> queue, HashMap<Integer, Set<Integer>> adjacencyMatrix, int nodeCount, int placedCount) {
        if (queue.isEmpty()) {
            return nodeCount == placedCount;
        }

        int node = queue.poll();

        List<Point> points = getCommonCoords(adjacencyMatrix.get(node), idToCoords);
        removeUsed(points, usedCoords);

        for (Point p : points) {
            idToCoords.put(node, p);
            usedCoords.add(p);

            boolean valid = createGrid(idToCoords, usedCoords, new ArrayDeque<>(queue), adjacencyMatrix, nodeCount, placedCount + 1);

            if (valid) {
                return true;
            } else {
                idToCoords.remove(node);
                usedCoords.remove(p);
            }
        }

        return false;
    }

    private static void removeUsed(List<Point> points, HashSet<Point> usedCoords) {
        for (int i = points.size() - 1; i >= 0; i--) {
            Point p = points.get(i);
            if (usedCoords.contains(p)) {
                points.remove(i);
            }
        }
    }

    private static List<Point> getCommonCoords(Set<Integer> neighbours, HashMap<Integer, Point> idToCoords) {
        List<Point> commonCoords = new ArrayList<>();
        boolean filled = false;

        for (Integer neighbour : neighbours) {
            if (idToCoords.containsKey(neighbour)) {
                List<Point> neigboursSquared = getNeighbours(idToCoords.get(neighbour));
                if (!filled) {
                    filled = true;
                    commonCoords.addAll(neigboursSquared);
                } else {
                    for (int i = commonCoords.size() - 1; i >= 0; i--) {
                        if (!neigboursSquared.contains(commonCoords.get(i))) {
                            commonCoords.remove(i);
                        }
                    }
                }
            }
        }

        return commonCoords;
    }

    private static List<Point> getNeighbours(Point point) {
        List<Point> neighbours = new ArrayList<>(4);
        neighbours.add(new Point(point.x - 1, point.y));
        neighbours.add(new Point(point.x + 1, point.y));
        neighbours.add(new Point(point.x, point.y - 1));
        neighbours.add(new Point(point.x, point.y + 1));
        return neighbours;
    }

    private static HashMap<Integer, Set<Integer>> createAdjacencyMatrix(List<String> pointStrings) {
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
        return adjacencyMatrix;
    }


    private static class Point {
        public int x;
        public int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public int hashCode() {
            return x + (y << 16);
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public String toString() {
            return "Point{" +
                    "x=" + x +
                    ", y=" + y +
                    '}';
        }
    }
}
