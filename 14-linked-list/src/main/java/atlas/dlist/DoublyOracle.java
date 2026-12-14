package atlas.dlist;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * A plain array used as the reference for the list. Every family runs the same operations on a
 * random list and on an array of the same numbers and compares the two after each change.
 */
public final class DoublyOracle {

    /** Six families of operations, each agreeing on two hundred random lists. */
    public static int agree() {
        int agreed = 0;
        agreed += growFromBothEnds() ? 1 : 0;
        agreed += insertAfterEveryPosition() ? 1 : 0;
        agreed += insertBeforeEveryPosition() ? 1 : 0;
        agreed += removeEveryValue() ? 1 : 0;
        agreed += moveEveryNodeToFront() ? 1 : 0;
        agreed += mixedSequenceKeepsLinks() ? 1 : 0;
        return agreed;
    }

    private static boolean growFromBothEnds() {
        Random random = new Random(1402L);
        for (int trial = 0; trial < 200; trial++) {
            DoublyList list = new DoublyList();
            List<Integer> mirror = new ArrayList<>();
            int length = random.nextInt(12);
            for (int step = 0; step < length; step++) {
                int value = random.nextInt(20);
                if (random.nextBoolean()) {
                    list.addFirst(value);
                    mirror.add(0, value);
                } else {
                    list.addLast(value);
                    mirror.add(value);
                }
                if (!same(list, mirror)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean insertAfterEveryPosition() {
        Random random = new Random(2402L);
        for (int trial = 0; trial < 200; trial++) {
            DoublyList list = randomList(random);
            List<Integer> mirror = new ArrayList<>(values(list));
            int index = mirror.isEmpty() ? -1 : random.nextInt(mirror.size());
            int value = 100 + trial;
            if (index < 0) {
                list.addFirst(value);
                mirror.add(0, value);
            } else {
                list.insertAfter(nodeAt(list, index), value);
                mirror.add(index + 1, value);
            }
            if (!same(list, mirror)) {
                return false;
            }
        }
        return true;
    }

    private static boolean insertBeforeEveryPosition() {
        Random random = new Random(3402L);
        for (int trial = 0; trial < 200; trial++) {
            DoublyList list = randomList(random);
            List<Integer> mirror = new ArrayList<>(values(list));
            int index = mirror.isEmpty() ? -1 : random.nextInt(mirror.size());
            int value = 200 + trial;
            if (index < 0) {
                list.addLast(value);
                mirror.add(value);
            } else {
                list.insertBefore(nodeAt(list, index), value);
                mirror.add(index, value);
            }
            if (!same(list, mirror)) {
                return false;
            }
        }
        return true;
    }

    private static boolean removeEveryValue() {
        Random random = new Random(4402L);
        for (int trial = 0; trial < 200; trial++) {
            DoublyList list = randomList(random);
            List<Integer> mirror = new ArrayList<>(values(list));
            int value = random.nextInt(10);
            boolean removed = list.removeValue(value);
            boolean expected = mirror.remove(Integer.valueOf(value));
            if (removed != expected || !same(list, mirror)) {
                return false;
            }
        }
        return true;
    }

    private static boolean moveEveryNodeToFront() {
        Random random = new Random(5402L);
        for (int trial = 0; trial < 200; trial++) {
            DoublyList list = randomList(random);
            List<Integer> mirror = new ArrayList<>(values(list));
            if (mirror.isEmpty()) {
                continue;
            }
            int index = random.nextInt(mirror.size());
            list.moveToFront(nodeAt(list, index));
            Integer moved = mirror.remove(index);
            mirror.add(0, moved);
            if (!same(list, mirror)) {
                return false;
            }
        }
        return true;
    }

    private static boolean mixedSequenceKeepsLinks() {
        Random random = new Random(6402L);
        for (int trial = 0; trial < 200; trial++) {
            DoublyList list = new DoublyList();
            List<Integer> mirror = new ArrayList<>();
            int length = 1 + random.nextInt(10);
            for (int step = 0; step < length; step++) {
                int choice = random.nextInt(5);
                int value = random.nextInt(10);
                if (choice == 0 || mirror.isEmpty()) {
                    list.addLast(value);
                    mirror.add(value);
                } else if (choice == 1) {
                    list.addFirst(value);
                    mirror.add(0, value);
                } else if (choice == 2) {
                    int index = random.nextInt(mirror.size());
                    list.insertAfter(nodeAt(list, index), value);
                    mirror.add(index + 1, value);
                } else if (choice == 3) {
                    int index = random.nextInt(mirror.size());
                    list.insertBefore(nodeAt(list, index), value);
                    mirror.add(index, value);
                } else {
                    int index = random.nextInt(mirror.size());
                    list.moveToFront(nodeAt(list, index));
                    Integer moved = mirror.remove(index);
                    mirror.add(0, moved);
                }
                if (!list.linksOk() || !same(list, mirror)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static DoublyList randomList(Random random) {
        DoublyList list = new DoublyList();
        int length = random.nextInt(10);
        for (int index = 0; index < length; index++) {
            list.addLast(random.nextInt(10));
        }
        return list;
    }

    private static List<Integer> values(DoublyList list) {
        List<Integer> out = new ArrayList<>();
        for (DoublyNode node = list.head(); node != null; node = node.next) {
            out.add(node.value);
        }
        return out;
    }

    private static DoublyNode nodeAt(DoublyList list, int index) {
        DoublyNode node = list.head();
        for (int step = 0; step < index && node != null; step++) {
            node = node.next;
        }
        return node;
    }

    public static boolean same(DoublyList list, List<Integer> mirror) {
        if (list.size() != mirror.size() || !list.linksOk()) {
            return false;
        }
        DoublyNode node = list.head();
        DoublyNode back = list.tail();
        for (int index = 0; index < mirror.size(); index++) {
            if (node == null || back == null) {
                return false;
            }
            if (node.value != mirror.get(index) || back.value != mirror.get(mirror.size() - 1 - index)) {
                return false;
            }
            node = node.next;
            back = back.prev;
        }
        return node == null && back == null;
    }
}
