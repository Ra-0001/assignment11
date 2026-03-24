package task7;

import java.util.Scanner;

public class Main {
    public static void printReverse(int remaining) {
        if (remaining == 0) return;
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        printReverse(remaining - 1);
        System.out.print(num + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.print("Enter " + n + " numbers: ");
        printReverse(n);
        System.out.println();
        sc.close();
    }
}