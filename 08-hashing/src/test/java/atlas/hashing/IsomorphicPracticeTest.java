package atlas.hashing;

import atlas.hashing.*;
import java.util.*;

class IsomorphicPracticeTest {
    private static void require(boolean b) { if (!b) throw new AssertionError(); }
    private static boolean oracle(String a, String b) {
        if (a.length() != b.length()) return false;
        for (int i = 0; i < a.length(); i++) for (int j = 0; j < i; j++)
            if ((a.charAt(i) == a.charAt(j)) != (b.charAt(i) == b.charAt(j))) return false;
        return true;
    }
    private static String random(Random r, int n, int alphabet) {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < n; i++) s.append((char)('a' + r.nextInt(alphabet)));
        return s.toString();
    }
    private static List<Integer> brute(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        int width = words[0].length(), total = width * words.length;
        for (int i = 0; i + total <= s.length(); i++) {
            boolean[] used = new boolean[words.length];
            int j;
            for (j = 0; j < words.length; j++) {
                String token = s.substring(i+j*width,i+(j+1)*width);
                int k;
                for (k = 0; k < words.length; k++) if (!used[k] && words[k].equals(token)) { used[k] = true; break; }
                if (k == words.length) break;
            }
            if (j == words.length) result.add(i);
        }
        return result;
    }
    private static void concat(String s, String[] words) {
        String[] saved = words.clone();
        List<Integer> actual = new Concatenation30().findSubstring(s, words);
        Set<Integer> unique = new HashSet<>(actual); require(unique.size() == actual.size());
        Collections.sort(actual); require(actual.equals(brute(s, words))); require(Arrays.equals(saved,words));
    }
    @org.junit.jupiter.api.Test
    void independentOracleCases() {
        Random rnd = new Random(20589030);
        for (int k = 0; k < 20000; k++) {
            int n = 1 + rnd.nextInt(20);
            String a = random(rnd,n,6), b = random(rnd,n,6);
            require(new Isomorphic205().isIsomorphic(a,b) == oracle(a,b));
            String[] words = new String[1+rnd.nextInt(12)];
            List<String> expected = new ArrayList<>();
            for (int i = 0; i < words.length; i++) { words[i] = random(rnd,n,5); if (oracle(words[i],b)) expected.add(words[i]); }
            String[] before = words.clone();
            require(new Pattern890().findAndReplacePattern(words,b).equals(expected));
            require(Arrays.equals(before,words));
            String s = random(rnd,1+rnd.nextInt(45),3);
            int width = 1+rnd.nextInt(4); String[] blocks = new String[1+rnd.nextInt(6)];
            for (int i = 0; i < blocks.length; i++) blocks[i] = random(rnd,width,3);
            concat(s,blocks);
        }
        Isomorphic205 easy = new Isomorphic205();
        require(easy.isIsomorphic("egg","add")); require(!easy.isIsomorphic("f11","b23"));
        require(easy.isIsomorphic("paper","title")); require(!easy.isIsomorphic("ab","xx"));
        require(easy.isIsomorphic("\u0000a\u0000","bcb"));
        StringBuilder ascii = new StringBuilder();
        for (int i = 0; i < 50000; i++) ascii.append((char)(i%128));
        require(easy.isIsomorphic(ascii.toString(),ascii.toString()));
        require(new Pattern890().findAndReplacePattern(new String[]{"abc","deq","mee","aqq","dkd","ccc"},"abb").equals(List.of("mee","aqq")));
        require(new Pattern890().findAndReplacePattern(new String[]{"a","b","c"},"a").equals(List.of("a","b","c")));
        String[] maxWords = new String[50];Arrays.fill(maxWords,"a".repeat(20));require(new Pattern890().findAndReplacePattern(maxWords,"b".repeat(20)).size()==50);
        concat("barfoothefoobarman",new String[]{"foo","bar"});
        concat("wordgoodgoodgoodbestword",new String[]{"word","good","best","word"});
        concat("barfoofoobarthefoobarman",new String[]{"bar","foo","the"});
        concat("aaaaaa",new String[]{"aa","aa"});
        concat("fooXbarfoo",new String[]{"foo","bar"});
        String[] lots = new String[5000];Arrays.fill(lots,"a");
        List<Integer> found=new Concatenation30().findSubstring("a".repeat(10000),lots);require(found.size()==5001&&found.get(0)==0&&found.get(5000)==5000);
        String[] tooMany=new String[5000];Arrays.fill(tooMany,"a".repeat(30));require(new Concatenation30().findSubstring("a".repeat(10000),tooMany).isEmpty());
        System.out.println("60000 independent native-domain checks,all official examples,ASCII NUL/127,length50000,50wordswidth20,duplicate blocks,resets,5000blocks/10000chars passed");
    }
}
