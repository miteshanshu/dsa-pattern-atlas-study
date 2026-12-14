package atlas.pages;

/** Prints the row's lesson, the greedy count and both practice answers. */
public final class AllocateDemo {
    private AllocateDemo() { }

    public static void main(String[] args) {
        int[] books = {12, 34, 67, 90};
        System.out.println("allocate " + AllocatePages.allocate(books, 2)
                + " then " + AllocatePages.allocate(books, 3));
        System.out.println("needed " + AllocatePages.studentsNeeded(books, 113) + " at 113");

        System.out.println("q1760 " + Q1760.minimumSize(new int[] {9}, 2)
                + " then " + Q1760.minimumSize(new int[] {2, 4, 8, 2}, 4));

        System.out.println("q2560 " + Q2560.minCapability(new int[] {2, 3, 5, 9}, 2)
                + " then " + Q2560.minCapability(new int[] {2, 7, 9, 3, 1}, 2));
    }
}
