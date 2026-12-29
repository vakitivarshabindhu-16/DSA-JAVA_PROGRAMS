public class Pow {
    public static void main(String[] args) {
        double x = 2.0;
        int n = 10;

        double result = 1.0;
        long p = n;

        if (p < 0) {
            x = 1 / x;
            p = -p;
        }

        while (p > 0) {
            if (p % 2 == 1) {
                result = result * x;
            }

            x = x * x;
            p = p / 2;
        }

        System.out.println("Power = " + result);
    }
}