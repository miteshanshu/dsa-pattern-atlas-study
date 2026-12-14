package atlas.strings;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** One text scan advances lowercase candidate words waiting for each letter. */
public final class MatchingSubsequences {
    private MatchingSubsequences() {}
    private record Waiting(String word, int next) {}

    public static int countLowercase(String text, String[] words) {
        requireLowercase(text);
        Objects.requireNonNull(words, "words");
        List<ArrayDeque<Waiting>> buckets = new ArrayList<>(26);
        for (int i = 0; i < 26; i++) buckets.add(new ArrayDeque<>());
        int completed = 0;
        for (String word : words) {
            requireLowercase(word);
            if (word.isEmpty()) completed++;
            else buckets.get(word.charAt(0) - 'a').addLast(new Waiting(word, 0));
        }
        for (int i = 0; i < text.length(); i++) {
            ArrayDeque<Waiting> ready = buckets.get(text.charAt(i) - 'a');
            // Freeze this generation: the current text position can match only once per word.
            int readyBeforeCurrentPosition = ready.size();
            for (int j = 0; j < readyBeforeCurrentPosition; j++) {
                Waiting state = ready.removeFirst();
                int next = state.next() + 1;
                if (next == state.word().length()) completed++;
                else buckets.get(state.word().charAt(next) - 'a')
                    .addLast(new Waiting(state.word(), next));
            }
        }
        return completed;
    }

    private static void requireLowercase(String text) {
        Objects.requireNonNull(text, "text or word");
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) < 'a' || text.charAt(i) > 'z') {
                throw new IllegalArgumentException("lowercase English letters required");
            }
        }
    }
}
