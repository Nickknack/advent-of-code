package nickknack.ca.common;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileReader {
    public static List<String> readFile(int day, boolean test) {
        return read(day, test, null);
    }

    public static List<String> readFileByDelimeter(int day, boolean test, String delimiter) {
        return read(day, test, delimiter);
    }

    private static List<String> read(int day, boolean test, String delimiter) {
        List<String> lines = new ArrayList<>();
        String filepathBase = test ? "test" : "actual";
        String filepath = "%s/day%s.txt".formatted(filepathBase, day);
        try (
                Scanner scanner = new Scanner(Thread.currentThread().getContextClassLoader().getResourceAsStream(filepath))) {

            if (delimiter != null) {
                scanner.useDelimiter(delimiter);
            }

            while (scanner.hasNext()) {
                if (delimiter != null) {
                    lines.add(scanner.next());
                } else {
                    lines.add(scanner.nextLine());
                }
            }
        }

        return lines;
    }
}