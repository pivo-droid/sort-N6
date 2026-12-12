package sortchoice;

// задача 2: время события, поразрядная сортировка
// числа большие, но разрядов в них мало, поэтому сортируем по одной цифре: сначала по единицам, потом по десяткам и так далее
// сложность по времени O(d * (n + 10)), где d это число разрядов в самом большом числе
// так как d ограничено, получается O(n)
// дополнительная память O(n) на временный массив
public class Task2RadixSort {

    // сортирует массив времён по возрастанию прямо в нём
    public static void sort(long[] times) {
        if (times.length == 0) {
            return;
        }

        // самое большое число, оно говорит, сколько разрядов надо обработать
        long max = times[0];
        for (long t : times) {
            if (t > max) {
                max = t;
            }
        }

        // exp это 1, 10, 100 и так далее, по очереди берём каждый разряд
        for (long exp = 1; max / exp > 0; exp = exp * 10) {
            sortByDigit(times, exp);
        }
    }

    // сортировка подсчётом по одной цифре (цифра от 0 до 9)
    private static void sortByDigit(long[] times, long exp) {
        long[] result = new long[times.length];
        int[] count = new int[10];

        // считаем, сколько чисел с каждой цифрой в этом разряде
        for (long t : times) {
            int digit = (int) ((t / exp) % 10);
            count[digit]++;
        }

        // теперь count[d] это сколько чисел имеют цифру не больше d
        for (int d = 1; d < 10; d++) {
            count[d] = count[d] + count[d - 1];
        }

        // идём с конца, чтобы числа с одинаковой цифрой не поменялись местами
        for (int i = times.length - 1; i >= 0; i--) {
            int digit = (int) ((times[i] / exp) % 10);
            count[digit]--;
            result[count[digit]] = times[i];
        }

        // переписываем результат обратно
        for (int i = 0; i < times.length; i++) {
            times[i] = result[i];
        }
    }
}
