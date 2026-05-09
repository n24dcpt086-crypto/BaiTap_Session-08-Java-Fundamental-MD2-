package baitap_tukhoathis;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Tắt Đèn", "Ngô Tắt Tố",12000.0);
        Book b2 = new Book("SƠn tinh thủy tinh ", "Nguyễn trọng thủy", 144000.0);
        b1.hienThiThongtin();
        System.out.println("---------------------");
        b2.hienThiThongtin();
    }
}
