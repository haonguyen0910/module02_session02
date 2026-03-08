import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        int n;
        int sum = 0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhâp số tự nhiên n: ");
        n = sc.nextInt();

        if(n <= 0){
            System.out.println("Số nhập vào không hợp lệ");
            return;
        } else {
            for (int i = 1; i <= n; i++){
                sum += i;
            }
        }

        System.out.printf("Tổng các số từ 1 đến %d là %d", n, sum);
    }
}
