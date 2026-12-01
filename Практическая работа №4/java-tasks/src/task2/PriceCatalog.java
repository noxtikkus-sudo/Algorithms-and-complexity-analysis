package task2;

import java.util.Scanner;

// Задание 2: main только читает данные, вызывает методы и выводит результат
public class PriceCatalog {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();

        SortedArray array = new SortedArray();
        for (int i = 0; i < n; i++) {
            array.add(sc.nextInt());
        }

        for (int i = 0; i < q; i++) {
            String command = sc.next();

            if (command.equals("ADD")) {
                array.add(sc.nextInt());
            } else if (command.equals("CONTAINS")) {
                if (array.contains(sc.nextInt())) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            } else if (command.equals("REMOVE")) {
                array.remove(sc.nextInt());
            } else if (command.equals("COUNT_RANGE")) {
                int l = sc.nextInt();
                int r = sc.nextInt();
                System.out.println(array.countRange(l, r));
            } else if (command.equals("PRINT")) {
                System.out.println(array.toString());
            }
        }
    }
}
