public class Solution extends GuessGame {
    public int guessNumber(int n) {
        long low = 1, high = n;
        while (low <= high) {
            int middle = (int) (low + (high - low) / 2);
            int relation = guess(middle);
            if (relation == 0) return middle;
            if (relation == 1) low = (long) middle + 1;
            else high = (long) middle - 1;
        }
        throw new IllegalStateException("official oracle must identify a value");
    }
}
