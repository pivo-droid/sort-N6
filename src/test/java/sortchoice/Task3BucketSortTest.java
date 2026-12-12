package sortchoice;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Task3BucketSortTest {

    @Test
    void example1() {
        double[] values = {0.9, 0.2, 0.7, 0.1};
        Task3BucketSort.sort(values);
        assertArrayEquals(new double[]{0.1, 0.2, 0.7, 0.9}, values, 0.0);
    }

    @Test
    void example2() {
        double[] values = {0.44, 0.12, 0.88};
        Task3BucketSort.sort(values);
        assertArrayEquals(new double[]{0.12, 0.44, 0.88}, values, 0.0);
    }

    @Test
    void emptyArray() {
        double[] values = {};
        Task3BucketSort.sort(values);
        assertArrayEquals(new double[]{}, values, 0.0);
    }

    // границы 0 и 1 и повторы
    @Test
    void edgesAndDuplicates() {
        double[] values = {1.0, 0.0, 0.5, 0.5, 1.0};
        Task3BucketSort.sort(values);
        assertArrayEquals(new double[]{0.0, 0.5, 0.5, 1.0, 1.0}, values, 0.0);
    }

    // сравниваем с встроенной сортировкой на миллионе случайных чисел
    @Test
    void bigRandomArray() {
        Random random = new Random(1);
        double[] values = new double[1_000_000];
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextDouble();
        }
        double[] expected = values.clone();
        Arrays.sort(expected);

        Task3BucketSort.sort(values);
        assertArrayEquals(expected, values, 0.0);
    }
}
