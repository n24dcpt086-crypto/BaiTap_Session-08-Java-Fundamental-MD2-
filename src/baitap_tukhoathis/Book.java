package baitap_tukhoathis;

public class Book {
    String title;
    String author;
    Double price;
    public Book(String title, String author, Double price){
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public void hienThiThongtin() {
        System.out.println("Nhập tiêu đề: " +title);
        System.out.println("Nhập tác giả: "+author);
        System.out.println("Nhâp giá: "+price);
    }
}
