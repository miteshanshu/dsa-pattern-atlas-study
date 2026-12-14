package atlas.window.adapters.gfg;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public final class FirstNegativeGfg {
    public static List<Integer> firstNegInt(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();
        ArrayDeque<Integer> pending = new ArrayDeque<>();
        for (int right = 0; right < arr.length; right++) {
            while (!pending.isEmpty() && pending.peekFirst() <= right - k) pending.removeFirst();
            if (arr[right] < 0) pending.addLast(right);
            if (right >= k - 1) result.add(pending.isEmpty() ? 0 : arr[pending.peekFirst()]);
        }
        return result;
    }
}
