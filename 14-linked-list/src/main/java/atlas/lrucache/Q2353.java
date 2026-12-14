package atlas.lrucache;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

/**
 * Problem 2353, Design a Food Rating System.
 * One map finds a dish's cuisine and rating, and each cuisine keeps a sorted set whose first element is the
 * answer, ordered by rating descending and then by name, so a rating change removes one element and adds another.
 */
public final class Q2353 {
    private static final class Dish implements Comparable<Dish> {
        final String name;
        final int rating;

        Dish(String name, int rating) {
            this.name = name;
            this.rating = rating;
        }

        @Override
        public int compareTo(Dish other) {
            if (rating != other.rating) {
                return Integer.compare(other.rating, rating);
            }
            return name.compareTo(other.name);
        }
    }

    private final Map<String, String> cuisineOf = new HashMap<>();
    private final Map<String, Dish> dishOf = new HashMap<>();
    private final Map<String, TreeSet<Dish>> board = new HashMap<>();

    public Q2353(String[] foods, String[] cuisines, int[] ratings) {
        for (int i = 0; i < foods.length; i++) {
            cuisineOf.put(foods[i], cuisines[i]);
            Dish dish = new Dish(foods[i], ratings[i]);
            dishOf.put(foods[i], dish);
            board.computeIfAbsent(cuisines[i], key -> new TreeSet<>()).add(dish);
        }
    }

    public void changeRating(String food, int newRating) {
        Dish old = dishOf.get(food);
        String cuisine = cuisineOf.get(food);
        board.get(cuisine).remove(old);
        Dish fresh = new Dish(food, newRating);
        dishOf.put(food, fresh);
        board.get(cuisine).add(fresh);
    }

    public String highestRated(String cuisine) {
        return board.get(cuisine).first().name;
    }
}
