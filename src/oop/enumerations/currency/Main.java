package oop.enumerations.currency;
public class Main {
    public static void main(String[] args) {
        CurrencyConverter converter = new CurrencyConverter();

        Currency eur = new Currency("EUR", "Euro", 1.0);
        Currency usd = new Currency("USD", "US-Dollar", 0.92); // 1 USD = 0.92 EUR
        Currency gbp = new Currency("GBP", "Britisches Pfund", 1.17); // 1 GBP = 1.17 EUR
        Currency jpy = new Currency("JPY", "Japanischer Yen", 0.0061); // 1 JPY = 0.0061 EUR

        double amountToConvert = 150.0;
        double result = converter.convert(amountToConvert, usd, gbp);

        System.out.printf("%.2f %s entsprechen %.2f %s%n", 
                amountToConvert, usd.getCode(), result, gbp.getCode());

        double amountEuro = 50.0;
        double resultJpy = converter.convert(amountEuro, eur, jpy);
        
        System.out.printf("%.2f %s entsprechen %.2f %s%n", 
                amountEuro, eur.getCode(), resultJpy, jpy.getCode());
    }
}