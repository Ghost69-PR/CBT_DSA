import java.util.Scanner;

public class atm_withdrawRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = Integer.parseInt(sc.nextLine().trim());
        atmWithdrawal(amount);
    }

    static void atmWithdrawal(int amount) {
        if (amount <= 0 || amount % 100 != 0) {
            System.out.println("Invalid amount");
            return;
        }

        int[] denominations = {2000, 500, 200, 100};
        for (int note : denominations) {
            if (amount >= note) {
                int count = amount / note;
                System.out.println(note + " x " + count);
                amount = amount % note;
            }
        }
    }
}