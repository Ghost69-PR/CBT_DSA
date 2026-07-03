import java.util.Scanner;

public class numberProperties {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());

        // Even / Odd
        System.out.println(n % 2 == 0 ? "Even" : "Odd");

        // Sum of digits and Reverse
        int temp = Math.abs(n);
        int sum = 0;
        int reverse = 0;
        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            reverse = reverse * 10 + digit;
            temp /= 10;
        }
        System.out.println("Sum of digits: " + sum);
        System.out.println("Reverse: " + reverse);
    }
}