package baitap_quydoitiente;

public class CurrencyConverter {
    private static double rate = 26000;
    public static void setRate(double r) {
        if(rate <= 0) {
            System.out.println("Tỷ ía không hợp lệ!");
        } else {
            rate = r;
        }
    }
    public static double toUSD(int vnd) {
        if (vnd< 0) {
            System.out.println("Số tiền không hợp lệ!");
            return 0;
        }
        return vnd / rate;
    }
    public static String formatUSD(double usd) {
        return String.format(" %.2f USD", usd);
    }
}
