package TA4;

import java.util.ArrayList;
import java.util.List;

public class TA4 {

    public static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static int fib(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }

        return fib(n - 1) + fib(n - 2);
    }

    public static int fibIter(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }

        int a = 1;
        int b = 1;

        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }

        return b;
    }

    public static void generatePermutations(
            char[] array,
            int index
    ) {
        if (index == array.length) {
            System.out.println(array);
            return;
        }

        for (int i = index; i < array.length; i++) {
            swap(array, index, i);

            generatePermutations(array, index + 1);

            swap(array, index, i);
        }
    }

    public static void swap(char[] array, int i, int j) {
        char temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static long combinations(int n, int k) {
        return factorial(n) /
                (factorial(k) * factorial(n - k));
    }

    public static void main(String[] args) {

        int n = 7;

        System.out.println("Практична робота №4");
        System.out.println("Комбінаторні та рекурсивні алгоритми");
        System.out.println("Варіант 4");
        System.out.println();

        System.out.println("Факторіал " + n + "! = "
                + factorial(n));

        System.out.println("Рекурсивний Fibonacci(" + n + ") = "
                + fib(n));

        System.out.println("Ітеративний Fibonacci(" + n + ") = "
                + fibIter(n));

        char[] elements = {'A', 'B', 'C', 'D'};

        System.out.println();
        System.out.println("Усі перестановки множини A, B, C, D:");

        generatePermutations(elements, 0);

        System.out.println("Кількість перестановок: "
                + factorial(elements.length));


        System.out.println();
        System.out.println("Кількість комбінацій C(4, 2) = "
                + combinations(4, 2));

        System.out.println();
        System.out.println("Дерево викликів fib(4):");
        System.out.println("fib(4)");
        System.out.println("├── fib(3)");
        System.out.println("│   ├── fib(2)");
        System.out.println("│   └── fib(1)");
        System.out.println("└── fib(2)");

        System.out.println();
        System.out.println("Кінець програми.");
    }
}
