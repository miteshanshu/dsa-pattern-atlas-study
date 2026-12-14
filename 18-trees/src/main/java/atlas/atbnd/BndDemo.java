package atlas.atbnd;

import java.util.List;

/** The 18.16 lesson: the boundary of one tree, and the two problems. */
public final class BndDemo {

    private BndDemo() {
    }

    private static BndNode lesson() {
        return new BndNode(1,
                new BndNode(2, new BndNode(4), new BndNode(5)),
                new BndNode(3, null, new BndNode(6)));
    }

    public static void main(String[] args) {
        Boundary walk = new Boundary();
        List<Integer> edge = walk.boundary(lesson());
        System.out.println("lesson: boundary " + edge + " lefts " + walk.lefts() + " leaves " + walk.leaves() + " rights " + walk.rights());
        System.out.println("199 first -> " + Q199.rightSideView(BndOracle.fromSlots(new Integer[] {1, 2, 3, null, 5, null, 4})));
        System.out.println("199 second -> " + Q199.rightSideView(BndOracle.fromSlots(new Integer[] {1, 2, 3, 4, null, null, null, 5})));
        System.out.println("199 third -> " + Q199.rightSideView(BndOracle.fromSlots(new Integer[] {1, null, 3})));
        System.out.println("199 empty -> " + Q199.rightSideView(null));
        System.out.println("513 first -> " + Q513.findBottomLeftValue(BndOracle.fromSlots(new Integer[] {2, 1, 3})));
        System.out.println("513 second -> " + Q513.findBottomLeftValue(BndOracle.fromSlots(new Integer[] {1, 2, 3, 4, null, 5, 6, null, null, null, null, 7})));
        System.out.println("oracle -> boundary " + BndOracle.boundary(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " right view " + BndOracle.rightView(new Integer[] {1, 2, 3, null, 5, null, 4})
                + " bottom left " + BndOracle.bottomLeft(new Integer[] {1, 2, 3, 4, null, 5, 6, null, null, null, null, 7}));
    }
}
