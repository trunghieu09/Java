package nguyenvutrunghieu_2738.Lec04_If;

import java.util.Scanner;

public class GradeCheck {

    public static double grade(double num) {
        if (num > 5.0) {
            System.out.println("Dat");
        } else {
            System.out.println("Khong dat");
        }
        return num;
    }

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("nhap diem so: ");
        double num=scanner.nextDouble();
        double h=grade(num);
    }
}

