import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

/** Командный интерфейс для работы с StringHashTable. */
public class StringHashTableCli {
    public static void main(String[] args) throws IOException {
        run(new BufferedReader(new InputStreamReader(System.in)), System.out);
    }

    public static void run(BufferedReader input, PrintStream output) throws IOException {
        StringHashTable table = new StringHashTable();
        String firstLine = input.readLine();
        if (firstLine == null) {
            return;
        }

        int commandCount;
        try {
            commandCount = Integer.parseInt(firstLine.trim());
            if (commandCount < 0) {
                output.println("ERROR");
                return;
            }
        } catch (NumberFormatException exception) {
            output.println("ERROR");
            return;
        }

        for (int i = 0; i < commandCount; i++) {
            String line = input.readLine();
            if (line == null) {
                output.println("ERROR");
                break;
            }

            String trimmed = line.trim();
            if (trimmed.isEmpty()) {
                output.println("ERROR");
                continue;
            }

            String[] parts = trimmed.split("\\s+");
            String command = parts[0];

            try {
                switch (command) {
                    case "PUT":
                        checkCount(parts, 3);
                        table.put(parts[1], parts[2]);
                        output.println("OK");
                        break;
                    case "GET":
                        checkCount(parts, 2);
                        String value = table.get(parts[1]);
                        output.println(value == null ? "NOT FOUND" : value);
                        break;
                    case "REMOVE":
                        checkCount(parts, 2);
                        output.println(table.remove(parts[1]) ? "OK" : "NOT FOUND");
                        break;
                    case "HAS":
                        checkCount(parts, 2);
                        output.println(table.containsKey(parts[1]) ? "YES" : "NO");
                        break;
                    case "SIZE":
                        checkCount(parts, 1);
                        output.println(table.size());
                        break;
                    default:
                        output.println("ERROR");
                }
            } catch (IllegalArgumentException exception) {
                output.println("ERROR");
            }
        }
    }

    private static void checkCount(String[] parts, int expected) {
        if (parts.length != expected) {
            throw new IllegalArgumentException("Неверное количество аргументов");
        }
    }
}
