import java.util.Scanner;

public class MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int a[] = new int[n];

        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++) {
            int count = 0;

            for(int j = 0; j < n; j++) {
                if(a[i] == a[j]) {
                    count++;
                }
            }

            boolean found = false;

            for(int j = 0; j < i; j++) {
                if(a[i] == a[j]) {
                    found = true;
                    break;
                }
            }

            if(count > n / 3 && !found) {
                System.out.print(a[i] + " ");
            }
        }
    }
}