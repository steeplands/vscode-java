package oop.enums.currency;

public enum Currency {
    EUR("EUR", "Euro", 1),
    USD("USD", "US-Dollar", 0.92),
    GBP("GBP", "Pounds", 1.2),
    JPY("JPY", "Yen (Japan)", 0.0058);

    public final String displayName;
    public final String code;
    private double rateToEuro;
    
    Currency(String code, String name, double rateToEuro) {
        this.code = code;
        this.displayName = name;
        this.rateToEuro = rateToEuro;
    }

    public double convertToEuro(double ammount) {
        return ammount * this.rateToEuro;
    }

    public double convertFromEuro(double ammount) {
        return ammount / this.rateToEuro;
    }

    public double convertToCurrency(double ammount, Currency targetCurrency) {
        return targetCurrency.convertFromEuro(this.convertToEuro(ammount));
    }

    public double convertFromCurrency(double ammount, Currency sourceCurrency) {
        return this.convertFromEuro(sourceCurrency.convertToEuro(ammount));
    }
}
