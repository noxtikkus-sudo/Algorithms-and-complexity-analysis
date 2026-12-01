import task1.MinDistanceTest;
import task2.SortedArrayTest;
import task3.SelectionSortTest;
import task4.InsertionSortTest;

// запускает все тесты сразу
public class RunAllTests {

    public static void main(String[] args) {
        System.out.println("=== Задание 1 ===");
        MinDistanceTest.main(args);

        System.out.println("=== Задание 2 ===");
        SortedArrayTest.main(args);

        System.out.println("=== Задание 3 ===");
        SelectionSortTest.main(args);

        System.out.println("=== Задание 4 ===");
        InsertionSortTest.main(args);
    }
}
