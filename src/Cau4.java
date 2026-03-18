import java.util.Scanner;
public class Cau4 {public static void main(String[] args) {
    // Tạo công cụ để nhập dữ liệu từ bàn phím
    Scanner sc = new Scanner(System.in);

    System.out.print("Mời bạn nhập vào một số nguyên: ");

    // Kiểm tra xem người dùng có nhập đúng số nguyên không
    if (sc.hasNextInt()) {
        int n = sc.nextInt(); // Đọc số nguyên từ bàn phím

        // Kiểm tra chẵn lẻ
        if (n % 2 == 0) {
            System.out.println(n + " là số chẵn.");
        } else {
            System.out.println(n + " là số lẻ.");
        }
    } else {
        System.out.println("Lỗi: Bạn phải nhập vào một số nguyên!");
    }

    sc.close(); // Đóng Scanner lại cho chuyên nghiệp
}
}
