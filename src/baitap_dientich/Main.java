package baitap_dientich;

public class Main {
    public static void main(String[] args) {

        rectangle r1 = new rectangle(3.0, 4.0);
        rectangle r2 = new rectangle(5.0, 2.0);
        rectangle r3 = new rectangle(4.5, 3.5);

        System.out.println("Thông tin các hình chữ nhật:");
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);

        double maxArea = r1.getArea();
        rectangle maxRectangle = r1;
        int count = 1;

        if (r2.getArea() > maxArea) {
            maxArea = r2.getArea();
            maxRectangle = r2;
            count = 1;
        } else if (r2.getArea() == maxArea) {
            count++;
        }

        if (r3.getArea() > maxArea) {
            maxArea = r3.getArea();
            maxRectangle = r3;
            count = 1;
        } else if (r3.getArea() == maxArea) {
            count++;
        }
        System.out.println("\n Diện tích lớn nhất: " + maxArea);

        if (count > 1) {
            System.out.println("Có nhiều hình chữ nhật có diện tích lớn nhất bằng nhau");
        } else {
            System.err.println("Hình chữ nhật có diện tích lớn nhất:");
            System.out.println(maxRectangle);
        }
    }
}