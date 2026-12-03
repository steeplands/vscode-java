package oop.enumerations.currency;
public class Main {
    public static void main(String[] args) {
        CurrencyConverter converter = new CurrencyConverter();

        Currency eur = Currency.EUR;
        Currency usd = Currency.USD;
        Currency gbp = Currency.GBP;
        Currency jpy = Currency.JPY;

        double amountToConvert = 150.0;
        double result = converter.convert(amountToConvert, Currency.USD, Currency.GBP);

        System.out.printf("%.2f %s entsprechen %.2f %s%n", 
                amountToConvert, usd.displayName, result, gbp.displayName);

        double amountEuro = 50.0;
        double resultJpy = converter.convert(amountEuro, eur, jpy);
        
        System.out.printf("%.2f %s entsprechen %.2f %s%n", 
                amountEuro, eur.displayName, resultJpy, jpy.displayName);
    }
}