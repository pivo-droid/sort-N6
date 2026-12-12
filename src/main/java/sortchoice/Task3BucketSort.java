package sortchoice;

import java.util.ArrayList;
import java.util.List;

// задача 3: вероятности от 0 до 1, корзинная сортировка
// отрезок от 0 до 1 делим на n равных частей (корзин), раскладываем числа по корзинам и сортируем каждую корзину отдельно
// если числа разбросаны равномерно, в каждой корзине их по одному-два
// сложность в среднем O(n), в худшем случае O(n^2), если все числа попали в одну корзину
// дополнительная память O(n) на корзины
public class Task3BucketSort {

    // сортирует массив вероятностей по возрастанию прямо в нём
    public static void sort(double[] values) {
        int n = values.length;
        if (n == 0) {
            return;
        }

        // создаём n пустых корзин
        List<List<Double>> buckets = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            buckets.add(new ArrayList<>());
        }

        // кладём каждое число в свою корзину, номер корзины получаем умножением на n
        for (double value : values) {
            int index = (int) (value * n);
            // число 1.0 даст номер n, а такой корзины нет, кладём в последнюю
            if (index == n) {
                index = n - 1;
            }
            buckets.get(index).add(value);
        }

        // сортируем каждую корзину и переписываем числа обратно в массив
        int position = 0;
        for (List<Double> bucket : buckets) {
            insertionSort(bucket);
            for (double value : bucket) {
                values[position] = value;
                position++;
            }
        }
    }

    // сортировка вставками, в маленькой корзине она работает быстро
    private static void insertionSort(List<Double> list) {
        for (int i = 1; i < list.size(); i++) {
            double current = list.get(i);
            int j = i - 1;
            while (j >= 0 && list.get(j) > current) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, current);
        }
    }
}
