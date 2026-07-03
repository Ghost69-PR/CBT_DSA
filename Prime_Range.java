import java.util.Scanner;

public class Prime_Range {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();

        StringBuilder sb = new StringBuilder();
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                if (sb.length() > 0) sb.append(" ");
                sb.append(i);
            }
        }

        if (sb.length() == 0) {
            System.out.println("No Primes Found");
        } else {
            System.out.println(sb.toString());
        }
    }

    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}