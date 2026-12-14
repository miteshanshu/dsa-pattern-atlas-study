package atlas.clist;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** An array used as the reference for the circular list. Six families, two hundred random circles each. */
public final class CircularOracle {

    public static int agree() {
        int agreed = 0;
        agreed += rotations() ? 1 : 0;
        agreed += insertAfterEveryPosition() ? 1 : 0;
        agreed += removeAfterEveryPosition() ? 1 : 0;
        agreed += sumsOfRandomCircles() ? 1 : 0;
        agreed += singleNodeCircles() ? 1 : 0;
        agreed += mixedSequences() ? 1 : 0;
        return agreed;
    }

    private static boolean rotations() {
        Random random = new Random(1403L);
        for (int trial = 0; trial < 200; trial++) {
            List<Integer> mirror = randomValues(random);
            CircularList circle = CircularList.of(toArray(mirror));
            int shift = random.nextInt(10);
            circle.rotate(shift);
            if (mirror.size() > 0) {
                int move = shift % mirror.size();
                for (int step = 0; step < move; step++) {
                    mirror.add(0, mirror.remove(mirror.size() - 1));
                }
            }
            if (!same(circle, mirror)) {
                return false;
            }
        }
        return true;
    }

    private static boolean insertAfterEveryPosition() {
        Random random = new Random(2403L);
        for (int trial = 0; trial < 200; trial++) {
            List<Integer> mirror = randomValues(random);
            CircularList circle = CircularList.of(toArray(mirror));
            int index = random.nextInt(mirror.size());
            int value = 100 + trial;
            circle.insertAfter(nodeAt(circle, index), value);
            mirror.add(index + 1, value);
            if (!same(circle, mirror)) {
                return false;
            }
        }
        return true;
    }

    private static boolean removeAfterEveryPosition() {
        Random random = new Random(3403L);
        for (int trial = 0; trial < 200; trial++) {
            List<Integer> mirror = randomValues(random);
            CircularList circle = CircularList.of(toArray(mirror));
            int index = random.nextInt(mirror.size());
            circle.removeAfter(nodeAt(circle, index));
            mirror.remove((index + 1) % mirror.size());
            if (!same(circle, mirror)) {
                return false;
            }
        }
        return true;
    }

    private static boolean sumsOfRandomCircles() {
        Random random = new Random(4403L);
        for (int trial = 0; trial < 200; trial++) {
            List<Integer> mirror = randomValues(random);
            CircularList circle = CircularList.of(toArray(mirror));
            int expected = 0;
            for (int value : mirror) {
                expected += value;
            }
            if (circle.sum() != expected || circle.walkSize() != mirror.size()) {
                return false;
            }
        }
        return true;
    }

    private static boolean singleNodeCircles() {
        for (int trial = 0; trial < 200; trial++) {
            CircularList circle = CircularList.of(trial);
            if (circle.size() != 1 || !circle.isCircular() || circle.sum() != trial) {
                return false;
            }
            circle.rotate(trial);
            if (!circle.isCircular() || circle.head().next != circle.head()) {
                return false;
            }
        }
        return true;
    }

    private static boolean mixedSequences() {
        Random random = new Random(6403L);
        for (int trial = 0; trial < 200; trial++) {
            List<Integer> mirror = randomValues(random);
            CircularList circle = CircularList.of(toArray(mirror));
            int length = 1 + random.nextInt(6);
            for (int step = 0; step < length; step++) {
                int choice = random.nextInt(3);
                if (choice == 0) {
                    int shift = random.nextInt(10);
                    circle.rotate(shift);
                    int move = mirror.isEmpty() ? 0 : shift % mirror.size();
                    for (int turn = 0; turn < move; turn++) {
                        mirror.add(0, mirror.remove(mirror.size() - 1));
                    }
                } else if (choice == 1 && !mirror.isEmpty()) {
                    int index = random.nextInt(mirror.size());
                    circle.insertAfter(nodeAt(circle, index), 50 + step);
                    mirror.add(index + 1, 50 + step);
                } else if (!mirror.isEmpty()) {
                    int index = random.nextInt(mirror.size());
                    circle.removeAfter(nodeAt(circle, index));
                    mirror.remove((index + 1) % mirror.size());
                }
                if (!circle.isCircular() || circle.size() != mirror.size()) {
                    return false;
                }
            }
        }
        return true;
    }

    private static List<Integer> randomValues(Random random) {
        List<Integer> values = new ArrayList<>();
        int length = 1 + random.nextInt(9);
        for (int index = 0; index < length; index++) {
            values.add(random.nextInt(10));
        }
        return values;
    }

    private static int[] toArray(List<Integer> values) {
        int[] out = new int[values.size()];
        for (int index = 0; index < out.length; index++) {
            out[index] = values.get(index);
        }
        return out;
    }

    private static CircularNode nodeAt(CircularList circle, int index) {
        CircularNode node = circle.head();
        for (int step = 0; step < index; step++) {
            node = node.next;
        }
        return node;
    }

    public static boolean same(CircularList circle, List<Integer> mirror) {
        if (!circle.isCircular() || circle.size() != mirror.size()) {
            return false;
        }
        int[] actual = circle.toArray();
        for (int index = 0; index < actual.length; index++) {
            if (actual[index] != mirror.get(index)) {
                return false;
            }
        }
        return true;
    }
}
