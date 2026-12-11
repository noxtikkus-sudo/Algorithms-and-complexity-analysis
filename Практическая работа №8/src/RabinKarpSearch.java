import java.util.Scanner;

/** Поиск подстроки алгоритмом Рабина — Карпа. */
public class RabinKarpSearch {
    private static final long BASE = 31;
    private static final long MOD = 1_000_000_007L;

    // Проверяет, встречается ли pattern в text.
    public static boolean contains(String text, String pattern) {
        if (pattern.length() == 0) {
            return true;
        }
        if (pattern.length() > text.length()) {
            return false;
        }

        int patternLength = pattern.length();
        long patternHash = 0;
        long windowHash = 0;
        long highestPower = 1;

        // Считаем степень основания для самого левого символа окна.
        for (int i = 1; i < patternLength; i++) {
            highestPower = (highestPower * BASE) % MOD;
        }

        // Считаем хеш образца и первого окна текста.
        for (int i = 0; i < patternLength; i++) {
            patternHash = (patternHash * BASE + charCode(pattern.charAt(i))) % MOD;
            windowHash = (windowHash * BASE + charCode(text.charAt(i))) % MOD;
        }

        for (int start = 0; start <= text.length() - patternLength; start++) {
            // При совпадении хешей обязательно сравниваем сами символы.
            if (patternHash == windowHash && sameCharacters(text, pattern, start)) {
                return true;
            }

            // Перемещаем окно на один символ вправо.
            if (start < text.length() - patternLength) {
                long oldCode = charCode(text.charAt(start));
                long newCode = charCode(text.charAt(start + patternLength));

                windowHash = (windowHash - oldCode * highestPower % MOD + MOD) % MOD;
                windowHash = (windowHash * BASE + newCode) % MOD;
            }
        }

        return false;
    }

    // Для латинских букв a=1, b=2, ..., z=26.
    private static int charCode(char symbol) {
        if (symbol < 'a' || symbol > 'z') {
            throw new IllegalArgumentException("Разрешены только строчные латинские буквы");
        }
        return symbol - 'a' + 1;
    }

    // Проверяет символы, чтобы исключить ошибку из-за совпадения хешей.
    private static boolean sameCharacters(String text, String pattern, int start) {
        for (int i = 0; i < pattern.length(); i++) {
            if (text.charAt(start + i) != pattern.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        String pattern = scanner.nextLine();

        System.out.println(contains(text, pattern) ? "YES" : "NO");
    }
}
