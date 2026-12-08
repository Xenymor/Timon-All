package Puzzles.AdventOfCode.AOC2026.Day4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Task2 {
    static void main() throws IOException {
        List<String> barcodes = Files.readAllLines(Path.of("src/Puzzles/AdventOfCode/AOC2026/Day4/input.txt"));

        StringBuilder barcodeBuilder = new StringBuilder();
        for (String s : barcodes) {
            barcodeBuilder.append(s);
        }

        String barcode = barcodeBuilder.toString();

        long opCount = 0;
        for (int i = 1; i <= barcode.length(); i++) {
            String currCode = barcode.substring(0, i);

            if (testCode(barcode, currCode)) {
                opCount += currCode.length();
                break;
            }
        }

        System.out.println(opCount);
    }

    private static boolean testCode(String barcode, String currCode) {
        int currCodeIndex = 0;
        for (int i = 0; i < barcode.length(); i++) {
            char bC = barcode.charAt(i);
            char cC = currCode.charAt(currCodeIndex);

            if (bC == '?' || cC == bC) {
                currCodeIndex++;
            } else if (cC == '?') {
                currCode = currCode.substring(0, currCodeIndex) + bC + (i == barcode.length() - 1 ? "" : currCode.substring(currCodeIndex + 1));
                currCodeIndex++;
            } else {
                return false;
            }

            currCodeIndex %= currCode.length();
        }

        return true;
    }
}
