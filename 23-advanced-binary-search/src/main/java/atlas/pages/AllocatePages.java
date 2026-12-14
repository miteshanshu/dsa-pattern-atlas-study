package atlas.pages;

/**
 * Binary search over a capacity with a greedy feasibility test.
 *
 * <p>The answer is the smallest page limit that still fits every book into the given number of students. A
 * limit is feasible when a single pass hands the books out in order, filling each student until the next book
 * would go over, which is the cheapest possible packing because the order is fixed: no student can be given a
 * book that an earlier student skipped. Feasibility only improves as the limit grows, so the smallest feasible
 * limit is found by halving the range between the largest book and the total of all pages.
 */
public final class AllocatePages {
    private AllocatePages() { }

    /**
     * Students needed when no student may take more than {@code limit} pages, or -1 when one book is already
     * larger than the limit.
     */
    public static int studentsNeeded(int[] books, long limit) {
        if (limit <= 0) {
            return -1;
        }
        int students = 1;
        long load = 0;
        for (int pages : books) {
            if (pages > limit) {
                return -1;
            }
            if (load + pages <= limit) {
                load += pages;
            } else {
                students++;
                load = pages;
            }
        }
        return students;
    }

    /** Whether the books fit into {@code students} students when no student may take more than the limit. */
    public static boolean feasible(int[] books, int students, long limit) {
        int needed = studentsNeeded(books, limit);
        return needed > 0 && needed <= students;
    }

    /**
     * Smallest limit that fits every book into {@code students} contiguous groups, or -1 when the number of
     * students cannot cover the books.
     */
    public static long allocate(int[] books, int students) {
        if (books.length == 0 || students <= 0 || students > books.length) {
            return -1;
        }
        long low = 0;
        long high = 0;
        for (int pages : books) {
            low = Math.max(low, pages);
            high += pages;
        }
        long answer = high;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (feasible(books, students, mid)) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }
}
