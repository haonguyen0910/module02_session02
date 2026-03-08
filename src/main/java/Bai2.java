import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        int month;

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập một số nguyên từ 1 đến 12: ");
        month = sc.nextInt();

        switch (month){
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.printf("Tháng %d có 31 ngày.", month);
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.printf("Tháng %d có 30 ngày.", month);
                break;
            case 2:
                System.out.printf("Tháng %d có 28 hoặc 29 ngày.", month);
                break;
            default:
                System.out.printf("Tháng không hợp lệ");
        }
    }
}
