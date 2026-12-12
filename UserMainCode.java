
import java.util.*;

class UserMainCode {
    public static void main(String[] args) {
        System.out.println(ticketPurchase(15, 20, 10));
    }

    public static int ticketPurchase(int input1, int input2, int input3) {
        int P = input1; // Cost of 2 tickets
        int Q = input2; // Cost of 4 tickets
        int R = input3; // Required tickets

        // Minimum cost per ticket using 2-pack and 4-pack
        int totalCost = 0;

        // Buy as many 4-packs as possible
        int packsOf4 = R / 4;
        totalCost += packsOf4 * Q;
        R %= 4;

        // Buy remaining tickets using 2-packs
        if (R > 0) {
            if (R <= 2) {
                totalCost += Math.min(P, Q);
            } else {
                totalCost += Q;
            }
        }

        // Compare with buying only 2-packs
        int onlyTwoPacks = ((input3 + 1) / 2) * P;

        return Math.min(totalCost, onlyTwoPacks);
    }
}
