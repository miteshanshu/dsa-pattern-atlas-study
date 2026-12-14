# Multiple Variable Tracking

Several variables are useful only when they preserve the information the answer needs. For [Second Largest / Smallest](../04-arrays/notes/04-second-largest-smallest.md), one minimum and maximum are not enough. I also need the next rank on each side, a duplicate policy and a way to represent a missing rank.

This is the exact mapped label for source row 04.04. It overlaps [Single-Pass Tracking](single-pass-tracking.md). The names are not rival complexity classes. One says that the state is carried through a traversal. The other draws attention to several fields that must remain consistent together.

## Recognition signals and prerequisites

Start with [Linear Scan](linear-traversal.md), [method contracts](method-contracts.md) and the previous [extrema note](../04-arrays/notes/03-maximum-and-minimum-element.md). Try a small state when the final answer needs a fixed number of ranks, counters, totals or flags, and a new element can update those facts without rereading the earlier values.

The request has to say what those facts mean. Two distinct maxima are different from two maximum occurrences. First original indices are different from values alone. One global pair cannot answer an arbitrary range query. A variable count that grows with input is not constant auxiliary space just because there is one loop.

## Define one prefix and one state

For distinct second ranks, before index i the fields summarize positions zero through i-1. smallest and largest always exist. secondSmall exists only if that prefix contains at least two distinct values; it is the least value strictly above smallest. secondLarge is the symmetric greatest value strictly below largest.

The presence flags belong to that same prefix. A primitive placeholder has no rank meaning while its flag is false. Zero is a convenient stored bit pattern, not a special excluded value. At return, OptionalInt carries absence separately from any signed int payload.

## Dependency between writes

When a new maximum arrives, old largest must become secondLarge. That dependency determines the write order. Replacing largest first and then reading it does not recover the old value. The minimum side has its own corresponding dependency, and both blocks must describe the same enlarged prefix when the loop iteration ends.

![Diagram: multiple variable tracking](diagrams/multiple-variable-tracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Prefix: 4, 2<br/>max 4; second max 2<br/>Next value is 9"] --> B["Wrong write order<br/>max becomes 9 first<br/>second max copies 9"]
 B --> C["Wrong retained ranks: 9, 9<br/>The old maximum 4 is lost<br/>Distinctness is broken"]
 C -. "Use the old state instead" .-> D["second max copies old max 4<br/>Then max becomes 9<br/>Correct ranks: 9, 4"]
 D --> E["Minimum side is independent<br/>min 2; second min 4<br/>All fields describe one prefix"]
 style B fill:#fce9e7,stroke:#ca382f
 style C fill:#fce9e7,stroke:#ca382f
 style D fill:#e5f2ed,stroke:#347568
```

</details>

[Editable write-order diagram](diagrams/multiple-variable-tracking.mmd). The failure is concrete: prefix `[4,2]` followed by nine must retain maxima nine and four, not nine and nine. The unchanged minimum side still has two and four.

The following exact method depends on the SecondRanks record and the absent/ranks helpers in the [complete compiled class](../04-arrays/src/main/java/atlas/arrays/SecondExtrema.java). It is a method excerpt, not a standalone Java file. The source note contains the whole class and its alternate contracts.

## Template implementation

```java
public static SecondRanks distinctByTracking(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 2) return absent();
    int smallest = values[0];
    int largest = values[0];
    int secondSmall = 0;
    int secondLarge = 0;
    boolean hasSmall = false;
    boolean hasLarge = false;
    for (int i = 1; i < values.length; i++) {
      int value = values[i];
      if (value < smallest) {
        secondSmall = smallest;
        hasSmall = true;
        smallest = value;
      } else if (value > smallest && (!hasSmall || value < secondSmall)) {
        secondSmall = value;
        hasSmall = true;
      }
      if (value > largest) {
        // The old maximum becomes the second rank before the maximum changes.
        secondLarge = largest;
        hasLarge = true;
        largest = value;
      } else if (value < largest && (!hasLarge || value > secondLarge)) {
        secondLarge = value;
        hasLarge = true;
      }
    }
    return ranks(hasSmall, secondSmall, hasLarge, secondLarge);
  }
```

## How to adapt the state without changing the question

For positional second ranks, initialize two occurrences from two positions. Equality can fill the second rank, so the strict duplicate guards change. The read-only positional baseline excludes one extreme index. It must not remove every occurrence of that extreme value.

For [Third Maximum Number](../problem-sets/third-maximum-number.md), add a third distinct rank and its presence flag. New first demotes old second to third before moving old first to second. New second demotes old second before replacement. Ignore values already occupying retained ranks. If third is missing at exit, return first, as its actual statement requires.

For [Maximum Product of Two Elements](../problem-sets/maximum-product-of-two-elements-in-an-array.md), equal values at two positions are allowed. Under the official positive bounds, the two largest occurrences suffice. The labelled full-signed course extension also tracks the two smallest, because two negative shifted values can beat the positive pair. Numeric width and rank state solve different problems; both need a contract.

## Proof, termination and memory

Initialization must make every existing field true of the initial prefix. For a distinct maximum pair seeded with one value, first exists and second does not. For each next value, consider new first, new second, equality, and no improvement. Saving old first before replacement preserves the lost rank. Strict equality handling preserves distinctness. Apply the symmetric proof to the minimum side.

The index increases until it reaches the fixed length. At exit the prefix is the whole input. The return type makes any missing second rank explicit. The four core algorithms keep a fixed number of primitives and return a fixed-size record, so both auxiliary and output storage are O(1).

Separate rank scans and fused rank tracking both take Theta(n) time. Fewer passes can matter operationally, but do not claim a smaller Big O. The pair-product baseline instead enumerates all pairs and really has quadratic work. State size alone does not prove the time bound; count the actual iterations.

## Failure conditions and verification

This fixed-size state does not retain all values, every original index, an arbitrary k-th order statistic, or extrema for many historical subranges. A heap, selection procedure or other structure may be appropriate for a different contract, but those later source rows require their own treatment.

Check negative-only input, duplicates at both ranks, a new extreme late in the input, all-equal input, a real MIN_VALUE answer, missing ranks and input preservation. Compare against an independent sorted or set oracle rather than only comparing two copies of the same update logic. The core tests exhaust 21845 small arrays and include seeded full-int and length-100000 course cases.

## Revision and interview checks

Which prefix does each field describe? Which fields must move before another field changes? What does equality mean for this answer? Is missing state separate from a real value? Are the minimum and maximum updates independent? Does the final result need values, positions or multiplicities? Have fewer scans been mistaken for less asymptotic work?

[Source note](../04-arrays/notes/04-second-largest-smallest.md) | [Bounds versus ranked state](../comparisons/bounds-vs-ranked-state.md) | [Recognition guide](../PATTERN-RECOGNITION.md) | [Repository root](../README.md)
