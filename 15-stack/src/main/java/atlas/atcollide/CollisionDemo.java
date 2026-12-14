package atlas.atcollide;

import java.util.Arrays;

/** Prints the asteroid row's lesson, its shapes and the official examples of both practice problems. */
public final class CollisionDemo {
    private CollisionDemo() {
    }

    public static void main(String[] args) {
        int[] lesson = {5, 10, -5};
        CollisionResult brute = AsteroidCollision.brute(lesson);
        CollisionResult stack = AsteroidCollision.stack(lesson);
        System.out.println("lesson " + Arrays.toString(lesson));
        System.out.println("brute  keeps " + brute.text() + " reads " + brute.reads());
        System.out.println("stack  keeps " + stack.text() + " reads " + stack.reads() + " pushes "
                + stack.pushes() + " pops " + stack.pops() + " destroyed " + stack.destroyed()
                + " waiting " + stack.waiting());
        System.out.println("equal  keeps " + AsteroidCollision.stack(new int[] {8, -8}).text());
        System.out.println("left   keeps " + AsteroidCollision.stack(new int[] {-3, -4}).text());
        System.out.println("small  keeps " + AsteroidCollision.stack(new int[] {1, -5}).text());
        System.out.println("1209 first gives " + Q1209.removeDuplicates("abcd", 2)
                + ", second gives " + Q1209.removeDuplicates("deeedbbcccbdaa", 3)
                + ", third gives " + Q1209.removeDuplicates("pbbcggttciiippooaais", 2));
        System.out.println("1598 first gives " + Q1598.minOperations(new String[] {"d1/", "d2/", "../", "d21/", "./"})
                + ", second gives " + Q1598.minOperations(new String[] {"d1/", "d2/", "./", "d3/", "../", "d31/"})
                + ", third gives " + Q1598.minOperations(new String[] {"d1/", "../", "../", "../"}));
    }
}
