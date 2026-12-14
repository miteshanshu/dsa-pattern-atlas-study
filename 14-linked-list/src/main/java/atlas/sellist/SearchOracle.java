package atlas.sellist;

import java.util.ArrayList;
import java.util.List;

public final class SearchOracle {
    private final List<Integer> values = new ArrayList<>();

    public void addLast(int value) { values.add(value); }

    public int indexOf(int target) {
        for (int i = 0; i < values.size(); i++) if (values.get(i) == target) return i;
        return -1;
    }

    public int count(int target) {
        int found = 0;
        for (int value : values) if (value == target) found++;
        return found;
    }

    public int lastIndexOf(int target) {
        for (int i = values.size() - 1; i >= 0; i--) if (values.get(i) == target) return i;
        return -1;
    }

    public int indexOfFrom(int start, int target) {
        for (int i = start; i < values.size(); i++) if (values.get(i) == target) return i;
        return -1;
    }

    public int minIndex() {
        if (values.isEmpty()) return -1;
        int best = 0;
        for (int i = 1; i < values.size(); i++) if (values.get(i) < values.get(best)) best = i;
        return best;
    }

    public int maxIndex() {
        if (values.isEmpty()) return -1;
        int best = 0;
        for (int i = 1; i < values.size(); i++) if (values.get(i) > values.get(best)) best = i;
        return best;
    }

    public int[] toArray() {
        int[] out = new int[values.size()];
        for (int i = 0; i < out.length; i++) out[i] = values.get(i);
        return out;
    }
}
