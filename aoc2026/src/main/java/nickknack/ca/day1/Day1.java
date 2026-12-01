package nickknack.ca.day1;

import nickknack.ca.common.FileReader;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class Day1 {
    static void main() {
        CompletableFuture<Void> part1Test = CompletableFuture.supplyAsync(() -> part1(true))
                .thenAccept(result -> System.out.println("Day 1 Part 1 [TEST]: %s".formatted(result)));

        CompletableFuture<Void> part1 = CompletableFuture.supplyAsync(() -> part1(false))
                .thenAccept(result -> System.out.println("Day 1 Part 1: %s".formatted(result)));

        CompletableFuture<Void> part2Test = CompletableFuture.supplyAsync(() -> part2(true))
                .thenAccept(result -> System.out.println("Day 1 Part 2 [TEST]: %s".formatted(result)));

        CompletableFuture<Void> part2 = CompletableFuture.supplyAsync(() -> part2(false))
                .thenAccept(result -> System.out.println("Day 1 Part 2: %s".formatted(result)));

        CompletableFuture.allOf(part1Test, part1, part2Test, part2).join();
    }

    private static Long part1(boolean test) {
        List<String> ids = FileReader.readFile(1, test);
        Map<Long, Long> idFrequencies = getIdFrequencies(ids);
        return idTotals(idFrequencies, 3, true);
    }

    private static Long part2(boolean test) {
        List<String> ids = FileReader.readFile(1, test);
        Map<Long, Long> idFrequencies = getIdFrequencies(ids);
        return idTotals(idFrequencies, 3, false);
    }

    private static Long idTotals(Map<Long, Long> idFrequencies, int limit, boolean descending) {
        Comparator<Map.Entry<Long, Long>> sortOrder = descending ? Map.Entry.comparingByValue(Comparator.reverseOrder())
                : Map.Entry.comparingByValue(Comparator.naturalOrder());

        return idFrequencies.entrySet().stream()
                .sorted(sortOrder)
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

    private static Map<Long, Long> getIdFrequencies(List<String> ids) {
        return ids.stream()
                .collect(Collectors.toMap(id -> Long.valueOf(id), _ -> 1L, Long::sum));
    }
}