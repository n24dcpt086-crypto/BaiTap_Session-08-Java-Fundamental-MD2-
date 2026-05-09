package baitap_student;

public class Main {
    public static void main(String[] args) {
        Student sv1 = new Student(101,"Khoa", 18);
        Student sv2 = new Student(102,"Vỹ", 19);
        Student sv3 = new Student(103,"Cúc", 20);
        sv1.hienThiThongTin();
        System.out.println("----------------");
        sv2.hienThiThongTin();
        System.out.println("--------------------");
        sv3.hienThiThongTin();
    }
}
