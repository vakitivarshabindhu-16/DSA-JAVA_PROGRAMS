class ClimbingStairs {
    public static void main(String[] args) {

        int n = 5;

        if (n == 1) {
            System.out.println(1);
        }
        else {
            int a = 1, b = 2;

            for (int i = 3; i <= n; i++) {
                int c = a + b;
                a = b;
                b = c;
            }

            System.out.println(b);
        }
    }
}