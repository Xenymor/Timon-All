package Puzzles.AdventOfCode.AOC2026.Day5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.IntUnaryOperator;

public class Task1 {
    static void main() throws IOException {
        String input = Files.readAllLines(Path.of("src/Puzzles/AdventOfCode/AOC2026/Day5/input.txt")).getFirst();
        String[] ops = input.split(" ");

        List<Operation> operations = new ArrayList<>();
        for (String op : ops) {
            if (op.matches("\\[[0-9]]")) {
                int digit = Integer.parseInt(op.substring(1, 2));
                operations.add(new Operation(a -> a * 10 + digit));
            } else if (op.matches("\\[\\*[0-9]]")) {
                int digit = Integer.parseInt(op.substring(2, 3));
                operations.add(new Operation(a -> a * digit));
            } else if (op.matches("\\[/[0-9]]")) {
                int digit = Integer.parseInt(op.substring(2, 3));
                operations.add(new Operation(a -> a / digit));
            } else if (op.matches("\\[[0-9]->[0-9]]")) {
                int digit1 = Integer.parseInt(op.substring(1, 2));
                int digit2 = Integer.parseInt(op.substring(4, 5));
                operations.add(new Operation(a -> Integer.parseInt(Integer.toString(a).replaceAll(Integer.toString(digit1), Integer.toString(digit2)))));
            } else if (op.matches("\\[oct]")) {
                operations.add(new Operation(a -> Integer.parseInt(Integer.toOctalString(a))));
            } else if (op.matches("\\[bksp]")) {
                operations.add(new Operation(a -> a / 10));
            } else {
                System.out.println(op + " is not a valid operation");
            }
        }
        HashSet<Integer> results = new HashSet<>();
        Queue<Map.Entry<Integer, Integer>> queue = new ArrayDeque<>();
        queue.add(Map.entry(0, 0));
        results.add(0);

        while (!queue.isEmpty()) {
            var entry = queue.poll();
            int number = entry.getKey();
            int stepCount = entry.getValue();

            for (Operation op : operations) {
                int newValue = op.apply(number);
                if (newValue < 10_000 && !results.contains(newValue)) {
                    results.add(newValue);
                    queue.add(Map.entry(newValue, stepCount + 1));
                }
            }
        }

        System.out.println(results.stream().mapToInt(Integer::intValue).sum());
    }

    private record Operation(IntUnaryOperator method) {

        public int apply(int input) {
            return method.applyAsInt(input);
        }
    }
}
