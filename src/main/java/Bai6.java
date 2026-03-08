import java.util.Scanner;

public class Bai6 {
    public static void main(String[] args) {
        int n;

        Scanner sc = new Scanner(System.in);

        System.out.println("Mời bạn nhập số n: ");
        n = sc.nextInt();

        for (int i = 0; i <= n; i++) {

            int temp = i;
            int sum = 0;

            int sochuso = (i == 0) ? 1 : (int) Math.log10(i) + 1;

            while (temp != 0) {
                int digit = temp % 10;
                sum += (int) Math.pow(digit, sochuso);
                temp /= 10;
            }

            if (sum == i) {
                System.out.print(i + " ");
            }
        }
    }
}
