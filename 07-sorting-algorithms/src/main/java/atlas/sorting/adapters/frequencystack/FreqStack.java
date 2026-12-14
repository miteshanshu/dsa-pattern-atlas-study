package atlas.sorting.adapters.frequencystack;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
public class FreqStack {
    private record Occurrence(int value, int frequency, long time) { }
    private final Map<Integer, Integer> counts = new HashMap<>();
    private final PriorityQueue<Occurrence> heap = new PriorityQueue<>((a, b) -> {
        int frequency = Integer.compare(b.frequency(), a.frequency());
        return frequency != 0 ? frequency : Long.compare(b.time(), a.time());
    });
    private long nextTime;
    public FreqStack() { }
    public void push(int val) {
        int frequency = counts.getOrDefault(val, 0) + 1;
        counts.put(val, frequency);
        heap.offer(new Occurrence(val, frequency, nextTime++));
    }
    public int pop() {
        if (heap.isEmpty()) throw new NoSuchElementException("empty frequency stack");
        Occurrence latest = heap.remove();
        int remaining = counts.get(latest.value()) - 1;
        if (remaining == 0) counts.remove(latest.value());
        else counts.put(latest.value(), remaining);
        return latest.value();
    }
}
