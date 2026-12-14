package atlas.atbst;

import java.util.Arrays;

/** Prints the ninth row's counters: what the two answers cost and what each problem answers. */
public final class FloorDemo {

    private FloorDemo() {
    }

    public static void main(String[] args) {
        BstFloorCeil search = new BstFloorCeil();
        BstNode lesson = new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
        for (int target : new int[] {45, 40, 10, 90}) {
            search.reset();
            Integer low = search.floor(lesson, target);
            int lowSteps = search.steps();
            System.out.println("lesson floor " + target + " value " + show(low) + " steps " + lowSteps
                    + " path " + Arrays.toString(search.visited()));
            search.reset();
            Integer high = search.ceil(lesson, target);
            System.out.println("lesson ceil " + target + " value " + show(high) + " steps " + search.steps()
                    + " path " + Arrays.toString(search.visited()));
        }
        System.out.println("lesson both 45 " + search.both(lesson, 45));
        search.reset();
        System.out.println("recursive floor 45 value " + show(search.floorRecursive(lesson, 45, null))
                + " steps " + search.steps());
        search.reset();
        System.out.println("recursive ceil 45 value " + show(search.ceilRecursive(lesson, 45, null))
                + " steps " + search.steps());
        search.reset();
        System.out.println("empty floor 45 " + show(search.floor(null, 45)) + " steps " + search.steps());
        System.out.println("empty both 45 " + search.both(null, 45));

        System.out.println("34 first " + Arrays.toString(Q34.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 8)));
        System.out.println("34 second " + Arrays.toString(Q34.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 6)));
        System.out.println("34 empty " + Arrays.toString(Q34.searchRange(new int[] {}, 0)));
        System.out.println("35 first " + Q35.searchInsert(new int[] {1, 3, 5, 6}, 5));
        System.out.println("35 second " + Q35.searchInsert(new int[] {1, 3, 5, 6}, 2));
        System.out.println("35 third " + Q35.searchInsert(new int[] {1, 3, 5, 6}, 7));
    }

    private static String show(Integer value) {
        return value == null ? "none" : value.toString();
    }
}
