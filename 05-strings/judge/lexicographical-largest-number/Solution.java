import java.util.Arrays;
import java.util.Objects;

class Solution {

    public String largestNumber(int[] numbers) {
        Objects.requireNonNull(numbers, "numbers");
        String[] parts = new String[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) throw new IllegalArgumentException("negative number");
            parts[i] = Integer.toString(numbers[i]);
        }
        if (parts.length == 0) return "";
        // Compare the result of the pair, not each number or each string alone.
        Arrays.sort(parts, (a, b) -> (b + a).compareTo(a + b));
        if (parts[0].equals("0")) return "0";
        return String.join("", parts);
    }
}
