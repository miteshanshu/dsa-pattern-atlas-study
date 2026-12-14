package atlas.load;

import java.util.Arrays;

/** Prints every number the chapter 23.06 pages quote. */
public final class LoadDemo {

    private LoadDemo() {
    }

    public static void main(String[] args) {
        int[] books = {10, 20, 30, 40, 50};
        System.out.println("books " + Arrays.toString(books));
        System.out.println("containers at 60: " + Loads.containersNeeded(books, 60));
        System.out.println("load for 3: " + Loads.minimiseMaximumLoad(books, 3));
        System.out.println("load for 2: " + Loads.minimiseMaximumLoad(books, 2));
        System.out.println("q2439 first: " + Q2439.minimizeMax(new int[] {3, 7, 1, 6}));
        System.out.println("q2439 second: " + Q2439.minimizeMax(new int[] {10, 1}));
        System.out.println("q2616 first: " + Q2616.minimizeMax(new int[] {10, 1, 2, 7, 1, 3}, 2));
        System.out.println("q2616 second: " + Q2616.minimizeMax(new int[] {4, 2, 1, 2}, 1));
    }
}
