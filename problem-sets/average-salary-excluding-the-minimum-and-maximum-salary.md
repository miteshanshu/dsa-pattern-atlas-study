# Average Salary Excluding the Minimum and Maximum Salary

[Official problem 1491](https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/), Easy. Find the mean after excluding the smallest and largest salary. I do not need a sorted employee list. I need a total and two values to subtract from it.

The official array has 3 through 100 unique salaries. Each is between 1000 and 1000000. Answers within 10^-5 of the actual answer are accepted. Its examples are `[4000,3000,1000,2000]` giving `2500.00000`, and `[1000,2000,3000]` giving `2000.00000`. The first leaves 3000 and 2000; the second leaves only 2000.

## Required concepts and recognition

Read [Maximum & Minimum Element](../04-arrays/notes/03-maximum-and-minimum-element.md), [Single-Pass Tracking](../patterns/single-pass-tracking.md) and the earlier [traversal note](../04-arrays/notes/01-array-traversal.md). Know how a running sum and prefix extrema change when one value arrives. Java division also matters here. An integer result converted to double after division has already lost its fractional part.

The clue is a final aggregate after a fixed number of exclusions. Total, minimum and maximum summarize everything that affects the result. Each can absorb the same next value independently. This is loop fusion with a sufficient summary, not sliding window or an ordered-pair search. The exclusion does not depend on where an employee appears.

## Hints in increasing detail

1. What would you subtract from the total if the two excluded salaries were already known?
2. Can separate minimum, maximum and sum scans give those three numbers without changing the input?
3. Can the three summaries consume each next value in one loop? What should initialize the bounds?
4. Subtract one minimum and one maximum from a long total, then divide by n-2 using floating-point division. Keep the exclusion count separate from the number of distinct values.

## Contract and ownership

The course methods deliberately support more than the official statement. They accept any positive int salaries, allow duplicates, and require at least three positions. They remove one occurrence of each extreme. When every value is equal, two different positions are still excluded. This is a course rule for the extended domain, not an extra claim about the official unique-input statement.

Null throws NullPointerException. A short array or nonpositive salary throws IllegalArgumentException. Neither method writes any input slot, including before an exception. The caller must not change the array concurrently. Returned values are double means, not formatted decimal strings.

## Approach 1, three direct scans

Find the minimum, find the maximum, then compute the total. The first scan also validates every salary. All later work therefore reads valid positive values. Seed each bound from the first actual salary rather than an unrelated zero.

This baseline is already linear. Three complete scans add their costs. There is no nested per-employee query. Sorting would calculate an ordering the answer does not need and would need an ownership decision before rearranging caller data.

## Approach 2, fuse the summaries

Validate and seed from the first salary. Before each later iteration, total is the sum of the consumed prefix, minimum is its smallest value and maximum is its largest. Validate the new salary, add it once, and compare it independently against both bounds. After the loop, subtract the two excluded contributions and divide by the number of remaining positions.

The improvement removes separate traversals. It does not change linear time into a smaller asymptotic class, and it is not a promise about measured speed on every machine. The [comparison guide](../comparisons/fused-tracking-vs-repeated-queries.md) separates this case from genuinely repeated quadratic queries.

## Complete Java implementation

```java
package atlas.arrays;

import java.util.Objects;

/** Removes one minimum occurrence and one maximum occurrence; accepts positive int salaries. */
public final class SalaryTrackingPractice {
  private SalaryTrackingPractice() {}

  public static double averageWithThreePasses(int[] salary) {
    requireLength(salary);
    int minimum = salary[0];
    for (int value : salary) {
      requirePositive(value);
      if (value < minimum) minimum = value;
    }
    int maximum = salary[0];
    for (int value : salary) {
      if (value > maximum) maximum = value;
    }
    long total = 0;
    for (int value : salary) total += value;
    return (double) (total - minimum - maximum) / (salary.length - 2);
  }

  public static double average(int[] salary) {
    requireLength(salary);
    requirePositive(salary[0]);
    int minimum = salary[0];
    int maximum = salary[0];
    long total = salary[0];
    for (int i = 1; i < salary.length; i++) {
      int value = salary[i];
      requirePositive(value);
      total += value;
      if (value < minimum) minimum = value;
      if (value > maximum) maximum = value;
    }
    return (double) (total - minimum - maximum) / (salary.length - 2);
  }

  private static void requireLength(int[] salary) {
    Objects.requireNonNull(salary, "salary");
    if (salary.length < 3) throw new IllegalArgumentException("two exclusions need a survivor");
  }

  private static void requirePositive(int value) {
    if (value <= 0) throw new IllegalArgumentException("salary must be positive");
  }
}
```

This is the exact [compiled class](../04-arrays/src/main/java/atlas/arrays/SalaryTrackingPractice.java), including both validation helpers and its package/imports. Run `mvn -pl 04-arrays -am test` from the repository root. [ExtremaTrackingDemo](../04-arrays/src/main/java/atlas/arrays/ExtremaTrackingDemo.java) prints both approaches on the first official example, along with duplicate and wide-sum course cases.

## Why it works

The separate scans find the actual bounds because each replaces its current candidate exactly when a better value appears. Its final sum includes every salary once. The fused loop maintains the same three facts together. Initialization represents exactly the first position. Adding a new value extends the sum, while minimum and maximum comparisons extend the corresponding bounds to the same larger prefix. The index increases until the whole array is consumed.

Subtracting one minimum and one maximum removes exactly the required two contributions. There are n-2 remaining positions. This denominator is positive because length was checked. Duplicates do not change the algebra under the course rule. The calculation does not try to remove every position equal to either extreme.

## Detailed dry run

![Diagram: average salary excluding the minimum and maximum salary](diagrams/average-salary-excluding-the-minimum-and-maximum-salary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Salary: 4000, 3000, 1000, 2000<br/>Seed total 4000; min 4000; max 4000"] --> B["Read 3000<br/>total 7000; min 3000; max 4000"]
 B --> C["Read 1000<br/>total 8000; min 1000; max 4000"]
 C --> D["Read 2000<br/>total 10000; min 1000; max 4000"]
 D --> E["Remove one minimum and one maximum<br/>Retained total: 10000 - 1000 - 4000 = 5000<br/>Survivors: 4 - 2 = 2"]
 E --> F["Double division: 5000 / 2 = 2500.0<br/>Original salaries were not changed"]
 style F fill:#e5f2ed,stroke:#347568
```

</details>

[Editable diagram source](diagrams/average-salary-excluding-the-minimum-and-maximum-salary.mmd). The total, minimum and maximum always describe the same consumed prefix. The final 5000 is the retained total, not a salary bound.

The second official example finishes with total 6000, minimum 1000 and maximum 3000. Its retained total is 2000 and its denominator is one. It returns 2000.0 without a special three-element branch.

## Remove one occurrence, not every extreme

![Diagram: salary remove one not all](diagrams/salary-remove-one-not-all.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Course extension: 2, 2, 2, 10, 6<br/>Duplicates are allowed here"] --> B["Remove one occurrence of each extreme<br/>One 2 and one 10 leave<br/>Survivors: 2, 2, 6"]
 B --> C["Retained total 10; survivor count 3<br/>Correct average: 10 / 3"]
 C -. "Different rule, restart the input" .-> D["A different question removes<br/>every extreme occurrence<br/>Only the 6 remains"]
 D --> E["Its average would be 6.0<br/>The two exclusion rules<br/>give different answers"]
 style C fill:#e5f2ed,stroke:#347568
 style D fill:#fce9e7,stroke:#ca382f
```

</details>

[Editable diagram source](diagrams/salary-remove-one-not-all.mmd). This is deliberately outside the official uniqueness promise. With the course exclusion rule, the retained positions contain 2, 2 and 6. A strict-interior filter would answer a different question.

On `[7,7,7,7]`, subtracting two sevens leaves two sevens, whose mean is still seven. Filtering every minimum/maximum would remove everything. Do not borrow the boundary-frequency finalization from the [strict-interior practice](count-elements-with-strictly-smaller-and-greater-elements.md).

## Arithmetic and complexity

A long accumulator matters for the larger course domain. Even three Integer.MAX_VALUE salaries overflow an int total. A Java array's length and each positive int value are at most Integer.MAX_VALUE. Their product is below Long.MAX_VALUE, so even that upper bound on a positive total fits long. The two subtractions leave a nonnegative retained total. This is an arithmetic bound, not a claim that every theoretically indexed array can actually be allocated.

Cast the retained total before division. For the course input `[1,2,3,9]`, the retained total is five and the denominator is two. Integer division would give two; double division gives 2.5. A double can round values, so do not promise exact decimal representation for arbitrary inputs. The official judge supplies its numeric tolerance.

For valid n-element input, the baseline executes three n-element scans and the fused method executes one initialization plus n-1 iterations. Both take Theta(n) time in best and worst cases, use O(1) auxiliary state and return one scalar. Validation is included. Invalid inputs may stop earlier when an error is found. Neither approach allocates a sorted copy or changes the caller's array.

## Edge cases, mistakes and failure conditions

Length three leaves one salary. Repeated extrema and all-equal arrays exercise the course exclusion rule. Increasing, decreasing and shuffled inputs produce the same mean for the same multiset. Large positive values require the long total. Zero and negative values are outside this course contract, even though min/max comparisons alone could handle them.

Do not divide by the original length, count distinct salaries as survivors, accumulate into int before assigning to long, or cast after integer division. Do not claim this summary can list all remaining employees or answer arbitrary subarray means. Those outputs require other retained information.

## Verification and Java judge mapping

[Tests](../04-arrays/src/test/java/atlas/arrays/SalaryTrackingPracticeTest.java) check both official examples, all-equal and repeated-extreme course cases, fractional division, 1000 maximum-int salaries, invalid lengths, null and nonpositive salaries at every position of a four-element fixture. Inputs are checked unchanged after both successful results and invalid-salary failures.

Both methods are compared against an independent sorted-copy oracle. It sums only the interior sorted positions with BigInteger, divides with BigDecimal and then compares doubles. It covers all 3267 arrays of lengths three through seven over `{1,2,3}`, plus 4000 seeded positive-int arrays. Both implementations also run on a unique official maximum-length/range fixture and its reversal. These are local automated checks, not a claim of an online accepted submission.

The actual Java judge entry is `public double average(int[] salary)` in Solution. To adapt the complete class, remove the package declaration, rename the class to Solution, remove the private SalaryTrackingPractice constructor, and make average an instance method by removing its static modifier. Retain the Objects import and both private validation helpers. Other static methods may remain. Leaving the old constructor name behind would not compile, and keeping a private Solution constructor would prevent ordinary judge instantiation. The supplied course class is not an unchanged judge submission.

## Revision and interview checks

Can I state the prefix facts for all three summaries? Why are three passes already linear? Why does the duplicate extension subtract only two values? Where does the conversion to double happen? What exactly does the official uniqueness promise allow me to assume? If the caller asks for remaining employees rather than their mean, this scalar summary no longer answers the whole question.

[Source note](../04-arrays/notes/03-maximum-and-minimum-element.md) | [Tracking guide](../patterns/single-pass-tracking.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)
