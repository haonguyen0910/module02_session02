import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        int n, temp;
        int sum = 0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số nguyên n: ");
        n = sc.nextInt();

        if (n < 0){
            n *= -1;
        }

        while (n != 0){
            temp = n % 10;
            sum += temp;
            n /= 10;
        }

        System.out.printf("Tổng các chữ số là: %d", sum);
    }
}
