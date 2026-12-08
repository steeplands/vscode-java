package recursion;

import helper.SavitchIn;

public class countdown {
    public static void down(int n) {
        System.out.println("T- " + n);

        /*
        if (n == 0) {
            return;
        }
        */

        if (n > 0) {
            down(--n);
        }
    }

    public static void main(String[] args) {
        System.out.print("Zahl eingeben: ");
        int n = SavitchIn.readLineInt();
        down(n);
    }
}
