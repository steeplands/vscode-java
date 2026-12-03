package oop.enumerations.currency;

public enum EnumCurrency {
    EUR("Euro", 1),
    USD("US-Dollar", 0.92),
    GBP("Pounds", 1.2),
    JPY("Yen (Japan)", 0.0058);

    public final String displayName;
    public final double rateToEuro;
    
    EnumCurrency(String name, double rateToEuro) {
        this.displayName = name;
        this.rateToEuro = rateToEuro;
    }
}
