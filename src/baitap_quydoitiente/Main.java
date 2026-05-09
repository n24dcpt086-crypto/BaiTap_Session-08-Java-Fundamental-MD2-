package baitap_quydoitiente;

public class Main {
    public static void main(String[] args) {
        CurrencyConverter.setRate(25000);
        Money money = new Money(500000);
        double usd =  CurrencyConverter.toUSD(money.getVnd());
        String result =  CurrencyConverter.formatUSD(usd);
        Display.showResult(
                money.getVnd(),
                usd,
                result
        );
    }
}
