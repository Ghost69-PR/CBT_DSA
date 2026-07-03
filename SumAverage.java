import java.util.Scanner;

public class SumAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        calculate(n);
    }

    static void calculate(int n) {
        if (n <= 0) {
            System.out.println("Invalid Input");
            return;
        }
        long totalSum = (long) n * (n + 1) / 2;
        double average = (double) totalSum / n;
        System.out.println("Sum = " + totalSum);
        System.out.printf("Average = %.2f%n", average);
    }
}