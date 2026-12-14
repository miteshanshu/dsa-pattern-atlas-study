package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ReachableCycleTest {
  private static ReachableCycle.Node[] chain(int length, int entry) {
    ReachableCycle.Node[] a = new ReachableCycle.Node[length];
    for (int i = 0; i < length; i++) a[i] = new ReachableCycle.Node(7);
    for (int i = 1; i < length; i++) a[i - 1].next = a[i];
    if (entry >= 0) a[length - 1].next = a[entry];
    return a;
  }
  private static void verify(ReachableCycle.Node[] a, int entry) {
    ReachableCycle.Node head = a.length == 0 ? null : a[0];
    ReachableCycle.Node[] links = new ReachableCycle.Node[a.length];
    for (int i = 0; i < a.length; i++) links[i] = a[i].next;
    ReachableCycle.Shape result = ReachableCycle.analyze(head);
    assertEquals(ReachableCycle.byIdentity(head), result);
    assertEquals(entry >= 0, ReachableCycle.hasCycle(head));
    assertSame(entry < 0 ? null : a[entry], result.entry());
    assertEquals(entry < 0 ? a.length : entry, result.prefixLength());
    assertEquals(entry < 0 ? 0 : a.length - entry, result.cycleLength());
    assertEquals(a.length, result.distinctReachable());
    for (int i = 0; i < a.length; i++) {
      assertSame(links[i], a[i].next);
      assertEquals(7, a[i].value);
    }
  }
  @Test void nullSingletonAndSelfLoop() {
    verify(chain(0, -1), -1); verify(chain(1, -1), -1); verify(chain(1, 0), 0);
  }
  @Test void everyTailLoopAndAcyclicLengthThrough100() {
    for (int n = 0; n <= 100; n++)
      for (int entry = -1; entry < n; entry++) verify(chain(n, entry), entry);
  }
  @Test void allNodesCanHaveTheSameValueWithoutACycle() {
    verify(chain(80, -1), -1);
    verify(chain(80, 79), 79);
  }
  @Test void longTailAndPureCircle() {
    verify(chain(100000, 99999), 99999);
    verify(chain(100000, 0), 0);
    verify(chain(100000, 40000), 40000);
    verify(chain(100000, -1), -1);
  }
  @Test void seededShapesAndDetachedResults() {
    Random r = new Random(916);
    for (int k = 0; k < 2000; k++) {
      int n = 1 + r.nextInt(200), entry = r.nextInt(n + 1) - 1;
      ReachableCycle.Node[] a = chain(n, entry); verify(a, entry);
      ReachableCycle.Shape old = ReachableCycle.analyze(a[0]);
      a[n - 1].next = null;
      assertEquals(entry >= 0, old.cyclic());
      assertFalse(ReachableCycle.analyze(a[0]).cyclic());
    }
  }
}
