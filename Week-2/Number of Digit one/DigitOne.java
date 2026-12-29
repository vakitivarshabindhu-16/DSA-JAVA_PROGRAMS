class DigitOne {
    public static void main(String[] args) {

        int n = 13;
        int count = 0;

        for (int i = 1; i <= n; i++) {
            int num = i;

            while (num > 0) {
                if (num % 10 == 1) {
                    count++;
                }

                num = num / 10;
            }
        }

        System.out.println(count);
    }
}