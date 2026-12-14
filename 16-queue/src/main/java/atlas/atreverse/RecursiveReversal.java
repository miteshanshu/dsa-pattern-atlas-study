package atlas.atreverse;

/** Reverses a line by recursion: take the front, reverse the rest, then put the front at the back. */
public final class RecursiveReversal {
    private int depth;
    private int deepest;

    public void reverse(RingLine line) {
        if (line.isEmpty()) {
            return;
        }
        int front = line.dequeue();
        depth++;
        deepest = Math.max(deepest, depth);
        reverse(line);
        line.enqueue(front);
        depth--;
    }

    public int deepest() {
        return deepest;
    }
}
