package Puzzles.AdventOfCode.AOC2026.Day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task2 {
    static void main() throws IOException {
        List<String> lines = Files.readAllLines(Path.of("src/Puzzles/AdventOfCode/AOC2026/Day1/input.txt"));

        HashMap<Integer, Integer> counts =  new HashMap<>();

        for (String line : lines) {
            int id =  Integer.parseInt(line);
            counts.put(id, counts.getOrDefault(id, 0) + 1);
        }

        var entries = counts.entrySet().stream().sorted((a,b) -> Integer.compare(b.getValue(), a.getValue())).map(Map.Entry::getKey).toList();
        int entryCount = entries.size();
        System.out.println(entries.getLast() * entries.get(entryCount - 2) * entries.get(entryCount - 3));
    }
}
