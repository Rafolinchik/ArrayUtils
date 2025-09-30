package org.example;

public class ArrayUtils {
    public static int indexOf(int[] arr, int target) {
        if (arr == null || arr.length == 0) return -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public static int count(int[] arr, int target) {
        if (arr == null || arr.length == 0) return 0;
        int c = 0;
        for (int x : arr) if (x == target) c++;
        return c;
    }

    public static int[] reverse(int[] arr) {
        if (arr == null || arr.length == 0) return arr;
        int i = 0, j = arr.length - 1;
        for (; i < j; i++, j--) {
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
        return arr;
    }
}
