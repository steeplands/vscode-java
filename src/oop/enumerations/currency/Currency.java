package oop.enumerations.currency;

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

    public double toCurrency(double ammount) {
        return ammount * this.rateToEuro;
    }

    public double fromCurrency(double ammount) {
        return ammount;
    }
}
