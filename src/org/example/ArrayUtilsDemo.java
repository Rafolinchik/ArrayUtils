package org.example;

import java.util.Arrays;

public class ArrayUtilsDemo {
    public static void main(String[] args) {
        int[] a = {3, 1, 4, 1, 5};
        System.out.println("indexOf 4 → " + ArrayUtils.indexOf(a, 4)); // 2
        System.out.println("count 1   → " + ArrayUtils.count(a, 1));   // 2
        int[] rev = ArrayUtils.reverse(Arrays.copyOf(a, a.length));
        System.out.println("reverse   → " + Arrays.toString(rev));     // [5, 1, 4, 1, 3]
    }
}
