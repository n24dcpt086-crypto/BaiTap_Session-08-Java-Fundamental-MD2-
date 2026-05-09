package baitap_quydoitiente;

public class Display {
    public static void showResult(int vnd, double usd, String formatted) {
        System.out.println("Số tiền VND: "+vnd);
        System.out.println("USD sau quy đổi: " +usd);
        System.out.println("Định dạng: " +formatted);
    }
}
