package nguyenvutrunghieu_2738.Lec06_ArrayList;

import java.util.*;

public class ReadAndDisplayArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("Enter element " + i + ":  ");
            a[i] = sc.nextInt();
        }
        System.out.print("Array: [");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]);
            if (i < a.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
