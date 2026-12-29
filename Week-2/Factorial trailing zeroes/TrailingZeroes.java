class TrailingZeroes {
    public static void main(String[] args) {

        int n = 5;
        int count = 0;

        while (n > 0) {
            n = n / 5;
            count = count + n;
        }

        System.out.println(count);
    }
}