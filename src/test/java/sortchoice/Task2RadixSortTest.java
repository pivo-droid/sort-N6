package sortchoice;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Task2RadixSortTest {

    @Test
    void example1() {
        long[] times = {1200, 15, 600, 75};
        Task2RadixSort.sort(times);
        assertArrayEquals(new long[]{15, 75, 600, 1200}, times);
    }

    @Test
    void example2() {
        long[] times = {99999, 100000, 1};
        Task2RadixSort.sort(times);
        assertArrayEquals(new long[]{1, 99999, 100000}, times);
    }

    @Test
    void emptyArray() {
        long[] times = {};
        Task2RadixSort.sort(times);
        assertArrayEquals(new long[]{}, times);
    }

    @Test
    void zerosAndDuplicates() {
        long[] times = {0, 5, 0, 5, 10, 10};
        Task2RadixSort.sort(times);
        assertArrayEquals(new long[]{0, 0, 5, 5, 10, 10}, times);
    }

    // сравниваем с встроенной сортировкой: миллисекунды в сутках, это до 86 399 999
    @Test
    void bigRandomArray() {
        Random random = new Random(1);
        long[] times = new long[1_000_000];
        for (int i = 0; i < times.length; i++) {
            times[i] = random.nextInt(86_400_000);
        }
        long[] expected = times.clone();
        Arrays.sort(expected);

        Task2RadixSort.sort(times);
        assertArrayEquals(expected, times);
    }
}
