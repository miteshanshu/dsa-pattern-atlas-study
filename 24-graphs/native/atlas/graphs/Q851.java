package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * 851 Loud and Rich: for each person, the quietest person who is at least as rich.
 *
 * <p>Every statement "a is richer than b" is a directed edge from a to b, and the answer for a person
 * is the quietest of that person and the answers of everyone with an edge into them. Reading the
 * people in reverse topological order makes every one of those answers already known, so the graph is
 * peeled with Kahn's algorithm and the peel's order is walked forwards, richer first.
 */
public final class Q851 {
    private Q851() {
    }

    /** The quietest person among the person and everyone richer, for every person. */
    public static int[] loudAndRich(int[][] richer, int[] quiet) {
        if (richer == null || quiet == null) {
            throw new IllegalArgumentException("the richer pairs and the quiet values are required");
        }
        int people = quiet.length;
        List<List<Integer>> poorer = new ArrayList<>(people);
        for (int person = 0; person < people; person++) {
            poorer.add(new ArrayList<>());
        }
        int[] waiting = new int[people];
        for (int[] pair : richer) {
            if (pair == null || pair.length != 2) {
                throw new IllegalArgumentException("every pair is a pair of people");
            }
            if (pair[0] < 0 || pair[0] >= people || pair[1] < 0 || pair[1] >= people) {
                throw new IllegalArgumentException("a person is outside the group");
            }
            poorer.get(pair[0]).add(pair[1]);
            waiting[pair[1]]++;
        }
        Deque<Integer> ready = new ArrayDeque<>();
        for (int person = 0; person < people; person++) {
            if (waiting[person] == 0) {
                ready.addLast(person);
            }
        }
        int[] order = new int[people];
        int taken = 0;
        while (!ready.isEmpty()) {
            int person = ready.pollFirst();
            order[taken++] = person;
            for (int next : poorer.get(person)) {
                if (--waiting[next] == 0) {
                    ready.addLast(next);
                }
            }
        }
        if (taken != people) {
            throw new IllegalArgumentException("the richer pairs contain a cycle");
        }
        int[] answer = new int[people];
        for (int person = 0; person < people; person++) {
            answer[person] = person;
        }
        for (int index = 0; index < people; index++) {
            int person = order[index];
            for (int next : poorer.get(person)) {
                if (quiet[answer[person]] < quiet[answer[next]]) {
                    answer[next] = answer[person];
                }
            }
        }
        return answer;
    }
}
