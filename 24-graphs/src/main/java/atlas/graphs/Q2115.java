package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 2115 Find All Possible Recipes from Given Supplies: the recipes whose ingredients can all be had,
 * counting the recipes themselves as ingredients once they can be made.
 *
 * <p>A recipe is a vertex, and an ingredient it needs is an edge into it. An ingredient that is on
 * the shelf starts with no wait, and a recipe becomes makeable when its last ingredient is available,
 * which is the peel of Kahn's algorithm where the supplies are the vertices that start free.
 */
public final class Q2115 {
    private Q2115() {
    }

    /** Every recipe that can be made, in increasing order by name so the answer is stable. */
    public static List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients,
            String[] supplies) {
        if (recipes == null || ingredients == null || supplies == null) {
            throw new IllegalArgumentException("recipes, ingredients and supplies are required");
        }
        if (recipes.length != ingredients.size()) {
            throw new IllegalArgumentException("every recipe needs one ingredient list");
        }
        Map<String, List<String>> needs = new HashMap<>();
        Map<String, Integer> waiting = new HashMap<>();
        for (int index = 0; index < recipes.length; index++) {
            List<String> required = ingredients.get(index);
            if (required == null) {
                throw new IllegalArgumentException("an ingredient list is missing");
            }
            needs.put(recipes[index], required);
            waiting.put(recipes[index], required.size());
        }
        Deque<String> ready = new ArrayDeque<>();
        for (String supply : supplies) {
            ready.addLast(supply);
        }
        List<String> made = new ArrayList<>();
        Map<String, List<String>> unlocks = new HashMap<>();
        for (Map.Entry<String, List<String>> entry : needs.entrySet()) {
            for (String ingredient : entry.getValue()) {
                unlocks.computeIfAbsent(ingredient, key -> new ArrayList<>()).add(entry.getKey());
            }
        }
        while (!ready.isEmpty()) {
            String have = ready.pollFirst();
            for (String recipe : unlocks.getOrDefault(have, List.of())) {
                int left = waiting.merge(recipe, -1, Integer::sum);
                if (left == 0) {
                    made.add(recipe);
                    ready.addLast(recipe);
                }
            }
        }
        Collections.sort(made);
        return made;
    }
}
