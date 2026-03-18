public class Baitapbuoi1cau2 {public static void main(String[] args) {
    int a = 5;
    int b = 10;
    System.out.println("Trước khi đổi: a = " + a + ", b = " + b);

    // Bước 1: Cộng tổng vào a
    a = a + b; // a bây giờ là 15
    // Bước 2: Lấy tổng trừ đi b ban đầu để ra a ban đầu, gán vào b
    b = a - b; // b = 15 - 10 = 5 (b đã giữ giá trị cũ của a)
    // Bước 3: Lấy tổng trừ đi b mới để ra b ban đầu, gán vào a
    a = a - b; // a = 15 - 5 = 10 (a đã giữ giá trị cũ của b)

    System.out.println("Sau khi đổi: a = " + a + ", b = " + b);
}
}
