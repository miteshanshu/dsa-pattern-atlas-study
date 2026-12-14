package atlas.cyc;

public final class HappyNumber202 {
    private HappyNumber202() {
    }

    public static boolean isHappy(int n) {
        int slow = n;
        int fast = n;
        while (true) {
            slow = squareSum(slow);
            fast = squareSum(squareSum(fast));
            if (slow == fast) break;
        }
        return slow == 1;
    }

    public static int squareSum(int n) {
        int total = 0;
        while (n > 0) {
            int digit = n % 10;
            total += digit * digit;
            n /= 10;
        }
        return total;
    }

    public static int stepsToCycle(int n) {
        int slow = n;
        int fast = n;
        int steps = 0;
        while (true) {
            slow = squareSum(slow);
            fast = squareSum(squareSum(fast));
            steps++;
            if (slow == fast) return steps;
        }
    }
}
