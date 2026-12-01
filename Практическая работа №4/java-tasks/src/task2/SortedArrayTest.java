package task2;

public class SortedArrayTest {

    static void check(String name, String actual, String expected) {
        if (actual.equals(expected)) {
            System.out.println("OK: " + name);
        } else {
            System.out.println("ОШИБКА: " + name + ", ожидалось " + expected + ", получено " + actual);
        }
    }

    public static void main(String[] args) {
        SortedArray array = new SortedArray();
        array.add(20);
        array.add(10);
        array.add(35);
        array.add(20);
        array.add(50);
        check("начальный массив", array.toString(), "10 20 20 35 50");

        array.add(15);
        check("ADD", array.toString(), "10 15 20 20 35 50");
        check("CONTAINS есть", "" + array.contains(35), "true");
        check("CONTAINS нет", "" + array.contains(99), "false");
        check("COUNT_RANGE", "" + array.countRange(15, 35), "4");

        array.remove(20);
        check("REMOVE одно вхождение", array.toString(), "10 15 20 35 50");

        array.remove(99);
        check("REMOVE несуществующего", array.toString(), "10 15 20 35 50");
    }
}
