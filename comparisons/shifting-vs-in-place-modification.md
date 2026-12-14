# Element Shifting and In-place Modification are different axes

## The decision

Element Shifting describes movement caused by a positional edit. In-place Modification describes changing the supplied storage. They are not mutually exclusive alternatives. An ordered block insertion can do both. A fresh inserted copy preserves the same sequence meaning in different storage. A stable compaction can modify input while avoiding repeated whole-suffix shifts.

I compare concrete methods only after fixing the required sequence, active range, order and ownership. A lower workspace number does not make a mutating method interchangeable with a read-only one.

## Compare the actual contracts

| Check | Fresh copy | Same-object edit |
|---|---|---|
| Input | Every component of values is used | Only the first size slots are used |
| Result | New exactly sized array | Same storage, returned new size |
| Old data | Both source objects stay unchanged | Storage changes; separate block stays unchanged |
| Alias | values and block may be the same object | block must not be storage |
| Length | A new object has n+k slots | Original capacity stays fixed |
| Prefix | Copied to new slots | Left untouched |
| Suffix | Copied k positions later | Shifted k positions later, high to low |
| Space | n+k returned slots and constant working state | Constant working state, no result allocation |

These inputs are not silently interchangeable. If a buffer has inactive slots, feeding its entire storage to insertedCopy would treat them as actual sequence components. Preparing a separate copy of the used prefix adds its own allocation and work. Compare that full caller workflow honestly.

## Fresh reference implementation

```java
  public static int[] insertedCopy(int[] values, int gap, int[] block) {
    Objects.requireNonNull(values, "values");
    Objects.requireNonNull(block, "block");
    if (gap < 0 || gap > values.length) throw new IndexOutOfBoundsException("gap");
    int[] result = new int[Math.addExact(values.length, block.length)];
    for (int i = 0; i < gap; i++) result[i] = values[i];
    for (int i = 0; i < block.length; i++) result[gap + i] = block[i];
    for (int i = gap; i < values.length; i++) result[block.length + i] = values[i];
    return result;
  }
```

## Mutating reference implementation

```java
  public static int insertBlock(int[] storage, int size, int gap, int[] block) {
    checkSize(storage, size);
    Objects.requireNonNull(block, "block");
    if (gap < 0 || gap > size) throw new IndexOutOfBoundsException("gap");
    if (block == storage) throw new IllegalArgumentException("block aliases storage");
    if (block.length > storage.length - size)
      throw new IllegalStateException("insufficient capacity");
    if (block.length == 0) return size;
    for (int read = size - 1; read >= gap; read--) storage[read + block.length] = storage[read];
    for (int i = 0; i < block.length; i++) storage[gap + i] = block[i];
    return size + block.length;
  }
```

Both excerpts belong to [ArrayRangeEdits](../04-arrays/src/main/java/atlas/arrays/ArrayRangeEdits.java), including its checkSize helper and imports. They are not standalone classes. Run `mvn -pl 04-arrays -am test`. No method permits concurrent external mutation. Checked addition prevents an unrepresentable fresh length, not allocation failure from insufficient memory.

## Same ordered sequence, different storage

Fresh values `[2,8,10]`, block `[4,6]` and gap one produce new `[2,4,6,8,10]` while values stays `[2,8,10]`. With capacity seven and active size three, insertBlock produces that same five-component active sequence in the original storage. Old inactive components outside the new used prefix stay untouched.

![Diagram: shifting vs in place modification](diagrams/shifting-vs-in-place-modification.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Required sequence<br/>Insert block 4,6 into 2,8,10<br/>at gap 1"] --> B["Fresh copy<br/>New five-slot result: 2,4,6,8,10<br/>Old three-slot input stays unchanged"]
 B --> C["Different storage contract<br/>Spare-capacity same-object edit<br/>Used prefix becomes 2,4,6,8,10"]
 C --> D["Both preserve sequence order<br/>Both move the old suffix<br/>Only one writes caller storage"]
 D --> E["Another same-object algorithm<br/>Sorted compaction keeps run representatives<br/>It need not shift a whole suffix per deletion"]
 E --> F["Compare output and ownership first<br/>Then count movement, clearing,<br/>temporary slots and returned slots"]
```

</details>

[Editable comparison source](diagrams/shifting-vs-in-place-modification.mmd). Each transition changes which concrete method is being discussed. It is not a claim that one caller should execute all methods in sequence.

## Movement and correctness

The fresh method has disjoint output ranges for old prefix, inserted block and shifted suffix. None of its writes can change its inputs, so aliasing between those two read-only sources is safe.

The same-object method must preserve a live overlapping source. High-to-low suffix reads keep all lower future sources intact. It writes the separate block only after the entire old suffix is safe. The explicit source-alias rejection prevents that block from changing during the shift. Failure checks precede every write.

Stable interval erasure reverses the direction: moving left from low source to high preserves the later unread suffix. Its chosen clear happens beyond the new used prefix. These directional arguments prove values and order, not just object identity.

## Where compaction changes the algorithm

Repeated deletion closes one gap at a time and may move the same survivors repeatedly. Sorted run compaction instead writes each new representative once into the settled prefix. Both modify input and can use constant working state; repeated deletion can be quadratic, while checked compaction remains linear across its validation and write passes.

The fixed-length [zero-expansion problem](../problem-sets/duplicate-zeros.md) is another contract. Its reverse method settles a truncated expanded sequence from the back. Its extra-array method copies back and therefore also changes the original object, but uses linear temporary storage. The words mutation and constant-space must not be treated as synonyms.

## Cost comparison

For n used input values and k inserted values, fresh copying takes Theta(n+k) time and result slots. For k>0, spare-capacity insertion at p takes Theta(n-p+k) time and constant auxiliary state. An empty block is constant in the mutating method but still requires a fresh copy of n values in the fresh-output method.

For positive-width erasure [f,t), this helper moves n-t survivors and clears t-f slots, Theta(n-f) total. It does not claim suffix erasure is constant while promising to clear all removed positions. A different clearing policy would have a different contract and cost.

## Selection, failure cases and interview checks

Choose fresh output when preserving the original matters or read-only sources alias. Choose the same-object block edit only with spare capacity, its nonaliasing source and permission to mutate. Use batched movement for one contiguous edit. Use compaction when a proven read/write boundary can build the entire survivor prefix directly.

Neither method creates capacity in a full array. Neither is a concurrent snapshot. An unsorted input cannot use adjacent-run uniqueness without another strategy. Reordered end replacement cannot replace stable unique-prefix output. A returned size must be kept, and ignored trailing slots must not be tested as output.

Can I name the next original value each write must preserve? Can I explain why fresh sources may alias but the mutable block source may not? Have I counted caller-side clones, output slots, validation and clearing? Can I state whether the result is a complete fixed-length object or only a prefix?

[Element Shifting](../patterns/element-shifting.md) | [In-place Modification](../patterns/in-place-modification.md) | [Source note](../04-arrays/notes/02-insertion-and-deletion.md) | [Repository root](../README.md)
