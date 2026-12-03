import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Intervals {

    public static int[][] merge(int[][] intervals) {
        ArrayList<int[]> result = new ArrayList<>();

        if (intervals.length == 0) {
            return new int[0][];
        }

        // сортируем по началу интервала
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int start = intervals[0][0];
        int end = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= end) {
                // пересекаются: при необходимости сдвигаем конец
                if (intervals[i][1] > end) {
                    end = intervals[i][1];
                }
            } else {
                // не пересекаются: сохраняем старый и начинаем новый
                result.add(new int[]{start, end});
                start = intervals[i][0];
                end = intervals[i][1];
            }
        }

        // добавляем последний интервал
        result.add(new int[]{start, end});

        return result.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[][] intervals = new int[n][2];

        for (int i = 0; i < n; i++) {
            intervals[i][0] = scanner.nextInt();
            intervals[i][1] = scanner.nextInt();
        }

        int[][] result = merge(intervals);

        System.out.println(result.length);
        for (int[] interval : result) {
            System.out.println(interval[0] + " " + interval[1]);
        }
    }
}
