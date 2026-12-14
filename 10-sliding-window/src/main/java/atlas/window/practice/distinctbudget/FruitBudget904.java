package atlas.window.practice.distinctbudget;

import java.util.HashMap;
import java.util.Map;

public class FruitBudget904 {
    public int totalFruit(int[] fruits) {
        Map<Integer,Integer> counts = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < fruits.length; right++) {
            counts.put(fruits[right], counts.getOrDefault(fruits[right], 0) + 1);
            while (counts.size() > 2) {
                int old = fruits[left++], next = counts.get(old) - 1;
                if (next == 0) counts.remove(old);
                else counts.put(old, next);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
