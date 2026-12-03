package oop.enumerations.currency;
class CurrencyConverter {
    public double convert(double amount, Currency fromCurrency, Currency toCurrency) {
        if (fromCurrency == null || toCurrency == null) {
            throw new IllegalArgumentException("Ungültige Währung angegeben.");
        }

        double amountInEur = amount * fromCurrency.rateToEuro;

        double convertedAmount = amountInEur / toCurrency.rateToEuro;

        return convertedAmount;
    }

    public double toEUR(double amount) {
        return 0;
    }
}