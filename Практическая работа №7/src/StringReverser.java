/** Разворот строки с помощью собственного стека символов. */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class StringReverser {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String text = reader.readLine();
        if (text == null) {
            text = "";
        }
        System.out.println(reverse(text));
    }

    public static String reverse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Строка не должна быть null");
        }

        char[] stack = new char[text.length()];
        int top = 0;

        // Кладём все символы строки в стек.
        for (int i = 0; i < text.length(); i++) {
            stack[top] = text.charAt(i);
            top++;
        }

        // Забираем символы из стека: последний добавленный выйдет первым.
        StringBuilder result = new StringBuilder();
        while (top > 0) {
            top--;
            result.append(stack[top]);
        }

        return result.toString();
    }
}
