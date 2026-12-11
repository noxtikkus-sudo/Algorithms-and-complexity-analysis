import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

/** Читает команды для дека и выводит результаты операций. */
public class DequeCli {
    public static void main(String[] args) throws IOException {
        run(new BufferedReader(new InputStreamReader(System.in)), System.out);
    }

    public static void run(BufferedReader input, PrintStream output) throws IOException {
        CircularDeque deque = new CircularDeque(1000);
        String line;

        while ((line = input.readLine()) != null) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            String[] parts = trimmed.split("\\s+");
            String command = parts[0].toUpperCase();

            if (command.equals("EXIT")) {
                if (parts.length == 1) {
                    break;
                }
                output.println("ERROR");
                continue;
            }

            try {
                switch (command) {
                    case "ADD_FIRST":
                        checkArgumentCount(parts, 2);
                        deque.addFirst(Integer.parseInt(parts[1]));
                        break;
                    case "ADD_LAST":
                        checkArgumentCount(parts, 2);
                        deque.addLast(Integer.parseInt(parts[1]));
                        break;
                    case "REMOVE_FIRST":
                        checkArgumentCount(parts, 1);
                        output.println(deque.removeFirst());
                        break;
                    case "REMOVE_LAST":
                        checkArgumentCount(parts, 1);
                        output.println(deque.removeLast());
                        break;
                    case "FIRST":
                        checkArgumentCount(parts, 1);
                        output.println(deque.getFirst());
                        break;
                    case "LAST":
                        checkArgumentCount(parts, 1);
                        output.println(deque.getLast());
                        break;
                    case "GET":
                        checkArgumentCount(parts, 2);
                        output.println(deque.get(Integer.parseInt(parts[1])));
                        break;
                    case "SIZE":
                        checkArgumentCount(parts, 1);
                        output.println(deque.size());
                        break;
                    case "EMPTY":
                        checkArgumentCount(parts, 1);
                        output.println(deque.isEmpty() ? "YES" : "NO");
                        break;
                    default:
                        output.println("ERROR");
                }
            } catch (IllegalStateException | IndexOutOfBoundsException | IllegalArgumentException exception) {
                output.println("ERROR");
            }
        }
    }

    private static void checkArgumentCount(String[] parts, int expected) {
        if (parts.length != expected) {
            throw new IllegalArgumentException("Неверное количество аргументов");
        }
    }
}
