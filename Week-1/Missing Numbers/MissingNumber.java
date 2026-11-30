import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int a[] = new int[n];

        int sum = n * (n + 1) / 2;
        int actual = 0;

        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            actual = actual + a[i];
        }

        System.out.println(sum - actual);
    }
}