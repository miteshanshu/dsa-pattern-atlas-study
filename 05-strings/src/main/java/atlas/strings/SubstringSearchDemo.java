package atlas.strings;

import java.util.Arrays;

public final class SubstringSearchDemo {
    private SubstringSearchDemo() { }
    public static void main(String[] args) {
        String text = "abababac", pattern = "ababac";
        System.out.println(SubstringSearch.bruteForce(text, pattern));
        System.out.println(SubstringSearch.kmp(text, pattern));
        System.out.println(SubstringSearch.zSearch(text, pattern));
        System.out.println(SubstringSearch.rabinKarp(text, pattern));
        System.out.println(Arrays.toString(SubstringSearch.prefixFunction(pattern)));
        System.out.println(Arrays.toString(SubstringSearch.zFunction(pattern)));
    }
}
