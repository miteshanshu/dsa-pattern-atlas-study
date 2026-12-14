package atlas.window;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.TreeMap;

/** Standalone solution: the average of the last m values without the k smallest and k largest, with three ordered multisets. */
public final class MKAverageWindow {
    private static final class Multiset {
        final TreeMap<Integer, Integer> counts = new TreeMap<>();
        int size;
        long sum;

        void add(int v) { counts.merge(v, 1, Integer::sum); size++; sum += v; }

        void remove(int v) {
            int left = counts.get(v) - 1;
            if (left == 0) counts.remove(v); else counts.put(v, left);
            size--;
            sum -= v;
        }

        int first() { return counts.firstKey(); }

        int last() { return counts.lastKey(); }
    }

    private final int m, k;
    private final Deque<Integer> window = new ArrayDeque<>();
    private final Multiset low = new Multiset(), mid = new Multiset(), high = new Multiset();

    public MKAverageWindow(int m, int k) {
        this.m = m;
        this.k = k;
    }

    private void fix() {
        int total = window.size();
        int lowTarget = Math.min(k, total);
        int highTarget = Math.min(k, total - lowTarget);
        while (low.size > lowTarget) { int v = low.last(); low.remove(v); mid.add(v); }
        while (high.size > highTarget) { int v = high.first(); high.remove(v); mid.add(v); }
        while (low.size < lowTarget) {
            Multiset from = mid.size > 0 ? mid : high;
            int v = from.first();
            from.remove(v);
            low.add(v);
        }
        while (high.size < highTarget) { int v = mid.last(); mid.remove(v); high.add(v); }
    }

    public void addElement(int num) {
        window.addLast(num);
        if (low.size > 0 && num <= low.last()) low.add(num);
        else if (high.size > 0 && num >= high.first()) high.add(num);
        else mid.add(num);
        if (window.size() > m) {
            int old = window.removeFirst();
            if (low.counts.containsKey(old)) low.remove(old);
            else if (mid.counts.containsKey(old)) mid.remove(old);
            else high.remove(old);
        }
        fix();
    }

    public int calculateMKAverage() {
        if (window.size() < m) return -1;
        return (int) (mid.sum / mid.size);
    }
}
