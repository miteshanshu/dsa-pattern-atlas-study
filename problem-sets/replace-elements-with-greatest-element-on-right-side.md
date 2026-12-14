# Replace Elements with Greatest Element on Right Side

[Official problem 1299](https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/), Easy. Replace each component with the greatest original component strictly to its right. The final component has no right-side value and becomes minus one. Return the resulting array.

The official length is one through ten thousand. Original values are between one and one hundred thousand. The examples are `[17,18,5,4,6,1]` becoming `[18,6,6,6,1,-1]`, and `[400]` becoming `[-1]`. Strictly right excludes the current value even if it is larger than every later value.

## Required concepts and recognition

Adjacent outputs depend on heavily overlapping suffixes. A direct method searches each suffix again. A reverse traversal makes the next required suffix an extension of the one already summarized. One maximum is enough because the output asks only for the greatest value, not every suffix member or its position.

I also fix ownership before choosing the implementation. The replacement methods deliberately mutate the supplied array and return that same object. A separate fresh-output alternative is available for callers that need input preserved; it produces the required values under a different ownership contract. Read the [reverse traversal guide](../patterns/reverse-traversal.md).

## Hints in increasing detail

1. Which original positions contribute to output i? Is i itself included?
2. Compare the strict suffixes for neighboring positions. What one summary survives?
3. Visit from the right so that the needed suffix maximum is already known.
4. Emit that old maximum before extending it with the current original value. Save that value before an in-place overwrite.

## Approach 1, forward suffix rescanning

At each position, scan all later original components and find their maximum. Writing the current position does not damage any future suffix because those suffixes start farther right. Handle the final minus-one output after the scans.

```java
  public static int[] replaceRightByRescan(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < values.length - 1; i++) {
      int best = values[i + 1];
      for (int j = i + 2; j < values.length; j++) best = Math.max(best, values[j]);
      values[i] = best;
    }
    if (values.length > 0) values[values.length - 1] = -1;
    return values;
  }
```

The first later component seeds best, so negative course inputs do not need a guessed lower-bound sentinel. This direct mutating baseline is correct. Its repeated suffix reads are the inefficiency.

## Approach 2, reverse reuse in place

Seed the summary from the original last component before changing that last output to minus one. At an earlier position, the summary is already the correct strict-right answer. Save the current original value, write the answer, then extend the summary with the saved value.

```java
  public static int[] replaceRightInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) return values;
    int rightMaximum = values[values.length - 1];
    values[values.length - 1] = -1;
    for (int i = values.length - 2; i >= 0; i--) {
      int original = values[i];
      values[i] = rightMaximum;
      rightMaximum = Math.max(rightMaximum, original);
    }
    return values;
  }
```

Updating before writing would include the current value in its own output. Updating after writing from values[i] instead of saved original would lose the old contribution. On `[2,9,1]`, losing original nine produces a wrong answer at position zero.

## A separate fresh-output contract

When mutation is forbidden, allocate result slots and keep reading the unchanged input. The same dependency order still works, but no saved original temporary is needed for an input overwrite because no input slot is written.

```java
  public static int[] rightMaximumCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] result = new int[values.length];
    if (values.length == 0) return result;
    result[values.length - 1] = -1;
    int rightMaximum = values[values.length - 1];
    for (int i = values.length - 2; i >= 0; i--) {
      result[i] = rightMaximum;
      rightMaximum = Math.max(rightMaximum, values[i]);
    }
    return result;
  }
```

The [complete compiled class](../04-arrays/src/main/java/atlas/arrays/ArrayTraversalPatterns.java) contains all owners and imports. Run `mvn -pl 04-arrays -am test`. The first two methods implement deliberate replacement in the caller's object. The third is explicitly a course read-only alternative, not a claim that the official replacement wording grants a different mutation policy.

All course methods reject null and accept emptiness and arbitrary int values. The official positive nonempty domain is a narrower subset. The methods assume no concurrent external mutation. Maxima require comparisons, not addition, so signed extrema do not create arithmetic overflow.

## Correctness

For the direct method, before processing i, only earlier positions have been replaced. Every position after i still contains its original value. Scanning exactly that strict suffix therefore finds the required maximum. Writing at i preserves the same property for the next position. The final sentinel is separately correct because its suffix is empty.

For the reverse methods, before processing i, rightMaximum is the maximum of original positions strictly after i. Initialization uses the original last component, establishing the invariant before i=n-2. Emitting rightMaximum gives the correct output. Taking the maximum with the current original value then represents exactly the suffix required for i-1. The in-place method saves that original before writing; the copy method reads it from unchanged input. All required earlier indices are visited by a decreasing finite loop. The final output and singleton case are handled before the loop. Empty input has no output positions.

## Detailed dry run

![Diagram: replace elements with greatest element on right side](diagrams/replace-elements-with-greatest-element-on-right-side.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: 17, 18, 5, 4, 6, 1<br/>Output final -1; retain original 1"] --> B["i = 4, original 6<br/>Write 1, then maximum becomes 6"]
 B --> C["i = 3, original 4<br/>Write 6; maximum stays 6"]
 C --> D["i = 2, original 5<br/>Write 6; maximum stays 6"]
 D --> E["i = 1, original 18<br/>Write 6, then maximum becomes 18"]
 E --> F["i = 0, original 17<br/>Write 18<br/>Return 18, 6, 6, 6, 1, -1"]
```

</details>

[Editable official-example source](diagrams/replace-elements-with-greatest-element-on-right-side.mmd). At index one, the original eighteen must not appear in its own answer; the strict-right maximum is six. Only after writing six does eighteen enter the state needed by index zero.

## Sentinel and domain boundaries

Minus one is the final-output marker, not a universally smallest int. A concise implementation seeded with minus one can work under the official positive-input promise, but that same seed is invalid for the broader course domain.

![Diagram: right maximum sentinel domain](diagrams/right-maximum-sentinel-domain.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Generalized input:<br/>-5, -7<br/>Outside official positive domain"] --> B["Index 0 needs original suffix -7<br/>Correct output: -7, -1"]
 B -->|"Wrong-seed counterexample"| C["Treat seed -1 as a real suffix value<br/>max of -1 and -7 is -1"]
 C --> D["This gives wrong output -1, -1"]
 D --> E["Fix: seed from an actual original suffix value<br/>Keep the final-output sentinel separate"]
```

</details>

[Editable domain-counterexample source](diagrams/right-maximum-sentinel-domain.mmd). The implementation avoids the issue by seeding from a real original suffix value. A legitimate earlier maximum may itself equal minus one; its meaning is determined by position, not by treating every minus one as missing data.

## Complexity and choice

The direct baseline reads suffix lengths n-1, n-2, down to one, totaling n(n-1)/2 suffix value reads for nonempty input. Its running time is Theta(n^2) as n grows. It mutates in place and uses O(1) auxiliary state.

The reverse methods use constant initialization and n-1 constant-work iterations for nonempty input, giving Theta(n) time. The mutating method retains O(1) auxiliary state and returns the original object. The copy returns n new int slots plus O(1) working state. All empty cases have constant work. The copy is not asymptotically faster than the mutating reverse version; it changes ownership and allocation.

Sorting would destroy the original meaning of to the right. Reversing the actual array would also change that meaning. The optimization only changes visit order and retained state, not the problem's positions.

## Edge cases and common mistakes

A singleton becomes `[-1]`. Increasing, decreasing and equal-valued arrays exercise different maximum updates. The current value must be excluded. Duplicate maxima remain valid. Empty and negative arrays are deliberate course extensions, and null is rejected.

Do not replace the last component before retaining its original value, merge the output sentinel into suffix state, update from a newly overwritten component, or confuse reading backward with two-pointer swapping. Aliases see the mutating methods' writes. Use the fresh method when that is not allowed.

## Verification and judge mapping

Tests cover both official examples, emptiness, singleton, repeated maxima, strict exclusion, increasing/decreasing arrangements, overwritten-value loss, negative sentinel counterexamples, zeros, full signed extrema and explicit result identity. All 5461 arrays of lengths zero through six over the four-value signed alphabet `{-2,-1,0,2}` are checked against independent suffix maximum oracles, along with 4000 seeded full-int arrays. The linear variants are separately checked at the official maximum length and value. Those maximum-size fixtures are not claimed for the quadratic baseline.

The actual Java judge method is `public int[] replaceElements(int[] arr)` in Solution. Use the mutating direct or reverse method body under that name, with its Objects import, for a self-contained adaptation. The course package/class is not an unchanged judge submission. The fresh-copy method is a separately labeled ownership alternative.

[Array Traversal](../04-arrays/notes/01-array-traversal.md) | [Direction comparison](../comparisons/forward-vs-reverse-traversal.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)
