class CountCollision {
    public static void main(String[] args) {

        int n = 6;
        int mod = 1000000007;

        long result = power(2, n, mod);

        result = (result - 2 + mod) % mod;

        System.out.println(result);
    }

    static long power(long a, int n, int mod) {
        long result = 1;

        while (n > 0) {
            if (n % 2 == 1) {
                result = (result * a) % mod;
            }

            a = (a * a) % mod;
            n = n / 2;
        }

        return result;
    }
}