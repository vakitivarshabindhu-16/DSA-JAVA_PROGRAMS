class PowerOfThree {
    public static void main(String[] args) {

        int n = 27;

        while (n > 1) {
            if (n % 3 != 0) {
                break;
            }
            n = n / 3;
        }

        if (n == 1) {
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
    }
}