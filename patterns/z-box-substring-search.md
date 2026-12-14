# Z Box Substring Search

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Recognition and preconditions

Z is useful when I need the length of agreement with the whole prefix at many positions. For exact search I create pattern, separator and text, then inspect only the text section. The separator must be outside the input alphabet. Here each char becomes a nonnegative integer and the separator is minus one. A literal `#` is not safe for arbitrary Java strings.

A Z value z[i] is the longest length for which units[0..z[i]) equals units[i..i+z[i]). This implementation defines z[0]=0. Other conventions set it to n, so record the convention before comparing tables.

![Diagram: Z Box Substring Search](../05-strings/diagrams/substring-z-box.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[At position i retain a half open equality box] --> B[Outside the box begin at zero]
 B --> C[Inside the box reuse mirrored Z]
 C --> D[Cap reuse at right minus i]
 D --> E[Compare units after the known agreement]
 E --> F[Move right only when the match extends farther]

```

</details>

[Editable source](../05-strings/diagrams/substring-z-box.mmd).

## Maintain a half-open equality box

Keep [left,right) whose content equals the prefix of the same length. If i>=right, no box knowledge applies and comparison begins at zero. If i<right, position i-left in the prefix already has a computed Z value. Copy at most min(z[i-left],right-i), since equality beyond right is not known. Then compare new units explicitly. If the match extends farther, replace the box.

## Template implementation

```java
    private static int[] zUnits(int[] units) {
        int[] z = new int[units.length];
        int left = 0, right = 0;
        for (int i = 1; i < units.length; i++) {
            if (i < right) z[i] = Math.min(right - i, z[i - left]);
            while (z[i] < units.length - i && units[z[i]] == units[i + z[i]]) z[i]++;
            if (i + z[i] > right) { left = i; right = i + z[i]; }
        }
        return z;
    }
```

The copied prefix is valid by transitivity of the two known equalities. If the old Z value ends before the box boundary, it also supplies the mismatch there. At or beyond the boundary, direct extension proves every newly included unit. The half-open right endpoint makes right-i the number of known units, without a plus-one adjustment.

## Reduce search to prefix agreement

```java
    public static int zSearch(String text, String pattern) {
        validate(text, pattern);
        int m = pattern.length();
        if (m == 0) return 0;
        if (m > text.length()) return -1;
        int total = Math.addExact(Math.addExact(m, 1), text.length());
        int[] joined = new int[total];
        for (int i = 0; i < m; i++) joined[i] = pattern.charAt(i);
        joined[m] = -1; // Impossible UTF-16 unit, unlike any chosen char delimiter.
        for (int i = 0; i < text.length(); i++) joined[m + 1 + i] = text.charAt(i);
        int[] z = zUnits(joined);
        for (int i = m + 1; i < total; i++) if (z[i] >= m) return i - m - 1;
        return -1;
    }
```

A text index t appears at joined index m+1+t. z[i]>=m says all pattern units match there, so i-m-1 is the original offset. Increasing joined positions preserve first occurrence. The separator stops a match from accidentally joining pattern and text. Null, empty and longer-pattern behaviour matches the [main note](../05-strings/notes/12-substring-search.md).

## Worked state and cost

On `ababac`, z is `[0,0,3,0,1,0]`. At i=2, direct comparisons match a,b,a before c differs from b. The new box is [2,5). At i=3, copied z[1]=0 shows no agreement. At i=4, the cap is one; one a is known, then c mismatches b. That gives z[4]=1. The box does not imply every internal position has the whole box length.

Each i does O(1) box work. Successful direct extension past the known right edge advances that edge, which cannot exceed sequence length. There is at most one failed extension comparison per i, so all Z construction is O(length). Joined length is n+m+1, therefore search takes O(n+m) time and space. Both the joined integer array and Z array are allocated. Checked addition rejects int overflow before allocation; memory exhaustion remains possible. The public `zFunction` also converts chars into an integer array and costs O(n) time/space.

## Variants, failure conditions and practice

Z can expose all occurrence positions or solve prefix-period questions, but those are different result contracts. This implementation returns only the first occurrence. A conceptual Z search that builds a copied joined string has the same asymptotic memory cost, not constant space.

Mixing inclusive and half-open right endpoints creates off-by-one bugs. Copying uncapped z[i-left] invents equality outside the proved box. A separator inside the alphabet can create false structural assumptions in reductions. Do not use Z to compare unordered anagram counts.

Use Easy 28 and compare its four approaches on the [practice page](../problem-sets/substring-search-practice.md). Medium 686 and Hard 214 there use KMP reductions instead, so do not imply their ordinary judge solutions run Z. Choose [KMP](kmp-border-search.md) if O(m) search memory matters; choose Z when a full prefix-agreement array is itself useful.
