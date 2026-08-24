package nguyenvutrunghieu_2738.Lec05_Loop;

import java.util.*;

public class RandomOneToTwenty {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        int n;
        int r = rd.nextInt(21);
        int dem = 0;
        do {
            System.out.println("nhap: ");
            n = sc.nextInt();
            dem++;
            if (n < r) {
                System.out.println("lon hon");
            } else if (n > r) {
                System.out.println("nho hon");
            } else {
                System.out.println("ban da doan dung!");
                System.out.println("so lan thu: " + dem);
            }

        } while (n != r);
    }
}
