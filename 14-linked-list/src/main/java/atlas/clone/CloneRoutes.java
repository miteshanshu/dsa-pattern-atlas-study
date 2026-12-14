package atlas.clone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Three ways to deep copy a chain whose nodes carry a random link.
 * A pass is one walk over the original, and a write is one assignment to a link of a copy.
 */
public final class CloneRoutes {
    private int passes;
    private int writes;
    private int remembered;

    public int passes() {
        return passes;
    }

    public int writes() {
        return writes;
    }

    public int remembered() {
        return remembered;
    }

    public void reset() {
        passes = 0;
        writes = 0;
        remembered = 0;
    }

    /** Route one: remember every original to copy pair, then wire both links from the map. */
    public RandomNode withMap(RandomNode head) {
        reset();
        Map<RandomNode, RandomNode> copies = new HashMap<>();
        for (RandomNode walk = head; walk != null; walk = walk.next) {
            copies.put(walk, new RandomNode(walk.value));
            remembered++;
        }
        passes++;
        for (RandomNode walk = head; walk != null; walk = walk.next) {
            RandomNode copy = copies.get(walk);
            copy.next = walk.next == null ? null : copies.get(walk.next);
            writes++;
            copy.random = walk.random == null ? null : copies.get(walk.random);
            writes++;
        }
        passes++;
        return head == null ? null : copies.get(head);
    }

    /** Route two: weave the copy in after its original, use the weave to find randoms, then unweave. */
    public RandomNode byInterleaving(RandomNode head) {
        reset();
        if (head == null) {
            return null;
        }
        for (RandomNode walk = head; walk != null; walk = walk.next.next) {
            RandomNode copy = new RandomNode(walk.value);
            copy.next = walk.next;
            walk.next = copy;
            writes += 2;
        }
        passes++;
        for (RandomNode walk = head; walk != null; walk = walk.next.next) {
            RandomNode copy = walk.next;
            copy.random = walk.random == null ? null : walk.random.next;
            writes++;
        }
        passes++;
        RandomNode copyHead = head.next;
        for (RandomNode walk = head; walk != null; walk = walk.next) {
            RandomNode copy = walk.next;
            walk.next = copy.next;
            writes++;
            copy.next = copy.next == null ? null : copy.next.next;
            writes++;
        }
        passes++;
        return copyHead;
    }

    /** Route three: build the copies, then find each random's position by scanning the original. */
    public RandomNode byScan(RandomNode head) {
        reset();
        List<RandomNode> copies = new ArrayList<>();
        for (RandomNode walk = head; walk != null; walk = walk.next) {
            copies.add(new RandomNode(walk.value));
        }
        passes++;
        int at = 0;
        for (RandomNode walk = head; walk != null; walk = walk.next) {
            RandomNode copy = copies.get(at);
            int nextAt = position(head, walk.next);
            copy.next = nextAt < 0 ? null : copies.get(nextAt);
            writes++;
            int randomAt = position(head, walk.random);
            copy.random = randomAt < 0 ? null : copies.get(randomAt);
            writes++;
            passes += 2;
            at++;
        }
        return head == null ? null : copies.get(0);
    }

    private static int position(RandomNode head, RandomNode target) {
        if (target == null) {
            return -1;
        }
        int at = 0;
        for (RandomNode walk = head; walk != null; walk = walk.next) {
            if (walk == target) {
                return at;
            }
            at++;
        }
        return -1;
    }
}
