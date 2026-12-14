package atlas.cycstart;

import java.util.Arrays;

public final class EntryDemo {
    private EntryDemo() {
    }

    public static void main(String[] args) {
        int[] values = {3, 2, 0, -4};
        CycleFinder finder = new CycleFinder();
        finder.reset();
        EntryNode straight = EntryNodeArray.of(values);
        System.out.println("list A " + Arrays.toString(EntryNodeArray.toArray(straight, 10)) + " hasCycle=" + finder.hasCycle(straight)
                + " tortoise=" + finder.tortoiseSteps() + " hare=" + finder.hareSteps() + " tests=" + finder.tests());
        for (int position = 0; position < values.length; position++) {
            finder.reset();
            EntryNode chain = EntryNodeArray.withCycle(values, position);
            boolean has = finder.hasCycle(chain);
            System.out.println("loop at " + position + " hasCycle=" + has + " tortoise=" + finder.tortoiseSteps() + " hare=" + finder.hareSteps());
            finder.reset();
            EntryNode entry = finder.cycleStart(EntryNodeArray.withCycle(values, position));
            System.out.println("entry -> " + entry.value + " secondPhase=" + finder.secondPhaseSteps() + " length=" + finder.cycleLength(EntryNodeArray.withCycle(values, position))
                    + " tail=" + finder.tailLength(EntryNodeArray.withCycle(values, position)));
        }
        finder.reset();
        System.out.println("entry straight -> " + (finder.cycleStart(straight) == null ? "none" : "wrong"));
        for (int n = 2; n <= 10; n += 2) {
            System.out.println("1806 n=" + n + " -> " + ReinitPermutation1806.reinitializePermutation(n));
        }
        int[][] favs = {{2, 2, 1, 2}, {1, 2, 0}, {3, 0, 1, 4, 1}};
        for (int[] fav : favs) {
            System.out.println("2127 " + Arrays.toString(fav) + " -> " + MaxInvitations2127.maximumInvitations(fav));
        }
        System.out.println("oracle agreement=" + agreement(300));
    }

    private static int agreement(int rounds) {
        java.util.Random random = new java.util.Random(1411L);
        CycleFinder finder = new CycleFinder();
        int agree = 0;
        for (int r = 0; r < rounds; r++) {
            int n = 1 + random.nextInt(8);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = random.nextInt(20);
            int position = random.nextInt(n + 1) - 1;
            finder.reset();
            if (finder.hasCycle(EntryNodeArray.withCycle(values, position)) == CycleOracle.hasCycle(values, position)) agree++;
            finder.reset();
            EntryNode entry = finder.cycleStart(EntryNodeArray.withCycle(values, position));
            if ((entry == null ? -1 : entry.value) == CycleOracle.entryValue(values, position)) agree++;
            finder.reset();
            if (finder.cycleLength(EntryNodeArray.withCycle(values, position)) == CycleOracle.cycleLength(values, position)) agree++;
            finder.reset();
            if (finder.tailLength(EntryNodeArray.withCycle(values, position)) == CycleOracle.tailLength(values, position)) agree++;
        }
        return agree;
    }
}
