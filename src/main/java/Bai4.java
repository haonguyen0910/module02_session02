import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        int a, b, c;

        Scanner sc = new Scanner(System.in);
        System.out.println("Cạnh 1: ");
        a = sc.nextInt();

        System.out.println("Cạnh 2: ");
        b = sc.nextInt();

        System.out.println("Cạnh 3: ");
        c = sc.nextInt();

        // kiêm tra tam giác có hợp lệ
        if ( a + b <= c || a + c <= b || b + c <= a){
            System.out.println("Ba cạnh không tạo thành tam giác.");
        } else {
            // tam giác đều
            if (a == b && a == c){
                System.out.println("Đây là tam giác đều");
            } else if ( a == b || a == c || b == c) {
                System.out.println("Đây là tam giác cân");
            } else if (a * a + b * b == c * c || b * b + c * c == a * a || a * a + c * c ==b * b) {
                System.out.println("Đây là tam giác vuông");
            } else {
                System.out.println("Đây là tam giác thường");
            }
        }
    }
}
