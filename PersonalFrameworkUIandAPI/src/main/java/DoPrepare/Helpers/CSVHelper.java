package DoPrepare.Helpers;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * CSVHelper: Utility class to read/write CSV data for data-driven testing.
 *
 * Features:
 * - Read CSV as List<Map<String, String>> using the header row as keys.
 * - Read CSV as List<String[]> if you want raw arrays.
 * - Write full CSV (overwrite) or append a row.
 *
 * CSV parsing supports:
 * - Comma delimiter (,)
 * - Quoted fields: "a,b"
 * - Escaped quotes inside fields: "Nguyen ""A"""
 *
 * Notes:
 * - Empty lines and lines starting with '#' are ignored (treated as comments).
 */
public class CSVHelper {

    private CSVHelper() {
        // Utility class
    }

    public static List<Map<String, String>> readAsMaps(Path csvPath) throws IOException {
        List<String> lines = readAllNonEmptyLines(csvPath);

        if (lines.isEmpty()) {
            return Collections.emptyList();
        }

        List<String> header = parseCsvLine(lines.get(0));
        if (header.isEmpty()) {
            throw new IllegalArgumentException("CSV header is empty: " + csvPath);
        }

        List<Map<String, String>> rows = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            List<String> values = parseCsvLine(lines.get(i));
            Map<String, String> row = new LinkedHashMap<>();

            for (int c = 0; c < header.size(); c++) {
                String key = header.get(c);
                String value = c < values.size() ? values.get(c) : "";
                row.put(key, value);
            }
            rows.add(row);
        }
        return rows;
    }

    public static List<String[]> readAsArrays(Path csvPath) throws IOException {
        List<String> lines = readAllNonEmptyLines(csvPath);
        List<String[]> rows = new ArrayList<>();
        for (String line : lines) {
            List<String> parsed = parseCsvLine(line);
            rows.add(parsed.toArray(new String[0]));
        }
        return rows;
    }

    public static void writeAll(Path csvPath, List<String> header, List<List<String>> dataRows) throws IOException {
        ensureParentDir(csvPath);

        try (BufferedWriter writer = Files.newBufferedWriter(
                csvPath,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
        )) {
            writer.write(toCsvLine(header));
            writer.newLine();

            for (List<String> row : dataRows) {
                writer.write(toCsvLine(row));
                writer.newLine();
            }
        }
    }

    public static void appendRow(Path csvPath, List<String> row) throws IOException {
        ensureParentDir(csvPath);

        try (BufferedWriter writer = Files.newBufferedWriter(
                csvPath,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        )) {
            writer.write(toCsvLine(row));
            writer.newLine();
        }
    }

    // -------------------- Internal helpers --------------------

    private static List<String> readAllNonEmptyLines(Path csvPath) throws IOException {
        if (!Files.exists(csvPath)) {
            throw new NoSuchFileException("CSV file not found: " + csvPath);
        }

        List<String> raw = Files.readAllLines(csvPath, StandardCharsets.UTF_8);
        List<String> lines = new ArrayList<>();
        for (String s : raw) {
            if (s == null) continue;
            String trimmed = s.trim();
            if (trimmed.isEmpty()) continue;
            if (trimmed.startsWith("#")) continue; // comment line
            lines.add(s);
        }
        return lines;
    }

    /**
     * Parses a single CSV line:
     * - Normal: a,b,c
     * - Quoted: "a,b",c
     * - Escaped quotes: "Nguyen ""A"""
     */
    public static List<String> parseCsvLine(String line) {
        List<String> out = new ArrayList<>();
        if (line == null) return out;

        StringBuilder sb = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '"') {
                // If inside quotes and next is also a quote => escaped quote ("")
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    sb.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (ch == ',' && !inQuotes) {
                out.add(sb.toString());
                sb.setLength(0);
            } else {
                sb.append(ch);
            }
        }

        out.add(sb.toString());
        return out;
    }

    public static String toCsvLine(List<String> fields) {
        List<String> escaped = new ArrayList<>(fields.size());
        for (String f : fields) {
            escaped.add(escapeCsvField(f));
        }
        return String.join(",", escaped);
    }

    private static String escapeCsvField(String value) {
        if (value == null) value = "";
        boolean mustQuote = value.contains(",") || value.contains("\"") || value.contains("\n") || value.contains("\r");
        String v = value.replace("\"", "\"\"");
        return mustQuote ? "\"" + v + "\"" : v;
    }

    private static void ensureParentDir(Path path) throws IOException {
        Path parent = path.getParent();
        if (parent != null && !Files.exists(parent)) {
            Files.createDirectories(parent);
        }
    }
}
