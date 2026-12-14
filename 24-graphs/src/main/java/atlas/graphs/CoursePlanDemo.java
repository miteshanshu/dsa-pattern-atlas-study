package atlas.graphs;

import java.util.Arrays;
import java.util.List;

/** Prints the row's lesson and both practice problems. */
public final class CoursePlanDemo {
    private CoursePlanDemo() {
    }

    public static void main(String[] args) {
        int[][] chain = {{1, 0}, {2, 1}};
        int[][] loop = {{1, 0}, {0, 1}};
        System.out.println("chain can finish: " + CoursePlan.canFinish(3, chain));
        System.out.println("chain terms: " + CoursePlan.terms(3, chain));
        System.out.println("chain stuck: " + Arrays.toString(CoursePlan.stuck(3, chain)));
        System.out.println("loop can finish: " + CoursePlan.canFinish(2, loop));
        System.out.println("loop terms: " + CoursePlan.terms(2, loop));
        System.out.println("loop stuck: " + Arrays.toString(CoursePlan.stuck(2, loop)));
        System.out.println("q2115 first: " + Q2115.findAllRecipes(
                new String[] {"bread"}, List.of(List.of("yeast", "flour")),
                new String[] {"yeast", "flour", "corn"}));
        System.out.println("q2115 second: " + Q2115.findAllRecipes(
                new String[] {"bread", "sandwich"},
                List.of(List.of("yeast", "flour"), List.of("bread", "meat")),
                new String[] {"yeast", "flour", "meat"}));
        System.out.println("q2050 first: " + Q2050.minimumTime(3,
                new int[][] {{1, 3}, {2, 3}}, new int[] {3, 2, 5}));
        System.out.println("q2050 second: " + Q2050.minimumTime(5,
                new int[][] {{1, 5}, {2, 5}, {3, 5}, {3, 4}, {4, 5}}, new int[] {1, 2, 3, 4, 5}));
    }
}
