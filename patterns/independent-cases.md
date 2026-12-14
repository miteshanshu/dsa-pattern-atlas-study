# Independent test cases with state reset

## Central idea

Treat each case as a new invocation of the same contract. Shared input machinery can remain, but case-specific accumulators and answers must be reset.

## Why it works

The state invariant is defined per case. Initialising the total inside the case loop makes the empty prefix zero for every case rather than inheriting the previous case's answer.

## Recognition clues

An initial test count, repeated input records or a judge asking for one answer per independent instance.

## Preconditions

Read the case grammar exactly. Validate counts and distinguish an empty case from missing case data.

## Typical problem types

Count-prefixed array sums and repeated independent queries with no shared mutable result state.

## Template implementation

```java
  public static long[] caseSums(InputStream input) throws IOException {
    FastInput in = new FastInput(input);
    int tests = in.requiredInt();
    if (tests < 0) throw new IllegalArgumentException("Negative test count");
    long[] result = new long[tests];
    for (int t = 0; t < tests; t++) {
      int n = in.requiredInt();
      if (n < 0) throw new IllegalArgumentException("Negative length");
      long total = 0;
      for (int i = 0; i < n; i++) total += in.requiredInt();
      result[t] = total;
    }
    return result;
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/FastInput.java). This class provides `FastInput.caseSums`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

Cases [1,2,3], [], and [-1,-2] must return [6,0,-3]. A reused total would corrupt the latter answers.

## Step-by-step dry run

Read T. For each case, read n, initialise total = 0, consume n values, and save that case's answer.

## Pattern-specific diagram

![Diagram: independent cases](diagrams/independent-cases.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["case 1: reset total; result 6"] --> B["case 2: reset total; result 0"]
 B --> C["case 3: reset total; result -3"]
 C --> D["answers [6, 0, -3]"]
```

</details>

[Editable source](diagrams/independent-cases.mmd).

## Complexity

O(C + T) time for consumed bytes and T cases. The returned answer array uses O(T) output storage; parsing uses a fixed buffer.

## Common variants

Streaming each answer immediately, EOF-terminated cases and shared immutable precomputation used by all cases.

## Common mistakes

Leaving totals or visited arrays dirty, reading one extra case, or treating zero length as a missing token rather than a legitimate case.

## Failure conditions

Some problem instances intentionally share state between operations. Resetting that state would be wrong when the problem describes one evolving system rather than independent cases.

## Alternative patterns

Use an explicit stateful object for an evolving sequence, and document which data persists across operations.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/richest-customer-wealth.md). 

## Related patterns

[Parsing a declared token grammar](input-parsing.md) | [Step-by-step state simulation](state-simulation.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
