package atlas.atcode;

import java.util.ArrayList;
import java.util.List;

/** The same codes read from the array form, so no answer comes from the row's own codec. */
public final class CodeOracle {

    private CodeOracle() {
    }

    /** The preorder of a tree with a marker for every empty child, read from the slots. */
    public static String preorderCode(Integer[] slots) {
        StringBuilder out = new StringBuilder();
        walk(slots, 0, out);
        return out.toString();
    }

    private static void walk(Integer[] slots, int index, StringBuilder out) {
        if (out.length() > 0) {
            out.append(',');
        }
        if (index >= slots.length || slots[index] == null) {
            out.append('#');
            return;
        }
        out.append(slots[index]);
        walk(slots, 2 * index + 1, out);
        walk(slots, 2 * index + 2, out);
    }

    /** The level code of a tree, with a marker for each missing child and the tail trimmed. */
    public static String levelCode(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return "#";
        }
        List<String> parts = new ArrayList<>();
        List<Integer> open = new ArrayList<>();
        open.add(0);
        for (int at = 0; at < open.size(); at++) {
            int index = open.get(at);
            if (index >= slots.length || slots[index] == null) {
                parts.add("#");
                continue;
            }
            parts.add(String.valueOf(slots[index]));
            open.add(2 * index + 1);
            open.add(2 * index + 2);
        }
        int end = parts.size();
        while (end > 1 && parts.get(end - 1).equals("#")) {
            end--;
        }
        StringBuilder out = new StringBuilder();
        for (int at = 0; at < end; at++) {
            if (at > 0) {
                out.append(',');
            }
            out.append(parts.get(at));
        }
        return out.toString();
    }

    /** The shape of a tree read from the slots, so a rebuilt tree can be compared. */
    public static String shape(Integer[] slots) {
        return shapeAt(slots, 0);
    }

    private static String shapeAt(Integer[] slots, int index) {
        if (index >= slots.length || slots[index] == null) {
            return "#";
        }
        return "(" + slots[index] + shapeAt(slots, 2 * index + 1) + shapeAt(slots, 2 * index + 2) + ")";
    }
}
