class HammingDistance {
    public static void main(String[] args) {

        int x = 1;
        int y = 4;

        int num = x ^ y;
        int count = 0;

        while (num > 0) {
            if (num % 2 == 1) {
                count++;
            }
            num = num / 2;
        }

        System.out.println(count);
    }
}