package atlas.cycremove;

import java.util.Arrays;

public final class RemoveDemo {
    private RemoveDemo() {
    }

    public static void main(String[] args) {
        int[] values = {3, 2, 0, -4};
        LoopRemover remover = new LoopRemover();
        for (int position = 0; position < values.length; position++) {
            remover.reset();
            RmNode chain = RmNodeArray.withCycle(values, position);
            RmNode entry = remover.removeByEntry(chain);
            System.out.println("loop at " + position + " entry=" + entry.value + " writes=" + remover.writes()
                    + " walk=" + remover.walkSteps() + " after=" + Arrays.toString(RmNodeArray.toArray(chain, 10))
                    + " hasCycle=" + remover.hasCycle(chain));
        }
        remover.reset();
        RmNode byLength = RmNodeArray.withCycle(values, 1);
        RmNode tail = remover.removeByLoopLength(byLength);
        System.out.println("by length tail=" + tail.value + " writes=" + remover.writes() + " walk=" + remover.walkSteps()
                + " after=" + Arrays.toString(RmNodeArray.toArray(byLength, 10)));
        remover.reset();
        RmNode straight = RmNodeArray.of(values);
        System.out.println("straight remove -> " + (remover.removeByEntry(straight) == null ? "none" : "wrong")
                + " writes=" + remover.writes() + " after=" + Arrays.toString(RmNodeArray.toArray(straight, 10)));
        CopyRandom138.Node head = randomList();
        CopyRandom138.Node copy = CopyRandom138.copyRandomList(head);
        System.out.println("138 copy values=" + valuesOf(copy) + " randoms=" + randomsOf(copy)
                + " sameNode=" + (copy == head) + " sharedNodes=" + sharesNodes(head, copy));
        RmNode gcdChain = RmNodeArray.of(18, 6, 10, 3);
        System.out.println("2807 [18, 6, 10, 3] -> " + Arrays.toString(RmNodeArray.toArray(InsertGcd2807.insertGreatestCommonDivisors(gcdChain), 20)));
        RmNode single = RmNodeArray.of(7);
        System.out.println("2807 [7] -> " + Arrays.toString(RmNodeArray.toArray(InsertGcd2807.insertGreatestCommonDivisors(single), 20)));
        System.out.println("agreement=" + agreement(200));
    }

    private static CopyRandom138.Node randomList() {
        int[] vals = {7, 13, 11, 10, 1};
        int[] randoms = {-1, 0, 4, 2, 0};
        CopyRandom138.Node[] nodes = new CopyRandom138.Node[vals.length];
        for (int i = 0; i < vals.length; i++) nodes[i] = new CopyRandom138.Node(vals[i]);
        for (int i = 0; i < vals.length; i++) {
            if (i + 1 < vals.length) nodes[i].next = nodes[i + 1];
            nodes[i].random = randoms[i] < 0 ? null : nodes[randoms[i]];
        }
        return nodes[0];
    }

    private static String valuesOf(CopyRandom138.Node head) {
        StringBuilder out = new StringBuilder("[");
        for (CopyRandom138.Node node = head; node != null; node = node.next) {
            if (out.length() > 1) out.append(", ");
            out.append(node.value);
        }
        return out.append(']').toString();
    }

    private static String randomsOf(CopyRandom138.Node head) {
        java.util.List<CopyRandom138.Node> order = new java.util.ArrayList<>();
        for (CopyRandom138.Node node = head; node != null; node = node.next) order.add(node);
        StringBuilder out = new StringBuilder("[");
        for (CopyRandom138.Node node : order) {
            if (out.length() > 1) out.append(", ");
            out.append(node.random == null ? "null" : String.valueOf(order.indexOf(node.random)));
        }
        return out.append(']').toString();
    }

    private static boolean sharesNodes(CopyRandom138.Node original, CopyRandom138.Node copy) {
        java.util.Set<CopyRandom138.Node> originals = java.util.Collections.newSetFromMap(new java.util.IdentityHashMap<>());
        for (CopyRandom138.Node node = original; node != null; node = node.next) originals.add(node);
        for (CopyRandom138.Node node = copy; node != null; node = node.next) {
            if (originals.contains(node)) return true;
            if (node.random != null && originals.contains(node.random)) return true;
        }
        return false;
    }

    private static int agreement(int rounds) {
        java.util.Random random = new java.util.Random(1412L);
        LoopRemover remover = new LoopRemover();
        int agree = 0;
        for (int r = 0; r < rounds; r++) {
            int n = 1 + random.nextInt(8);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = random.nextInt(20);
            int position = random.nextInt(n + 1) - 1;
            remover.reset();
            RmNode chain = RmNodeArray.withCycle(values, position);
            RmNode entry = remover.removeByEntry(chain);
            if ((entry == null ? -1 : entry.value) == LoopOracle.entryValue(values, position)) agree++;
            if (Arrays.equals(RmNodeArray.toArray(chain, n + 5), LoopOracle.afterRemoval(values, position))) agree++;
            if (remover.writes() == (position >= 0 ? 1 : 0)) agree++;
            remover.reset();
            RmNode other = RmNodeArray.withCycle(values, position);
            RmNode byLengthEntry = remover.removeByLoopLength(other);
            if ((byLengthEntry == null ? -1 : byLengthEntry.value) == LoopOracle.entryValue(values, position)) agree++;
            if (Arrays.equals(RmNodeArray.toArray(other, n + 5), LoopOracle.afterRemoval(values, position))) agree++;
        }
        return agree;
    }
}
