package recursion;

import java.math.BigInteger;

import helper.SavitchIn;

public class Faculty {
    public static BigInteger fac(int n) {
        if (n < 0) return BigInteger.ZERO;  
        if (n == 0) return BigInteger.ONE;
        return BigInteger.valueOf(n).multiply(fac(--n));
    }

    public static void main(String[] args) {
        System.out.print("Zahl eingeben: ");
        int n = SavitchIn.readLineInt();

        System.out.println(n + "! = " + fac(n));
    }
}
