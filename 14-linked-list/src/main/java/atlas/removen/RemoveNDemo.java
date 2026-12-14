package atlas.removen;

/** Runs the lesson chain through every route and prints what each route did. */
public final class RemoveNDemo {
    public static void main(String[] args) {
        GapRemover remover = new GapRemover();
        RNode lesson = RNodeList.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        System.out.println("lesson chain " + RNodeList.text(lesson) + " remove the third from the end");
        RNode twoPass = remover.removeTwoPass(GapRemover.copyOf(lesson), 3);
        System.out.println("two pass  " + RNodeList.text(twoPass) + " moves=" + remover.moves() + " writes=" + remover.writes() + " passes=" + remover.passes());
        RNode gap = remover.removeGap(GapRemover.copyOf(lesson), 3);
        System.out.println("gap       " + RNodeList.text(gap) + " moves=" + remover.moves() + " writes=" + remover.writes() + " passes=" + remover.passes());
        RNode byValues = remover.removeByValues(lesson, 3);
        System.out.println("by values " + RNodeList.text(byValues) + " moves=" + remover.moves() + " writes=" + remover.writes() + " passes=" + remover.passes());
        RNode head = remover.removeGap(RNodeList.of(1, 2, 3), 3);
        System.out.println("head removal [1, 2, 3] n=3 gap " + RNodeList.text(head) + " moves=" + remover.moves() + " writes=" + remover.writes());
        RNode tail = remover.removeGap(RNodeList.of(1, 2, 3, 4), 1);
        System.out.println("tail removal [1, 2, 3, 4] n=1 gap " + RNodeList.text(tail) + " moves=" + remover.moves() + " writes=" + remover.writes());
        RNode single = remover.removeGap(RNodeList.of(7), 1);
        System.out.println("single node [7] n=1 gap " + RNodeList.text(single) + " moves=" + remover.moves() + " writes=" + remover.writes());
        RNode duplicates = remover.removeGap(RNodeList.of(1, 2, 1, 2, 1), 2);
        System.out.println("duplicates [1, 2, 1, 2, 1] n=2 gap " + RNodeList.text(duplicates) + " moves=" + remover.moves() + " writes=" + remover.writes());
        MaxSatisfied1052 sat = new MaxSatisfied1052();
        int one = sat.maxSatisfied(new int[]{1, 0, 1, 2, 1, 1, 7, 5}, new int[]{0, 1, 0, 1, 0, 1, 0, 1}, 3);
        System.out.println("1052 example one " + one + " windows=" + sat.windows());
        int two = sat.maxSatisfied(new int[]{1}, new int[]{0}, 1);
        System.out.println("1052 example two " + two + " windows=" + sat.windows());
        MinSwaps2134 swaps = new MinSwaps2134();
        int first = swaps.minSwaps(new int[]{0, 1, 0, 1, 1, 0, 0});
        System.out.println("2134 example one " + first + " windows=" + swaps.windows());
        int second = swaps.minSwaps(new int[]{0, 1, 1, 1, 0, 0, 1, 1, 0});
        System.out.println("2134 example two " + second + " windows=" + swaps.windows());
        int third = swaps.minSwaps(new int[]{1, 1, 0, 0, 1});
        System.out.println("2134 example three " + third + " windows=" + swaps.windows());
    }
}
