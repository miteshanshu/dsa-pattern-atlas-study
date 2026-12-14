package atlas.kpartition;

import java.util.Random;

/** Prints the lesson's counters and the official examples of problems 2206, 1986 and 1815. */
public final class KPartitionDemo {
    public static void main(String[] args) {
        int[] mixed = {4, 3, 2, 3, 5, 2, 1};
        int[] fours = {4, 4, 4, 4, 4, 4, 4};
        int[] rejected = {1, 2, 3, 4};
        show("4,3,2,3,5,2,1 k=4", mixed, 4);
        show("4x7 k=4", fours, 4);
        KPartition none = new KPartition();
        System.out.println("1,2,3,4 k=3 -> " + none.pruned(rejected, 3) + " calls=" + none.calls());

        int[] sample = {2, 2, 2, 2, 2, 2, 2, 2};
        show("2x8 k=4", sample, 4);
        int[] tight = {3, 3, 3, 3, 3, 3};
        show("3x6 k=3", tight, 3);

        Random random = new Random(4077);
        int agree = 0;
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(7);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = 1 + random.nextInt(5);
            }
            int k = 2 + random.nextInt(3);
            KPartition run = new KPartition();
            boolean walked = run.pruned(nums, k);
            boolean reference = PartitionOracle.bitmask(nums, k);
            boolean slow = PartitionOracle.brute(nums, k);
            if (walked != reference || reference != slow) {
                throw new IllegalStateException("disagree " + java.util.Arrays.toString(nums) + " k=" + k);
            }
            agree++;
        }
        System.out.println("oracle agreement=" + agree);

        EqualPairs2206 pairs = new EqualPairs2206();
        System.out.println("2206 -> " + pairs.divideArray(new int[]{3, 2, 3, 2, 2, 2}) + " " + pairs.divideArray(new int[]{1, 2, 3, 4}));
        WorkSessions1986 sessions = new WorkSessions1986();
        System.out.println("1986 -> " + sessions.minSessions(new int[]{1, 2, 3}, 3) + " " + sessions.minSessions(new int[]{3, 1, 3, 1, 1}, 8) + " " + sessions.minSessions(new int[]{1, 2, 3, 4, 5}, 15));
        FreshDonuts1815 donuts = new FreshDonuts1815();
        System.out.println("1815 -> " + donuts.maxHappyGroups(3, new int[]{1, 2, 3, 4, 5, 6}) + " " + donuts.maxHappyGroups(4, new int[]{1, 3, 2, 5, 2, 2, 1, 6}));
    }

    private static void show(String label, int[] nums, int k) {
        KPartition plain = new KPartition();
        boolean walked = plain.plain(nums, k);
        System.out.println(label + " plain exists=" + walked + " calls=" + plain.calls() + " placements=" + plain.placements() + " refused=" + plain.refused() + " depth=" + plain.deepest());
        KPartition pruned = new KPartition();
        boolean again = pruned.pruned(nums, k);
        System.out.println(label + " pruned exists=" + again + " calls=" + pruned.calls() + " placements=" + pruned.placements() + " refused=" + pruned.refused() + " pruned=" + pruned.pruned() + " depth=" + pruned.deepest());
    }
}
