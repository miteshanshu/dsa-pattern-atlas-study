package atlas.atsub;

import java.util.Arrays;
import java.util.List;

/** Prints the lesson, the counters, the oracle and both problems' official examples. */
public final class SubDemo {

    private SubDemo() {
    }

    public static void main(String[] args) {
        int mask = 13;
        System.out.println("lesson: mask thirteen is one one zero one");
        List<Integer> submasks = SubWalk.submasks(mask);
        System.out.println("submasks " + submasks);
        System.out.println("counters " + SubWalk.counters(mask));
        System.out.println("oracle count " + SubOracle.submasks(mask).size()
                + " and the same values " + SubOracle.submasks(mask).containsAll(submasks)
                + " " + submasks.containsAll(SubOracle.submasks(mask)));
        System.out.println("473 first -> " + Q473.makesquare(new int[] {1, 1, 2, 2, 2}));
        System.out.println("473 second -> " + Q473.makesquare(new int[] {3, 3, 3, 3, 4}));
        System.out.println("1125 first -> " + Arrays.toString(Q1125.smallestSufficientTeam(
                new String[] {"java", "nodejs", "reactjs"},
                List.of(List.of("java"), List.of("nodejs"), List.of("nodejs", "reactjs")))));
        System.out.println("1125 second -> " + Arrays.toString(Q1125.smallestSufficientTeam(
                new String[] {"algorithms", "math", "java", "reactjs", "csharp", "aws"},
                List.of(List.of("algorithms", "math", "java"), List.of("algorithms", "math", "reactjs"),
                        List.of("java", "csharp", "aws"), List.of("reactjs", "csharp"),
                        List.of("csharp", "math"), List.of("aws", "java")))));
    }
}
