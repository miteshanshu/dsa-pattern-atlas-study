package atlas.strings;

public final class PalindromeDemo {
    public static void main(String[] args) {
        System.out.println(Palindromes.exactUnits("level"));
        System.out.println(Palindromes.filteredAscii("A man, a plan, a canal: Panama"));
        System.out.println(Palindromes.atMostOneUnitDeletion("abca"));
        System.out.println(Palindromes.exactUnits("abca"));
    }
}
