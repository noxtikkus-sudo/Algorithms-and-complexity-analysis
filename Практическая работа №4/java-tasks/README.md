# Задания по поиску и сортировке

## Структура

- `src/task1` — минимальное расстояние до элемента массива (`MinDistance`)
- `src/task2` — каталог цен (`SortedArray` и `PriceCatalog` с `main`)
- `src/task3` — сортировка выбором (`SelectionSort`)
- `src/task4` — сортировка вставками (`InsertionSort`)
- `src/RunAllTests.java` — запуск всех тестов

В каждой папке рядом с решением лежит его тест.

## Запуск из командной строки

Команды выполняются из папки `java-tasks`.

Компиляция:

    javac -encoding UTF-8 -d out src/*.java src/task1/*.java src/task2/*.java src/task3/*.java src/task4/*.java

Все тесты:

    java -cp out RunAllTests

Отдельная программа (после запуска введите входные данные):

    java -cp out task1.MinDistance
    java -cp out task2.PriceCatalog
    java -cp out task3.SelectionSort
    java -cp out task4.InsertionSort
