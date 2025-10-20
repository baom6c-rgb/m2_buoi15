import java.util.Scanner;

public class TriangleExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Nhập cạnh a: ");
            double a = Double.parseDouble(scanner.nextLine());

            System.out.print("Nhập cạnh b: ");
            double b = Double.parseDouble(scanner.nextLine());

            System.out.print("Nhập cạnh c: ");
            double c = Double.parseDouble(scanner.nextLine());

            // Gọi phương thức kiểm tra tam giác
            checkTriangle(a, b, c);
            System.out.println("✅ Ba cạnh tạo thành một tam giác hợp lệ.");

        } catch (IllegalTriangleException e) {
            System.err.println("❌ Lỗi: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("❌ Lỗi: Vui lòng nhập vào số hợp lệ!");
        }
    }

    public static void checkTriangle(double a, double b, double c) throws IllegalTriangleException {
        // Kiểm tra cạnh âm hoặc bằng 0
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalTriangleException("Các cạnh phải là số dương lớn hơn 0.");
        }

        // Kiểm tra tổng 2 cạnh có lớn hơn cạnh còn lại không
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalTriangleException("Tổng hai cạnh phải lớn hơn cạnh còn lại.");
        }
    }
}
