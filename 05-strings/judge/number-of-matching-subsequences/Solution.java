import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    private record Waiting(String word, int next) {}
    public int numMatchingSubseq(String s, String[] words) {
        List<ArrayDeque<Waiting>> buckets = new ArrayList<>(26);
        for (int i = 0; i < 26; i++) buckets.add(new ArrayDeque<>());
        for (String word : words) buckets.get(word.charAt(0) - 'a').addLast(new Waiting(word, 0));
        int completed = 0;
        for (int i = 0; i < s.length(); i++) {
            ArrayDeque<Waiting> ready = buckets.get(s.charAt(i) - 'a');
            int generationSize = ready.size();
            for (int j = 0; j < generationSize; j++) {
                Waiting state = ready.removeFirst();
                int next = state.next() + 1;
                if (next == state.word().length()) completed++;
                else buckets.get(state.word().charAt(next) - 'a')
                    .addLast(new Waiting(state.word(), next));
            }
        }
        return completed;
    }
}
