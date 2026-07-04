import java.util.Arrays;

public class BalanceCircularArray {

    static class Result {
        int[] finalBalance;
        int moves;

        Result(int[] finalBalance, int moves) {
            this.finalBalance = finalBalance;
            this.moves = moves;
        }
    }

    public static Result solve(int[] balance) {
        int n = balance.length;
        int total = 0;
        int negIndex = -1;

        // Find total balance and the negative index
        for (int i = 0; i < n; i++) {
            total += balance[i]; //2
            if (balance[i] < 0) {
                negIndex = i; //2
            }
        }

        // If total balance is negative, impossible
        if (total < 0) {
            return new Result(balance, -1);
        }

        int moves = 0;

        // While the negative balance is not fixed
        while (balance[negIndex] < 0) {

            // Check left neighbor
            int left = (negIndex - 1 + n) % n;
            if (balance[left] > 0) {
                balance[left]--;
                balance[negIndex]++;
                moves++;
                continue;
            }

            // Check right neighbor
            int right = (negIndex + 1) % n;
            if (balance[right] > 0) {
                balance[right]--;
                balance[negIndex]++;
                moves++;
            }
        }

        return new Result(balance, moves);
    }

    public static void main(String[] args) {
        int[] balance = {5, -1, -4};

        Result result = solve(balance);

        System.out.println("Final Balance: " + Arrays.toString(result.finalBalance));
        System.out.println("Moves: " + result.moves);
    }
}
