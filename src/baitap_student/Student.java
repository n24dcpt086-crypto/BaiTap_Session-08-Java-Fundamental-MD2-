package baitap_student;

public class Student {
    int id;
    String name;
    int age;
    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    public void hienThiThongTin() {
        System.out.println("Mã Sinh Viên: "+id);
        System.out.println("Nhập tên sinh viên: "+name);
        System.out.println("Nhập tuổi sinh viên: "+age);
    }
}
