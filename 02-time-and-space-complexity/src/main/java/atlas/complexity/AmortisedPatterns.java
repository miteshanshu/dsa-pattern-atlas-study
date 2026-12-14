package atlas.complexity;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.NoSuchElementException;

public final class AmortisedPatterns {
  private AmortisedPatterns() {}

  /**
   * Append-only doubling vector. Resize copy counts exclude get/snapshot and allocation zeroing.
   */
  public static final class IntVector {
    private int[] values = new int[1];
    private int size;
    private long copiedElements;

    public void append(int value) {
      if (size == values.length) {
        if (values.length > Integer.MAX_VALUE / 2)
          throw new IllegalStateException("doubling would overflow capacity");
        values = Arrays.copyOf(values, values.length * 2);
        copiedElements += size;
      }
      values[size++] = value;
    }

    public int get(int index) {
      if (index < 0 || index >= size) throw new IndexOutOfBoundsException(index);
      return values[index];
    }

    public int size() {
      return size;
    }

    public int capacity() {
      return values.length;
    }

    public long copiedElements() {
      return copiedElements;
    }

    public int[] snapshot() {
      return Arrays.copyOf(values, size);
    }
  }

  /** FIFO using two stacks. ArrayDeque's stack operations are themselves amortised O(1). */
  public static final class TwoStackQueue {
    private final Deque<Integer> incoming = new ArrayDeque<>();
    private final Deque<Integer> outgoing = new ArrayDeque<>();
    private long transfers;

    public void add(int value) {
      incoming.push(value);
    }

    public int remove() {
      ensureOutgoing();
      return outgoing.pop();
    }

    public int peek() {
      ensureOutgoing();
      return outgoing.peek();
    }

    public boolean isEmpty() {
      return incoming.isEmpty() && outgoing.isEmpty();
    }

    public long transfers() {
      return transfers;
    }

    private void ensureOutgoing() {
      if (outgoing.isEmpty()) {
        while (!incoming.isEmpty()) {
          outgoing.push(incoming.pop());
          transfers++;
        }
      }
      if (outgoing.isEmpty()) throw new NoSuchElementException("empty queue");
    }
  }
}
