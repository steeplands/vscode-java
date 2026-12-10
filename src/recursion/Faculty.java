package recursion;

import helper.SavitchIn;

public class Faculty {
    public static int fac(int n) {
        if (n < 0) return 0;  
        if (n == 0) return 1;
        return n * fac(--n);
    }

    public static void main(String[] args) {
        System.out.print("Zahl eingeben: ");
        int n = SavitchIn.readLineInt();

        System.out.println(n + "! = " + fac(n));
    }
}
