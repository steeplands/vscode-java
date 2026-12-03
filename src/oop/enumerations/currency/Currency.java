package oop.enumerations.currency;

class Currency {
    private String code;       // z. B. "USD", "JPY"
    private String name;       // z. B. "US-Dollar"
    private double rateToEur;  // Wie viel Euro ist 1 Einheit dieser Währung wert? (Basis: EUR = 1.0)

    public Currency(String code, String name, double rateToEur) {
        this.code = code;
        this.name = name;
        this.rateToEur = rateToEur;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRateToEur() {
        return rateToEur;
    }

    @Override
    public String toString() {
        return name + " (" + code + ")";
    }
}