class SuperPow {
    public static void main(String[] args) {

        int a = 2;
        int b[] = {1, 0};

        int result = 1;
        int mod = 1337;

        for (int i = 0; i < b.length; i++) {
            result = power(result, 10, mod);
            result = (result * power(a, b[i], mod)) % mod;
        }

        System.out.println(result);
    }

    static int power(int a, int b, int mod) {
        int result = 1;

        while (b > 0) {
            result = (result * a) % mod;
            b--;
        }

        return result;
    }
}