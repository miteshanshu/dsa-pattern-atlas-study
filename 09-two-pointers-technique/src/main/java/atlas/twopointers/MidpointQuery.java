package atlas.twopointers;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import atlas.twopointers.ReachableCycle.Node;

/** Read-only positional queries. Nodes/links must stay stable throughout the call. */
public final class MidpointQuery {
  private MidpointQuery() { }
  public enum Bias { LOWER, UPPER }
  /** A null fast pointer is represented by index -1. */
  public record Step(long round, long slowIndex, long fastIndex) { }
  /** Only the step list is immutable; result is a borrowed node, not a node copy. */
  public record Trace(Node result, List<Step> steps) {
    public Trace { steps = List.copyOf(steps); }
  }
  private static void check(Node head, Bias bias) {
    Objects.requireNonNull(bias, "bias");
    if (ReachableCycle.hasCycle(head)) throw new IllegalArgumentException("cyclic input");
  }
  /** Cycle check, length pass, then target pass. O(n) time, O(1) auxiliary space. */
  public static Node byLength(Node head, Bias bias) {
    check(head, bias);
    if (head == null) return null;
    long length = 0;
    for (Node p = head; p != null; p = p.next) length++;
    long index = bias == Bias.UPPER ? length / 2 : (length - 1) / 2;
    Node result = head;
    for (long i = 0; i < index; i++) result = result.next;
    return result;
  }
  /** Cycle check precedes the positional pass. Checked API is not a one-pass claim. */
  public static Node bySpeed(Node head, Bias bias) {
    check(head, bias);
    if (head == null) return null;
    Node slow = head;
    Node fast = bias == Bias.LOWER ? head.next : head;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }
    return slow;
  }
  /** O(n) time and O(n) retained diagnostic storage, unlike bySpeed. No link writes. */
  public static Trace trace(Node head, Bias bias) {
    check(head, bias);
    List<Step> steps = new ArrayList<>();
    if (head == null) return new Trace(null, steps);
    Node slow = head, fast = bias == Bias.LOWER ? head.next : head;
    long round = 0, fastIndex = bias == Bias.LOWER ? 1 : 0;
    steps.add(new Step(round, 0, fast == null ? -1 : fastIndex));
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
      round++;
      fastIndex += 2;
      steps.add(new Step(round, round, fast == null ? -1 : fastIndex));
    }
    return new Trace(slow, steps);
  }
}
