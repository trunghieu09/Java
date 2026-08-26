package nguyenvutrunghieu_2738.Lec06_ArrayList;

import java.util.*;

public class SumAverage {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        int sum = 0;
        int dem = 0;
        for (int i = 0; i < a.length; i++) {
            System.out.println("Enter element " + i + ": ");
            a[i] = sc.nextInt();
            sum += a[i];
            dem++;
        }
        System.out.println("Sum = " + sum);
        System.out.println("Average: " + (double) (sum / dem));
    }
}
