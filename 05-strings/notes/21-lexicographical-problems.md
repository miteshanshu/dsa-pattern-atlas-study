# Lexicographical Problems

[Strings chapter](../README.md) | [Repository root](../../README.md)

## The first difference decides, but the order must be defined

I compare app and apple from left to right. The shared prefix app gives no decision. One string then ends, so app comes first. With apple and apply, the first difference is e against y. Everything after that position is irrelevant to their order.

The source mapping is Character Comparison; Sorting; Greedy. These are three related tools, not three interchangeable solutions. Character comparison defines which result is better. Sorting rearranges independent items under a valid comparator. Greedy fixes an answer prefix only when a better-looking choice still allows a valid completion.

Use the earlier [character frequency](07-character-frequency.md), [subsequence](13-subsequence-checking.md) and [string reversal](02-string-reversal.md) notes as background. This row defines its own ordering and feasibility proofs. The [tool comparison](../../comparisons/lexicographical-comparison-sorting-greedy.md) helps separate the jobs. The [feasible-prefix pattern](../../patterns/lexicographical-feasible-prefix.md) develops the greedy case rather than assuming that sorting always works.

![Diagram: 21 lexicographical problems](../../05-strings/diagrams/21-lexicographical-problems.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Define the ordering
Alphabet and comparison unit"] --> B["Compare existing words
First difference then prefix"]
 B --> C["Rearrange whole tokens?
Prove pair order before sorting"]
 C --> D["Keep a subsequence?
Choose a feasible greedy prefix"]
 D --> E["Check what may change
Do not swap these tools"]
```

</details>

## Define what a character means

Java 17 String.compareTo compares UTF-16 char units. It does not apply a human language's dictionary rules or locale-aware collation. A supplementary code point uses two units. Comparing the emoji represented by D83D DE00 with the single unit E000 puts the emoji first under UTF-16 order because D83D is smaller, even though code point 1F600 is larger than E000. Neither order is a universal definition of a user's alphabet.

The library method below deliberately follows the sign of String.compareTo, not its exact integer difference. Callers ask whether the result is negative, zero or positive. They must not test for exactly -1 from the JDK method.

## Template implementation

```java
    public static int compareUtf16(String left, String right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");
        int common = Math.min(left.length(), right.length());
        for (int i = 0; i < common; i++) {
            if (left.charAt(i) != right.charAt(i))
                return Character.compare(left.charAt(i), right.charAt(i));
        }
        return Integer.compare(left.length(), right.length());
    }
```

For lengths a and b, this comparison uses O(min(a,b)) worst-case unit comparisons and O(1) auxiliary space. It stops earlier on a difference. Equal prefixes need the length check. Null is rejected, while empty strings are valid. The [full implementation](../src/main/java/atlas/strings/Lexicographical.java) and tests include isolated surrogates as units, without calling them valid user-visible characters.

## A custom alphabet is a rank table

In [Verifying an Alien Dictionary](https://leetcode.com/problems/verifying-an-alien-dictionary/), the input supplies a permutation of lowercase English letters. Build rank[letter] once. Compare adjacent words using rank at the first difference, then the same prefix rule. If every adjacent pair is nondecreasing under this total order, transitivity makes the whole sequence sorted. Checking all pairs would repeat work.

Do not compare the words with String.compareTo when the alphabet changes. Do not reject a shorter word merely because the preceding word is longer: zebra can precede apple under a custom alphabet despite different lengths. Length matters only when the entire shorter word is a shared prefix.

```java
    public static boolean isAlienSorted(String[] words, String order) {
        Objects.requireNonNull(words, "words");
        lowercase(order);
        if (order.length() != 26) throw new IllegalArgumentException("alphabet must have 26 letters");
        int[] rank = new int[26];
        Arrays.fill(rank, -1);
        for (int i = 0; i < order.length(); i++) {
            int c = order.charAt(i) - 'a';
            if (rank[c] != -1) throw new IllegalArgumentException("duplicate alphabet letter");
            rank[c] = i;
        }
        for (String word : words) lowercase(word);
        for (int i = 1; i < words.length; i++) {
            String left = words[i - 1], right = words[i];
            int j = 0, common = Math.min(left.length(), right.length());
            while (j < common && left.charAt(j) == right.charAt(j)) j++;
            if (j == common) {
                if (left.length() > right.length()) return false;
            } else if (rank[left.charAt(j) - 'a'] > rank[right.charAt(j) - 'a']) return false;
        }
        return true;
    }
```

The lowercase helper and imports are in the linked full source. The library validates the entire input before returning a sortedness result. An invalid later word is not hidden by an earlier inverted pair. It accepts empty words and an empty sequence; the official adapter rejects those according to problem 953. It verifies the alphabet is exactly a permutation, including rejecting duplicate letters.

If T is the sum of all word lengths and w the number of words, validation and adjacent comparisons take O(T+w+26) time. Each word participates in at most two neighboring comparisons. The fixed rank table takes O(26) space. The method neither sorts nor mutates the words.

## Sorting depends on the final objective

For [Largest Number](https://leetcode.com/problems/largest-number/), sorting numbers descending gives the wrong result on 3 and 30: 303 is smaller than 330. Descending ordinary string order also fails on 12 and 121 because it places 121 first and gives 12112 rather than 12121.

Compare the two concatenations instead. Put a before b when ab is greater than ba. Java's ascending object sort therefore receives (b+a).compareTo(a+b). The [pair-order worked example](../../worked-examples/concatenation-pair-order.md) proves the comparator and follows 3,30,34,5,9. It also explains why equal pair outcomes do not mean equal input items.

```java
    public static String largestConcatenation(int[] numbers) {
        Objects.requireNonNull(numbers, "numbers");
        String[] parts = new String[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) throw new IllegalArgumentException("negative number");
            parts[i] = Integer.toString(numbers[i]);
        }
        if (parts.length == 0) return "";
        // Compare the result of the pair, not each number or each string alone.
        Arrays.sort(parts, (a, b) -> (b + a).compareTo(a + b));
        if (parts[0].equals("0")) return "0";
        return String.join("", parts);
    }
```

No large integer is parsed from the answer or a concatenated pair. The input is copied into a String array, so sorting does not mutate it. All-zero input returns a single zero, not a run of leading zeros. Empty input returns an empty string in the library; the official adapter requires 1 to 100 numbers, each from 0 to one billion. The library accepts every nonnegative int, including Integer.MAX_VALUE.

With n tokens and at most d digits per token, sorting uses O(n log n) comparisons in the Java 17 object-sort implementation's worst-case comparison model. Each pair construction and comparison uses O(d) work and temporary text, giving O(n d log n + n d) time. Stored token text and output require O(n d) space, with O(n) sort references and O(d) temporary pair text at a time. Here d is at most 10 for int values. Do not call it constant-space just because the comparator is one line.

## Greedy needs a recovery rule

In [Remove Duplicate Letters](https://leetcode.com/problems/remove-duplicate-letters/), sorting the distinct letters is not allowed: the result must remain a subsequence. For cbacdcbc, the answer is acdb, not abcd. The only a is at index 2. A following b must use index 6 and a following c must then use index 7, leaving no d afterward.

Keep a stack of chosen letters and each letter's last index. When a smaller new letter arrives, remove a larger top only if that top occurs again later. A chosen flag prevents duplicates. The [feasible-prefix pattern](../../patterns/lexicographical-feasible-prefix.md) follows the exact decisions for cbacdcbc, proves the exchange, and includes the implementation. The last-occurrence test is the difference between a correct greedy algorithm and simply deleting every larger letter.

## Baselines and failure cases

A direct comparison baseline already scans the common prefix; building every prefix string adds allocations without changing the decision. For largest concatenation, enumerating all n! permutations and joining each result gives an independent small-input oracle, with O(n! n d) work. It is not a useful production method at n=100. For the distinct subsequence, enumerate every subset of positions, keep candidates containing each distinct letter exactly once, and choose the smallest. That is O(2^m m) time for length m. Tests use these independent searches only at small sizes.

Common failures include comparing only lengths, using raw number order, negating an arbitrary comparator result that might be Integer.MIN_VALUE, using subtraction where operands can overflow, sorting a subsequence task, and popping a letter with no later copy. The concatenation comparator returns a String.compareTo result in the reversed argument order; it does not subtract input numbers or parse huge concatenations.

## Practice and validation

[Practice routes and contracts](../../problem-sets/lexicographical-practice.md) link the three official statements and isolated submissions. JUnit checks random UTF-16 comparisons against the JDK, random custom alphabets against rank-encoded strings, all permutations for small number lists, and every subsequence for all ternary strings through length eight. Official judge snippets were compiled and run independently, not merely through the library. These checks do not claim an online accepted submission.

Only source row 05.21 is covered by this teaching. Later String Transformation and other rows remain separate work.
