package oop.enumerations;

public class Main {
    public static void main(String[] args) {
        Weekdays day = Weekdays.MONDAY;

        System.out.println(day + "\n");

        for (Weekdays wd : Weekdays.values()) {
            String typeOfDay = (wd.isWeekday()) ? "Wochentag" : "Wochenende";
            System.out.printf("%s (%d --> %s)\n", wd, wd.ordinal(), typeOfDay);
        }

        System.out.println("3ter Wochentag: " + Weekdays.values()[2]);
        // values() gibt Array mit allen Werten zurück

        System.out.println(Weekdays.valueOf("THURSDAY"));
        // valueOf gibt das THURSDAY Enum zurück
    }
}
