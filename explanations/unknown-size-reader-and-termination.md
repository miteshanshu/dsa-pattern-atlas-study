# A reader needs an end contract, not a magic large value

[Lesson](../06-searching-algorithms/notes/12-search-in-infinite-sorted-array.md) · [Repository](../README.md)

![Diagram: A reader needs an end contract, not a magic large value](diagrams/unknown-size-reader-and-termination.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Present values occupy one contiguous prefix"] --> B["END occupies every later index"]
 B --> C["Tag keeps real MAX_VALUE distinct"]
 C --> D["Finite length guarantees a bracket"]
 D --> E["Infinite zeros have no crossing for target 1"]
 E --> F["Machine cap is explicit; overflow is not END"]
```

</details>

An ordinary array provides length. A hidden reader with OptionalInt provides something else: present data at every index before a finite length and END everywhere after it. The algorithm cannot distinguish a missing value from an out-of-range value unless this contract is explicit.

Using Integer.MAX_VALUE as END is safe only when valid data and target cannot collide with it. The premium 702 reference uses a restricted numeric domain according to the independent statement mirror. Its current official metadata confirms its identity and paid access, but the official statement body is not available without access. Do not turn that narrower convention into a generic full-int library contract. Our tagged reader supports a real Integer.MAX_VALUE at index 0 and finds it normally.

A truly infinite nondecreasing sequence need not ever cross a target. All zeros with target 1 is a counterexample. Any finite set of zero probes is also consistent with a sequence whose first 1 occurs after the last probe. An absent answer therefore needs an end marker, a finite cap or another justified promise. Doubling alone cannot supply missing knowledge.

The Java implementation limits hidden length to Integer.MAX_VALUE. Valid data stops by index Integer.MAX_VALUE -1; the final representable index is END. high saturates there instead of wrapping negative. A virtual reader with value=index for index<length tests this without a billion-element allocation. Saturation is an index-safety rule, not permission to silently truncate a larger mathematical source.

Errors are not END. A failed remote request, null result or timeout must remain a failure. The snapshot factory validates nondecreasing order and copies values in O(n); the fast core trusts a stable reader and cannot promise complete validation with logarithmically many probes. Concurrent changes are outside its contract.
