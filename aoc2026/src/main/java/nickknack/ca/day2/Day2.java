package nickknack.ca.day2;

import nickknack.ca.common.FileReader;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class Day2 {
    private static final Map<String, Integer> DISTANCE_LOOKUP = Map.of(
            "r", 0,
            "o", 1,
            "y", 2,
            "g", 3,
            "b", 4,
            "v", 5
    );

    private static final String[] COLOUR_ORDER = {"r", "o", "y", "g", "b", "v"};

    static void main() {
        CompletableFuture<Void> part1Test = CompletableFuture.supplyAsync(() -> part1(true))
                .thenAccept(result -> System.out.println("Day 2 Part 1 [TEST]: %s".formatted(result)));

        CompletableFuture<Void> part1 = CompletableFuture.supplyAsync(() -> part1(false))
                .thenAccept(result -> System.out.println("Day 2 Part 1: %s".formatted(result)));

        CompletableFuture<Void> part2Test = CompletableFuture.supplyAsync(() -> part2(true))
                .thenAccept(result -> System.out.println("Day 2 Part 2 [TEST]: %s".formatted(result)));

        CompletableFuture<Void> part2 = CompletableFuture.supplyAsync(() -> part2(false))
                .thenAccept(result -> System.out.println("Day 2 Part 2: %s".formatted(result)));

        CompletableFuture.allOf(part1Test, part1, part2Test, part2).join();
    }

    private static Long part1(boolean test) {
        String[] commands = getProgram(test);

        return getTotalDistance("r", commands);
    }

    private static Long part2(boolean test) {
        String startingWaypoint = "r";

        String[] commands = reorganizeProgramForLongestPath(startingWaypoint, getProgram(test));

        return getTotalDistance(startingWaypoint, commands);
    }

    private static Long getTotalDistance(String startingWaypoint, String[] program) {
        Long currentDistance = 0L;
        String currentWaypoint = startingWaypoint;

        for (String nextWaypoint : program) {
            currentDistance += getDistanceToNextWaypoint(currentWaypoint, nextWaypoint);
            currentWaypoint = nextWaypoint;
        }

        return currentDistance;
    }

    private static String[] reorganizeProgramForLongestPath(String startingWaypoint, String[] program) {
        String currentWaypoint = startingWaypoint;
        Map<String, Long> commandsLeft = getProgramCommandFrequency(program);

        String[] reorganizedProgram = new String[program.length];

        for (int i = 0; i < program.length; i++) {
            reorganizedProgram[i] = getNextAvailableLongestWaypoint(currentWaypoint, commandsLeft);
        }

        return reorganizedProgram;
    }

    private static String getNextAvailableLongestWaypoint(String currentWaypoint, Map<String, Long> commandsLeft) {
        Optional<String> nextWaypoint = Optional.empty();
        String nextLongestWaypoint = currentWaypoint;

        while (nextWaypoint.isEmpty()) {
            if (commandsLeft.containsKey(nextLongestWaypoint) && commandsLeft.get(nextLongestWaypoint) > 0) {
                commandsLeft.put(nextLongestWaypoint, commandsLeft.get(nextLongestWaypoint) - 1);
                return nextLongestWaypoint;
            }
            nextLongestWaypoint = COLOUR_ORDER[(DISTANCE_LOOKUP.get(nextLongestWaypoint) + 5) % 6];
        }

        throw new RuntimeException("Unable to find an available waypoint");
    }

    private static Long getDistanceToNextWaypoint(String currentWaypoint, String nextWaypoint) {
        if (currentWaypoint.equals(nextWaypoint)) {
            return 6L;
        }

        Integer nextWaypointDistance = DISTANCE_LOOKUP.get(nextWaypoint);
        Integer currentWaypointDistance = DISTANCE_LOOKUP.get(currentWaypoint);

        if (nextWaypointDistance > currentWaypointDistance) {
            return Long.valueOf(nextWaypointDistance - currentWaypointDistance);
        }

        return 6L - (currentWaypointDistance - nextWaypointDistance);
    }

    private static Map<String, Long> getProgramCommandFrequency(String[] commands) {
        return Arrays.stream(commands)
                .collect(Collectors.toMap(command -> command, _ -> 1L, Long::sum));
    }

    private static String[] getProgram(boolean test) {
        List<String> lines = FileReader.readFile(2, test);
        return lines.get(0).split("");
    }
}