package atlas.greedy;

import java.util.Random;

/** Prints the cases the jump-game row's ledger records. */
public final class JumpGameDemo {

    private JumpGameDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] lesson = {2, 3, 1, 1, 4};
        JumpGame.Run reached = JumpGame.canReach(lesson);
        System.out.println("lesson reached " + reached.reached() + " reach " + reached.reach()
                + " steps " + reached.steps() + " furthest " + JumpGame.furthestReach(lesson));

        int[] stuck = {3, 2, 1, 0, 4};
        JumpGame.Run blocked = JumpGame.canReach(stuck);
        System.out.println("a zero reached " + blocked.reached() + " reach " + blocked.reach()
                + " steps " + blocked.steps() + " search " + JumpGame.brute(stuck));

        System.out.println("one index reached " + JumpGame.canReach(new int[] {0}).reached()
                + " steps " + JumpGame.canReach(new int[] {0}).steps());

        System.out.println("a short first jump reached " + JumpGame.canReach(new int[] {0, 1}).reached());

        int[] allOnes = {1, 1, 1, 1, 1};
        System.out.println("all ones reached " + JumpGame.canReach(allOnes).reached()
                + " steps " + JumpGame.canReach(allOnes).steps());

        Random random = new Random(2107);
        int[] many = new int[1000];
        for (int i = 0; i < many.length; i++) {
            many[i] = 1 + random.nextInt(3);
        }
        JumpGame.Run thousand = JumpGame.canReach(many);
        System.out.println("thousand reached " + thousand.reached() + " reach " + thousand.reach()
                + " steps " + thousand.steps() + " search " + JumpGame.brute(many));

        System.out.println("55 first " + Q55.canJump(new int[] {2, 3, 1, 1, 4}));
        System.out.println("55 second " + Q55.canJump(new int[] {3, 2, 1, 0, 4}));

        System.out.println("1871 first " + Q1871.canReach("011010", 2, 3));
        System.out.println("1871 second " + Q1871.canReach("01101110", 2, 3));
        System.out.println("1871 third " + Q1871.canReach("0000", 1, 1) + " search " + Q1871.brute("0000", 1, 1));
    }
}
