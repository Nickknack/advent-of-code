package nickknack.ca.day3;

import nickknack.ca.common.FileReader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class Day3 {
    static void main() {
        CompletableFuture<Void> part1Test = CompletableFuture.supplyAsync(() -> part1(true))
                .thenAccept(result -> System.out.printf("Day 3 Part 1 [TEST]: %s%n", result));

        CompletableFuture<Void> part1 = CompletableFuture.supplyAsync(() -> part1(false))
                .thenAccept(result -> System.out.printf("Day 3 Part 1: %s%n", result));

        CompletableFuture.allOf(part1Test, part1).join();
    }

    private static Long part1(boolean test) {
        ForestMap map = getForestMap(FileReader.readFile(3, test));

        return map.rowTreesLookup().entrySet().stream()
                .map(entry -> getSquaresForRow(entry.getKey(), entry.getValue(), map.map()))
                .reduce(0L, Long::sum);
    }

    private static Long getSquaresForRow(int row, List<Integer> treesInRow, String[][] map) {
        long result = 0L;
        for (int i = 0; i < treesInRow.size() - 1; i++) {
            result += squaresForTreeInRow(row, treesInRow.get(i), treesInRow.subList(i + 1, treesInRow.size()), map);
        }

        return result;
    }

    private static Long squaresForTreeInRow(int row, int treeColumn, List<Integer> columnsToCheck, String[][] map) {
        return columnsToCheck.stream()
                .filter(column -> squareBetweenTrees(row, treeColumn, column, map))
                .count();
    }

    private static boolean squareBetweenTrees(int row, int column1, int column2, String[][] map) {
        int distance = row + column2 - column1;
        return distance < map.length && map[distance][column1].equals("#") && map[distance][column2].equals("#");
    }

    private static ForestMap getForestMap(List<String> lines) {
        Map<Integer, List<Integer>> rowTreesLookup = new HashMap<>();
        String[][] map = new String[lines.size()][];

        for (int currentRow = 0; currentRow < lines.size(); currentRow++) {
            String[] nodes = lines.get(currentRow).split("");
            map[currentRow] = new String[nodes.length];

            for (int currentColumn = 0; currentColumn < nodes.length; currentColumn++) {
                map[currentRow][currentColumn] = nodes[currentColumn];
                if (nodes[currentColumn].equals("#")) {
                    rowTreesLookup.computeIfAbsent(currentRow, _ -> new ArrayList<>()).add(currentColumn);
                }
            }
        }

        return new ForestMap(map, rowTreesLookup);
    }
}