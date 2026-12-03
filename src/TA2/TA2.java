package TA2;

import java.util.Arrays;

public class TA2 {

    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }

        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) {
            arr[k++] = L[i++];
        }

        while (j < n2) {
            arr[k++] = R[j++];
        }
    }

    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(int[] arr, int key) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == key) {
                return mid;
            }

            if (arr[mid] < key) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static int[] mergeArrays(int[] A, int[] B) {
        int[] result = new int[A.length + B.length];

        int i = 0, j = 0, k = 0;

        while (i < A.length && j < B.length) {
            if (A[i] <= B[j]) {
                result[k++] = A[i++];
            } else {
                result[k++] = B[j++];
            }
        }

        while (i < A.length) {
            result[k++] = A[i++];
        }

        while (j < B.length) {
            result[k++] = B[j++];
        }

        return result;
    }

    public static void main(String[] args) {

        int[] original = {9, 4, 2, 7, 1, 6};

        int[] bubbleArray = original.clone();
        int[] mergeArray = original.clone();

        System.out.println("Практична робота №2");
        System.out.println("Варіант 4");
        System.out.println();

        System.out.println("Вхідний масив: "
                + Arrays.toString(original));

        bubbleSort(bubbleArray);

        System.out.println("Бульбашкове сортування: "
                + Arrays.toString(bubbleArray));

        mergeSort(mergeArray, 0, mergeArray.length - 1);

        System.out.println("Сортування злиттям: "
                + Arrays.toString(mergeArray));

        int key = 7;
        int linearResult = linearSearch(original, key);

        System.out.println("Лінійний пошук 7: індекс "
                + linearResult);

        int binaryResult = binarySearch(mergeArray, key);

        System.out.println("Бінарний пошук 7: індекс "
                + binaryResult);

        System.out.println("Лінійний пошук 99: "
                + linearSearch(original, 99));
        System.out.println("Бінарний пошук 99: "
                + binarySearch(mergeArray, 99));

        // Слияние двух массивов
        int[] A = {3, 6, 10};
        int[] B = {1, 4, 8, 12};

        int[] merged = mergeArrays(A, B);

        System.out.println("Масив A: "
                + Arrays.toString(A));

        System.out.println("Масив B: "
                + Arrays.toString(B));

        System.out.println("Злиття масивів: "
                + Arrays.toString(merged));
    }
}