package atlas.recurrence;

import atlas.recurrence.RecurrenceTrees.Shape;
import atlas.trees.TreeBuild;

/** Prints actual results of the lesson classes and the official examples of the practice problems. */
public final class RecurrenceDemo {
    private RecurrenceDemo() { }

    public static void main(String[] args) {
        System.out.println("lesson LINEAR 5 " + RecurrenceTrees.profile(Shape.LINEAR, 5));
        System.out.println("lesson HALVING 16 " + RecurrenceTrees.profile(Shape.HALVING, 16));
        System.out.println("lesson SPLIT 8 " + RecurrenceTrees.profile(Shape.SPLIT, 8));
        System.out.println("lesson SPLIT 6 " + RecurrenceTrees.profile(Shape.SPLIT, 6));
        System.out.println("lesson FIBONACCI 5 " + RecurrenceTrees.profile(Shape.FIBONACCI, 5));
        System.out.println("lesson NESTED 5 " + RecurrenceTrees.profile(Shape.NESTED, 5));
        System.out.println("lesson FIBONACCI 30 calls=" + RecurrenceTrees.profile(Shape.FIBONACCI, 30).calls());
        System.out.println("101 example1 answer=" + new SymmetricTree().isSymmetric(TreeBuild.fromLevelOrder(1, 2, 2, 3, 4, 4, 3)));
        System.out.println("101 example2 answer=" + new SymmetricTree().isSymmetric(TreeBuild.fromLevelOrder(1, 2, 2, null, 3, null, 3)));
        System.out.println("222 example1 answer=" + new CountCompleteNodes().countNodes(TreeBuild.fromLevelOrder(1, 2, 3, 4, 5, 6)));
        System.out.println("222 example2 answer=" + new CountCompleteNodes().countNodes(null));
        System.out.println("222 example3 answer=" + new CountCompleteNodes().countNodes(TreeBuild.fromLevelOrder(1)));
        System.out.println("761 example1 answer=" + new SpecialBinary().makeLargestSpecial("11011000"));
        System.out.println("761 example2 answer=" + new SpecialBinary().makeLargestSpecial("10"));
    }
}
