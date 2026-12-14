package atlas.atbst;

import java.util.Arrays;

/** Prints the tenth row's counters: what each neighbour costs and what each problem answers. */
public final class SuccessorDemo {

    private SuccessorDemo() {
    }

    public static void main(String[] args) {
        BstSuccessor search = new BstSuccessor();
        BstNode lesson = new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
        for (int value : new int[] {50, 40, 20, 80, 45}) {
            search.reset();
            Integer next = search.successor(lesson, value);
            int nextSteps = search.steps();
            System.out.println("lesson successor " + value + " value " + show(next) + " steps " + nextSteps
                    + " path " + Arrays.toString(search.visited()));
            search.reset();
            Integer previous = search.predecessor(lesson, value);
            System.out.println("lesson predecessor " + value + " value " + show(previous) + " steps " + search.steps());
        }
        System.out.println("lesson both 40 " + search.both(lesson, 40));
        System.out.println("lesson both 50 " + search.both(lesson, 50));
        search.reset();
        System.out.println("empty successor 50 " + show(search.successor(null, 50)) + " steps " + search.steps());
        System.out.println("empty both 50 " + search.both(null, 50));

        System.out.println("744 first " + Q744.nextGreatestLetter(new char[] {'c', 'f', 'j'}, 'a'));
        System.out.println("744 second " + Q744.nextGreatestLetter(new char[] {'c', 'f', 'j'}, 'c'));
        System.out.println("744 third " + Q744.nextGreatestLetter(new char[] {'x', 'x', 'y', 'y'}, 'z'));
        System.out.println("1315 first " + Q1315.sumEvenGrandparent(BstNode.fromQueue(
                new Integer[] {6, 7, 8, 2, 7, 1, 3, 9, null, 1, 4, null, null, null, 5})));
    }

    private static String show(Integer value) {
        return value == null ? "none" : value.toString();
    }
}
