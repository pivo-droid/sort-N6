package sortchoice;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Task1CountingSortTest {

    @Test
    void example1() {
        int[] ages = {18, 65, 4, 65, 32};
        Task1CountingSort.sort(ages);
        assertArrayEquals(new int[]{4, 18, 32, 65, 65}, ages);
    }

    @Test
    void example2() {
        int[] ages = {0, 120, 7, 7};
        Task1CountingSort.sort(ages);
        assertArrayEquals(new int[]{0, 7, 7, 120}, ages);
    }

    @Test
    void emptyArray() {
        int[] ages = {};
        Task1CountingSort.sort(ages);
        assertArrayEquals(new int[]{}, ages);
    }

    // сравниваем с встроенной сортировкой на двух миллионах посетителей
    @Test
    void bigRandomArray() {
        Random random = new Random(1);
        int[] ages = new int[2_000_000];
        for (int i = 0; i < ages.length; i++) {
            ages[i] = random.nextInt(121);
        }
        int[] expected = ages.clone();
        Arrays.sort(expected);

        Task1CountingSort.sort(ages);
        assertArrayEquals(expected, ages);
    }
}
