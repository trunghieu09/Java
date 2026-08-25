package nguyenvutrunghieu_2738.Lec06_ArrayList;

import java.util.*;

public class Swap {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap chieu dai mang a: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < a.length; i++) {
            System.out.print("a[" + i + "] = ");
            a[i] = sc.nextInt();
        }

        System.out.println("Nhap chieu dai mang b: ");
        int[] b = new int[n];

        for (int i = 0; i < b.length; i++) {
            System.out.print("b[" + i + "] = ");
            b[i] = sc.nextInt();
        }

        System.out.println("Mang a:");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }

        System.out.println("\nMang b:");
        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }

        // cach 1:
        for (int i = 0; i < a.length; i++) {
            int temp = a[i];
            a[i] = b[i];
            b[i] = temp;
        }
        //cach 2:
        for (int i = 0; i < a.length; i++) {
            int temp = a[i];
            a[i] = b[i];
            b[i] = temp;
        }

        System.out.println("\n\nSau khi swap:");

        System.out.println("Mang a:");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }

        System.out.println("\nMang b:");
        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }
    }
}