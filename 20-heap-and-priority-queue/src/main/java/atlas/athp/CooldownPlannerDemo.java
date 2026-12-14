package atlas.athp;

/** Runs the cooldown readings and prints what each counted. */
public final class CooldownPlannerDemo {

    private CooldownPlannerDemo() {
    }

    public static void main(String[] args) {
        show("three and three n2", "AAABBB", 2);
        show("three and three n3", "AAABBB", 3);
        show("six mixed n1", "ACABDB", 1);
        show("single n2", "A", 2);
        show("five distinct n100", "ABCDE", 100);
        show("heavy single n2", "AAAAA", 2);
        thousand();
        System.out.println("621 first " + Q621.leastInterval("AAABBB".toCharArray(), 2));
        System.out.println("621 second " + Q621.leastInterval("ACABDB".toCharArray(), 1));
        System.out.println("621 third " + Q621.leastInterval("AAABBB".toCharArray(), 3));
        System.out.println("1953 first " + Q1953.numberOfWeeks(new int[] {1, 2, 3}));
        System.out.println("1953 second " + Q1953.numberOfWeeks(new int[] {5, 2, 1}));
        System.out.println("1953 third " + Q1953.numberOfWeeks(new int[] {5, 5, 5}));
        System.out.println("1953 fourth " + Q1953.numberOfWeeks(new int[] {1}));
    }

    private static void show(String name, String labels, int n) {
        CooldownPlanner.Run run = CooldownPlanner.byHeap(labels.toCharArray(), n);
        System.out.println(name + " plan " + run.plan()
                + " intervals " + run.intervals() + " idles " + run.idles()
                + " pops " + run.pops() + " waits " + run.waits() + " releases " + run.releases()
                + " formula " + CooldownPlanner.byFormula(labels.toCharArray(), n));
    }

    private static void thousand() {
        char[] tasks = new char[1000];
        int[] counts = new int[26];
        for (int i = 0; i < tasks.length; i++) {
            tasks[i] = (char) ('A' + i % 26);
            counts[i % 26]++;
        }
        CooldownPlanner.Run run = CooldownPlanner.byHeap(tasks, 7);
        System.out.println("thousand intervals " + run.intervals() + " idles " + run.idles()
                + " pops " + run.pops() + " waits " + run.waits() + " releases " + run.releases()
                + " plan length " + run.plan().length()
                + " placements " + placements(run.plan())
                + " formula " + CooldownPlanner.byFormula(tasks, 7)
                + " counts agree " + countsAgree(run.plan(), counts)
                + " gap respected " + gapRespected(run.plan(), 7));
    }

    private static int placements(String plan) {
        int placed = 0;
        for (int i = 0; i < plan.length(); i++) {
            if (plan.charAt(i) != '-') {
                placed++;
            }
        }
        return placed;
    }

    private static boolean countsAgree(String plan, int[] counts) {
        int[] seen = new int[26];
        for (int i = 0; i < plan.length(); i++) {
            if (plan.charAt(i) != '-') {
                seen[plan.charAt(i) - 'A']++;
            }
        }
        return java.util.Arrays.equals(counts, seen);
    }

    private static boolean gapRespected(String plan, int n) {
        for (int i = 0; i < plan.length(); i++) {
            if (plan.charAt(i) == '-') {
                continue;
            }
            for (int j = i + 1; j <= Math.min(i + n, plan.length() - 1); j++) {
                if (plan.charAt(j) == plan.charAt(i)) {
                    return false;
                }
            }
        }
        return true;
    }
}
