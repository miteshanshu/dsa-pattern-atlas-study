class NonnegativeCount {
    // Preconditions: nonnull nonnegative values. Counts nonempty ranges.
    static long atMost(int[] values, long budget) {
        if (budget < 0) return 0;
        int left = 0;
        long sum = 0, total = 0;
        for (int right = 0; right < values.length; right++) {
            sum += values[right];
            while (sum > budget) sum -= values[left++];
            total += (long) right - left + 1;
        }
        return total;
    }
}
