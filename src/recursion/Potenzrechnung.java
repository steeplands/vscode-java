package recursion;

public class Potenzrechnung {

    public static double power(double x, int k) {
        if (k < 0) {
            return power(x, -k);
        }
        else if (k > 0) {
            return x * power(x, k-1);
        }
        return 1;
    }
    public static void main() {
        double[] arrOfX = {1, 2, 4, -5, 6};
        int[] arrOfK = {1, 3, 4, 0, -3};
        for(int i = 0; i < Math.min(arrOfK.length, arrOfX.length); i++) {
            System.out.printf("%.3f ^ %d = %.3f ?= %.3f\n", arrOfX[i], arrOfK[i], power(arrOfX[i], arrOfK[i]), Math.pow(arrOfX[i], arrOfK[i]));
        }
    }
}
