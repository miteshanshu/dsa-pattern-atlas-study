package atlas.cyc;

import java.util.Arrays;

public final class CycleDemo {
    private CycleDemo() {
    }

    public static void main(String[] args) {
        int[] values = {3, 1, 4, 1, 5};
        FloydDetector detector = new FloydDetector();
        detector.reset();
        CycNode straight = CycNodeArray.of(values);
        System.out.println("list A " + Arrays.toString(CycNodeArray.toArray(straight, 10)) + " hasCycle=" + detector.hasCycle(straight)
                + " tortoise=" + detector.tortoiseSteps() + " hare=" + detector.hareSteps() + " tests=" + detector.tests());
        detector.reset();
        CycNode loop = CycNodeArray.withCycle(values, 1);
        boolean found = detector.hasCycle(loop);
        System.out.println("loop at 1 hasCycle=" + found + " tortoise=" + detector.tortoiseSteps() + " hare=" + detector.hareSteps());
        detector.reset();
        CycNode start = detector.cycleStart(CycNodeArray.withCycle(values, 1));
        System.out.println("cycleStart -> " + start.value + " tortoise=" + detector.tortoiseSteps() + " hare=" + detector.hareSteps());
        detector.reset();
        System.out.println("cycleLength -> " + detector.cycleLength(CycNodeArray.withCycle(values, 1)) + " tests=" + detector.tests());
        detector.reset();
        System.out.println("cycleStart straight -> " + (detector.cycleStart(straight) == null ? "none" : "wrong"));
        for (int position = 0; position < 5; position++) {
            detector.reset();
            boolean has = detector.hasCycle(CycNodeArray.withCycle(values, position));
            System.out.println("loop at " + position + " hasCycle=" + has + " start=" + detector.cycleStart(CycNodeArray.withCycle(values, position)).value
                    + " length=" + detector.cycleLength(CycNodeArray.withCycle(values, position)));
        }
        System.out.println("happy 19 -> " + HappyNumber202.isHappy(19) + " steps=" + HappyNumber202.stepsToCycle(19));
        System.out.println("happy 2 -> " + HappyNumber202.isHappy(2) + " steps=" + HappyNumber202.stepsToCycle(2));
        System.out.println("happy 1 -> " + HappyNumber202.isHappy(1) + " steps=" + HappyNumber202.stepsToCycle(1));
        int[] nest = {5, 4, 0, 3, 1, 6, 2};
        System.out.println("565 -> " + ArrayNesting565.maxLength(nest) + " from0=" + ArrayNesting565.cycleLengthFrom(nest, 0)
                + " from1=" + ArrayNesting565.cycleLengthFrom(nest, 1));
        int[] bad = {1, 2, 2, 4};
        System.out.println("645 -> " + Arrays.toString(SetMismatch645.findErrorNums(bad)));
        System.out.println("645 second -> " + Arrays.toString(SetMismatch645.findErrorNums(new int[] {2, 2})));
        System.out.println("oracle agreement=" + agreement(300));
    }

    private static int agreement(int rounds) {
        java.util.Random random = new java.util.Random(1410L);
        FloydDetector detector = new FloydDetector();
        int agree = 0;
        for (int r = 0; r < rounds; r++) {
            int n = 1 + random.nextInt(8);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = random.nextInt(20);
            int position = random.nextInt(n + 1) - 1;
            detector.reset();
            boolean has = detector.hasCycle(CycNodeArray.withCycle(values, position));
            if (has == CycleOracle.hasCycle(values, position)) agree++;
            detector.reset();
            CycNode start = detector.cycleStart(CycNodeArray.withCycle(values, position));
            int want = CycleOracle.cycleStartValue(values, position);
            if ((start == null ? -1 : start.value) == want) agree++;
            detector.reset();
            if (detector.cycleLength(CycNodeArray.withCycle(values, position)) == CycleOracle.cycleLength(values, position)) agree++;
            if (HappyNumber202.isHappy(values[0] + 1) == isHappyBySet(values[0] + 1)) agree++;
        }
        return agree;
    }

    private static boolean isHappyBySet(int n) {
        java.util.Set<Integer> seen = new java.util.HashSet<>();
        while (n != 1 && seen.add(n)) n = HappyNumber202.squareSum(n);
        return n == 1;
    }
}
