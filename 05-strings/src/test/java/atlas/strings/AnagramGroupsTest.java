package atlas.strings;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import static org.junit.jupiter.api.Assertions.*;

class AnagramGroupsTest {
    private static List<Function<String[], List<List<String>>>> all() {
        return List.of(AnagramGroups::lowercaseFrequency, AnagramGroups::sortedUnits,
                AnagramGroups::sortedCodePoints, AnagramGroups::pairwiseUnits);
    }
    private static List<List<String>> reference(String[] words, boolean points) {
        List<List<String>> result = new ArrayList<>();
        for (String word : words) {
            int[] values = points ? word.codePoints().toArray() : word.chars().toArray();
            List<String> found = null;
            for (List<String> group : result) {
                String representative = group.get(0);
                int[] other = points ? representative.codePoints().toArray() : representative.chars().toArray();
                if (matching(values, other)) { found = group; break; }
            }
            if (found == null) { found = new ArrayList<>(); result.add(found); }
            found.add(word);
        }
        return result;
    }
    private static boolean matching(int[] a, int[] b) {
        if (a.length != b.length) return false;
        boolean[] used = new boolean[b.length];
        for (int value : a) {
            int j = 0;
            while (j < b.length && (used[j] || value != b[j])) j++;
            if (j == b.length) return false;
            used[j] = true;
        }
        return true;
    }
    @Test void officialExamplesAndStableOrder() {
        String[] words = {"eat","tea","tan","ate","nat","bat"};
        List<List<String>> expected = List.of(List.of("eat","tea","ate"),List.of("tan","nat"),List.of("bat"));
        for (var method : all()) {
            assertEquals(expected, method.apply(words));
            assertEquals(List.of(List.of("")), method.apply(new String[]{""}));
            assertEquals(List.of(List.of("a")), method.apply(new String[]{"a"}));
        }
        assertEquals(expected, new AnagramGroupJudge().groupAnagrams(words));
    }
    @Test void exhaustiveListsRetainEveryOccurrence() {
        String[] pool = {"","a","b","ab","ba","aa","bb"};
        int cases = 0;
        for (int length = 0, combinations = 1; length <= 5; length++, combinations *= pool.length) {
            for (int code = 0; code < combinations; code++) {
                String[] words = new String[length]; int digits = code;
                for (int i = 0; i < length; i++, digits /= pool.length) words[i] = pool[digits % pool.length];
                List<List<String>> expected = reference(words,false);
                for (var method : all()) assertEquals(expected, method.apply(words));
                cases++;
            }
        }
        assertEquals(19608,cases);
    }
    @Test void seededLowercasePermutations() {
        Random random = new Random(5062026L);
        for (int trial = 0; trial < 1000; trial++) {
            String[] words = new String[random.nextInt(25)];
            for (int i = 0; i < words.length; i++) {
                char[] text = new char[random.nextInt(13)];
                for (int j = 0; j < text.length; j++) text[j] = (char)('a'+random.nextInt(5));
                if (i > 0 && random.nextBoolean()) {
                    text = words[random.nextInt(i)].toCharArray();
                    for (int j = text.length-1; j > 0; j--) { int k=random.nextInt(j+1); char t=text[j];text[j]=text[k];text[k]=t; }
                }
                words[i] = new String(text);
            }
            var expected = reference(words,false);
            for (var method : all()) assertEquals(expected,method.apply(words));
        }
    }
    @Test void seededArbitraryUnitsAndDecodedValues() {
        Random random = new Random(50649L);
        char[] alphabet = {'a','A','\u0000','\uD83D','\uDE00','\uD800','\uDC01'};
        for (int trial=0;trial<1500;trial++) {
            String[] words=new String[random.nextInt(15)];
            for(int i=0;i<words.length;i++) {
                char[] text=new char[random.nextInt(9)];
                for(int j=0;j<text.length;j++)text[j]=alphabet[random.nextInt(alphabet.length)];
                words[i]=new String(text);
            }
            assertEquals(reference(words,false),AnagramGroups.sortedUnits(words));
            assertEquals(reference(words,true),AnagramGroups.sortedCodePoints(words));
        }
    }
    @Test void surrogateContractDisagreement() {
        String paired="\uD83D\uDE00", reversed="\uDE00\uD83D";
        String[] words={paired,reversed,paired};
        assertEquals(List.of(List.of(paired,reversed,paired)),AnagramGroups.sortedUnits(words));
        assertEquals(List.of(List.of(paired,paired),List.of(reversed)),AnagramGroups.sortedCodePoints(words));
    }
    @Test void signatureBoundariesAndRepeatedCounts() {
        String a="a"+"b".repeat(11),b="a".repeat(11)+"b";
        String[] words={a,b,"ab","ba","aab","abb","",""};
        var expected=reference(words,false);
        assertEquals(6,expected.size());
        for(var method:all())assertEquals(expected,method.apply(words));
        String x="Aa",y="BB";assertEquals(x.hashCode(),y.hashCode());
        assertEquals(List.of(List.of(x),List.of(y)),AnagramGroups.sortedUnits(new String[]{x,y}));
    }
    @Test void nullAndAlphabetContracts() {
        for(var method:all()) {
            assertThrows(NullPointerException.class,()->method.apply(null));
            assertThrows(NullPointerException.class,()->method.apply(new String[]{"a",null}));
            assertEquals(List.of(),method.apply(new String[0]));
        }
        for(String invalid:new String[]{"A","a!","é","\uD83D\uDE00"})
            assertThrows(IllegalArgumentException.class,()->AnagramGroups.lowercaseFrequency(new String[]{"a",invalid}));
    }
    @Test void returnedListsAndInputAreIndependent() {
        String[] words={"ab","ba","x"},before=words.clone();
        for(var method:all()) {
            var groups=method.apply(words);groups.get(0).clear();groups.add(new ArrayList<>());
            assertArrayEquals(before,words);
            assertEquals(List.of(List.of("ab","ba"),List.of("x")),method.apply(words));
        }
    }
    @Test void noImplicitNormalizationOrCaseFolding() {
        String[] words={"é","e\u0301","A","a","a!","!a"};
        var expected=List.of(List.of("é"),List.of("e\u0301"),List.of("A"),List.of("a"),List.of("a!","!a"));
        assertEquals(expected,AnagramGroups.sortedUnits(words));assertEquals(expected,AnagramGroups.sortedCodePoints(words));
    }
    @Test void longStringsAndManyIdenticalGroups() {
        String a="a".repeat(100000)+"b",b="b"+"a".repeat(100000);
        String[] words={a,b,"a".repeat(100001)};
        assertEquals(List.of(List.of(a,b),List.of(words[2])),AnagramGroups.lowercaseFrequency(words));
        assertEquals(AnagramGroups.lowercaseFrequency(words),AnagramGroups.sortedUnits(words));
        String[] many=new String[10000];Arrays.fill(many,"ab");
        var result=AnagramGroups.lowercaseFrequency(many);assertEquals(1,result.size());assertEquals(10000,result.get(0).size());
    }
}
