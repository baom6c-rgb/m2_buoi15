import java.util.Scanner;

public class CalculationExample {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Hãy nhập x: ");
            int x = Integer.parseInt(scanner.nextLine()); // có thể gây NumberFormatException

            System.out.print("Hãy nhập y: ");
            int y = Integer.parseInt(scanner.nextLine());

            CalculationExample calc = new CalculationExample();
            calc.calculate(x, y);

        } catch (NumberFormatException e) {
            System.err.println("❌ Lỗi: Bạn phải nhập vào một số nguyên hợp lệ!");
        }
    }

    private void calculate(int x, int y) {
        try {
            int a = x + y;
            int b = x - y;
            int c = x * y;
            int d = x / y; // có thể gây ArithmeticException (chia cho 0)

            System.out.println("Tổng x + y = " + a);
            System.out.println("Hiệu x - y = " + b);
            System.out.println("Tích x * y = " + c);
            System.out.println("Thương x / y = " + d);
        } catch (Exception e) {
            System.err.println("❌ Xảy ra ngoại lệ: " + e.getMessage());
        }
    }
}
