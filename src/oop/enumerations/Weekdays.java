package oop.enumerations;

public enum Weekdays {
    MONDAY("Montag"),
    TUESDAY("Dienstag"),
    WEDNESDAY("Mittwoch"),
    THURSDAY("Donnerstag"),
    FRIDAY("Freitag"),
    SATURDAY("Samstag"),
    SUNDAY("Sonntag");

    public final String displayName;

    Weekdays(String displayName) {
        this.displayName = displayName;
    }

    public boolean isWeekday() {
        return this.ordinal() < 5;
    }

    public boolean isWeekend() {
        return !this.isWeekday();
    }

    @Override 
    public String toString() {
        //return String.format("It's e me %s", this.name());
        return this.displayName;
    }
}
