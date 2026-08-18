package nguyenvutrunghieu_2738.Lec04_If;

import java.util.Scanner;

public class EvenOdd {

    public static int number(int n) {
        if (n % 2 == 0) {
            System.out.println(n + " la so chan");
        } else {
            System.out.println(n + " la so le");
        }
        return n;
    }

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("nhap n: ");
        int n=scanner.nextInt();
        int h=number(n);
    }
}

