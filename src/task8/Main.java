package task8;

import java.util.Scanner;

public class Main {
    public static String onlyDigits(String s, int index) {
        if (index == s.length()) return "Yes";
        if (!Character.isDigit(s.charAt(index))) return "No";
        return onlyDigits(s, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = sc.next();
        System.out.println(onlyDigits(s, 0));
        sc.close();
    }
}