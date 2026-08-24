package nguyenvutrunghieu_2738.Lec05_Loop;

import java.util.Random;
import java.util.Scanner;

public class PauseAfterThreeIncorrectAttempts {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        int sai = 0;
        int diem = 0;

        do {
            int soHang = rd.nextInt(4) + 2;
            int tong = 0;

            System.out.print("Tinh: ");

            for (int i = 1; i <= soHang; i++) {
                int so = rd.nextInt(10) + 1;
                tong += so;

                System.out.print(so);

                if (i < soHang) {
                    System.out.print(" + ");
                }
            }

            System.out.print(" = ");
            int dapAn = sc.nextInt();

            if (dapAn == tong) {
                System.out.println("Dung!");
                diem++;
            } else {
                System.out.println("Sai!");
                System.out.println("Dap an dung: " + tong);
                sai++;
                System.out.println("So lan sai: " + sai);
            }

            System.out.println();

        } while (sai < 3);

        System.out.println("Tro choi ket thuc!");
        System.out.println("Tong diem: " + diem);
    }
}
