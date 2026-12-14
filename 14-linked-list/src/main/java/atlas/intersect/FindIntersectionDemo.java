package atlas.intersect;

/** Runs the lesson chains through both routes and prints what each route did. */
public final class FindIntersectionDemo {
    public static void main(String[] args) {
        IntersectionFinder finder = new IntersectionFinder();
        INode[] lesson = INodeList.join(new int[]{1, 2, 3, 4}, new int[]{5, 6}, new int[]{7, 8, 9});
        System.out.println("lesson chains first " + INodeList.text(lesson[0]) + " second " + INodeList.text(lesson[1]));
        INode aligned = finder.byAlignment(lesson[0], lesson[1]);
        System.out.println("alignment  answer=" + (aligned == null ? "null" : String.valueOf(aligned.value)) + " moves=" + finder.moves() + " comparisons=" + finder.comparisons());
        INode switched = finder.bySwitching(lesson[0], lesson[1]);
        System.out.println("switching  answer=" + (switched == null ? "null" : String.valueOf(switched.value)) + " moves=" + finder.moves() + " comparisons=" + finder.comparisons() + " switches=" + finder.switches());
        INode[] equal = INodeList.join(new int[]{1, 2}, new int[]{3, 4}, new int[]{5, 6});
        System.out.println("equal lengths alignment " + finder.byAlignment(equal[0], equal[1]).value + " moves=" + finder.moves() + " comparisons=" + finder.comparisons());
        System.out.println("equal lengths switching " + finder.bySwitching(equal[0], equal[1]).value + " moves=" + finder.moves() + " comparisons=" + finder.comparisons());
        INode[] apart = INodeList.join(new int[]{1, 2, 3}, new int[]{4, 5}, new int[]{});
        System.out.println("no shared node alignment " + finder.byAlignment(apart[0], apart[1]) + " moves=" + finder.moves());
        System.out.println("no shared node switching " + finder.bySwitching(apart[0], apart[1]) + " moves=" + finder.moves() + " switches=" + finder.switches());
        INode[] oneEmpty = {null, INodeList.of(1, 2)};
        System.out.println("empty first alignment " + finder.byAlignment(oneEmpty[0], oneEmpty[1]) + " moves=" + finder.moves());
        System.out.println("empty first switching " + finder.bySwitching(oneEmpty[0], oneEmpty[1]) + " moves=" + finder.moves());
        AddStrings415 add = new AddStrings415();
        System.out.println("415 example one " + add.addStrings("11", "123") + " steps=" + add.steps());
        System.out.println("415 example two " + add.addStrings("456", "77") + " steps=" + add.steps());
        System.out.println("415 example three " + add.addStrings("0", "0") + " steps=" + add.steps());
        BackspaceCompare844 back = new BackspaceCompare844();
        System.out.println("844 example one " + back.backspaceCompare("ab#c", "ad#c") + " steps=" + back.steps());
        System.out.println("844 example two " + back.backspaceCompare("ab##", "c#d#") + " steps=" + back.steps());
        System.out.println("844 example three " + back.backspaceCompare("a#c", "b") + " steps=" + back.steps());
    }
}
