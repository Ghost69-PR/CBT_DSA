import java.util.Scanner;

public class StrTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        printTriangle(n);
    }

    static void printTriangle(int n) {
        if (n <= 0) {
            System.out.println("Invalid Input");
            return;
        }
        for (int i = 1; i <= n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < i; j++) {
                sb.append("*");
            }
            System.out.println(sb.toString());
        }
    }
}