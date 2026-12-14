package atlas.hanoi;

/** Prints actual results of the Hanoi class and the official examples of the practice problems. */
public final class HanoiDemo {
    private HanoiDemo() { }

    public static void main(String[] args) {
        System.out.println("hanoi 3 " + Hanoi.moves(3, 'A', 'C', 'B') + " calls=" + Hanoi.callsByRunning(3));
        System.out.println("hanoi 2 " + Hanoi.moves(2, 'A', 'C', 'B'));
        System.out.println("hanoi 1 " + Hanoi.moves(1, 'A', 'C', 'B') + " calls=" + Hanoi.callsByRunning(1));
        System.out.println("hanoi 0 " + Hanoi.moves(0, 'A', 'C', 'B') + " calls=" + Hanoi.callsByRunning(0));
        System.out.println("moves(10)=" + Hanoi.moveCount(10) + " calls(10)=" + Hanoi.callCount(10) + " moves(62)=" + Hanoi.moveCount(62));
        KthCharacterOne one = new KthCharacterOne();
        System.out.println("3304 example1 answer=" + one.kthCharacter(5) + " calls=" + one.calls(5));
        System.out.println("3304 example2 answer=" + one.kthCharacter(10));
        KthCharacterTwo two = new KthCharacterTwo();
        System.out.println("3307 example1 answer=" + two.kthCharacter(5, new int[] {0, 0, 0}));
        System.out.println("3307 example2 answer=" + two.kthCharacter(10, new int[] {0, 1, 0, 1}) + " calls=" + two.calls(10, new int[] {0, 1, 0, 1}));
        EliminationGame e = new EliminationGame();
        System.out.println("390 example1 answer=" + e.lastRemaining(9) + " calls=" + e.calls(9));
        System.out.println("390 example2 answer=" + e.lastRemaining(1));
    }
}
