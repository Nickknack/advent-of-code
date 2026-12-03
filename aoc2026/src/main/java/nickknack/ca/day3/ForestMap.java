package nickknack.ca.day3;

import java.util.List;
import java.util.Map;

public record ForestMap(String[][] map, Map<Integer, List<Integer>> rowTreesLookup) {
}