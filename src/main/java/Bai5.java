import java.util.Scanner;

public class Bai5 {
    public static void main(String[] args) {
        int n, hundreds, tens, units;

        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("Mời bạn nhập số nguyên từ 100 đến 999: ");
            n = sc.nextInt();

            if (n < 100 || n > 999) {
                System.out.println("Số nhập vào không hợp lệ");
            }
        } while (n < 100 || n > 999);

        hundreds = n / 100;
        tens = (n / 10) % 10;
        units = n % 10;

        if (hundreds == 1){
            System.out.print("Một trăm");
        } else if (hundreds == 2) {
            System.out.print("Hai trăm");
        } else if (hundreds == 3) {
            System.out.print("Ba trăm");
        } else if (hundreds == 4) {
            System.out.print("Bốn trăm");
        } else if (hundreds == 5) {
            System.out.print("Năm trăm");
        } else if (hundreds == 6) {
            System.out.print("Sáu trăm");
        } else if (hundreds == 7) {
            System.out.print("Bảy trăm");
        } else if (hundreds == 8) {
            System.out.print("Tám trăm");
        } else {
            System.out.print("Chín trăm");
        }

        if (tens == 1){
            System.out.print(" mười");
        } else if (tens == 2) {
            System.out.print(" hai mươi");
        } else if (tens == 3) {
            System.out.print(" ba mươi");
        } else if (tens == 4) {
            System.out.print(" bốn mươi");
        } else if (tens == 5) {
            System.out.print(" năm mươi");
        } else if (tens == 6) {
            System.out.print(" sáu mươi");
        } else if (tens == 7) {
            System.out.print(" bảy mươi");
        } else if (tens == 8) {
            System.out.print(" tám mươi");
        } else if (tens == 9) {
            System.out.print(" chín mươi");
        } else if (tens == 0 && units == 0) {
            System.out.print("");
        } else if (tens == 0){
            System.out.print(" lẻ");
        }

        if (units == 1){
            System.out.print(" một");
        } else if (units == 2) {
            System.out.print(" hai");
        } else if (units == 3) {
            System.out.print(" ba");
        } else if (units == 4) {
            System.out.print(" bốn");
        } else if (tens == 0 && units == 5) {
            System.out.print(" năm");
        } else if (units == 5) {
            System.out.print(" lăm");
        } else if (units == 6) {
            System.out.print(" sáu");
        } else if (units == 7) {
            System.out.print(" bảy");
        } else if (units == 8) {
            System.out.print(" tám");
        } else if (units == 9) {
            System.out.print(" chín");
        } else if (tens == 0 && units == 0) {
            System.out.print("");
        }

    }
}
