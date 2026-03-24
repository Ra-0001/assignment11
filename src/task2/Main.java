package task2;

import java.util.Scanner;

public class Main {
    public static int recursiveSum(int[] arr, int index) {
        if (index == arr.length) return 0;
        return arr[index] + recursiveSum(arr, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter " + n + " numbers: ");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int sum = recursiveSum(arr, 0);
        double avg = (double) sum / n;
        System.out.println("Output:");
        System.out.println(avg);
        sc.close();
    }
}