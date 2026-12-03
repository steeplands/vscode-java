package oop.enums.currency;

public class CurrencyConverter {
    public static void main(String[] args) {
        double amountUsdToConvert = 150.0;
        double result = Currency.USD.convertToCurrency(amountUsdToConvert, Currency.GBP);

        System.out.printf("%.2f %s entsprechen %.2f %s%n", 
                amountUsdToConvert,
                Currency.USD.displayName,
                result,
                Currency.GBP.displayName
            );

        double amountEuro = 50.0;
        double resultJpy = Currency.JPY.convertFromEuro(amountEuro);
        
        System.out.printf("%.2f %s entsprechen %.2f %s%n", 
                amountEuro,
                Currency.EUR.displayName,
                resultJpy,
                Currency.JPY.displayName
            );
    }
}