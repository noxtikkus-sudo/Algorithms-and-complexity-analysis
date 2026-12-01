package task1;

public class MinDistanceTest {

    static void check(String name, long actual, long expected) {
        if (actual == expected) {
            System.out.println("OK: " + name);
        } else {
            System.out.println("ОШИБКА: " + name + ", ожидалось " + expected + ", получено " + actual);
        }
    }

    public static void main(String[] args) {
        long[] a = {10, 20, 35, 50};

        check("пример из условия", MinDistance.minDistance(a, 32), 3);
        check("число есть в массиве", MinDistance.minDistance(a, 20), 0);
        check("меньше всех", MinDistance.minDistance(a, 1), 9);
        check("больше всех", MinDistance.minDistance(a, 60), 10);
    }
}
