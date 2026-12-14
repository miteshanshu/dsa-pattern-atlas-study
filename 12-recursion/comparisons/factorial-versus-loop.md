# Linear recursion against a loop and a big integer

[Recursion](../README.md) | [Repository root](../../README.md)

## Three shapes for the same product

A factorial can be written three ways. Linear recursion makes one call on `n - 1` and multiplies on the way back. A loop multiplies a running value by 2, 3 and so on up to `n`. An exact big integer does the same loop without any overflow. The tests compare the recursion with the exact big integer for every `n` from 0 to 20, and the modular version with it for every `n` from 0 to 400 under six moduli.

## Where each shape wins

- Reading the definition: the recursion is the definition, so it is easy to check against the statement and to prove by induction.
- A long chain: a loop wins. It uses constant space, and Java has no tail-call removal, so the chain of recursion holds `n + 1` frames. The class limits `n` to 5000 for that reason.
- Large exact values: only a big integer holds them, since a `long` stops at 20!. The recursion with a modulus avoids the problem when only the remainder is needed.
- A chain that shrinks fast: problem 172 calls itself on `n / 5`, so its chain is six calls for `n = 10000`. Recursion costs nothing here, and a loop over the multiples of 5 would do the same work.
- Several smaller calls per step: these are not linear recursion. A step that makes two calls, such as Fibonacci in a later row, forms a tree and can repeat work.

## The stack cost is small here

For the factorial the stack holds `n + 1` frames, at most 21 under the class limit. The modular version is tested at `n = 5000`. Problem 1175 needs at most 76 calls, problem 1359 at most 500, and problem 172 at most 6.

![Diagram: the three shapes](../diagrams/factorial-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recursion: one call, then multiply"] --> B
 B["Loop: multiply a running value"] --> C
 C["Big integer: loop without overflow"] --> D
 D["Same answers on every tested input"] --> E
 E["Choose by chain length and size"]
```

</details>


## Measured against the tests

Every claim here is checked by oracles, not clocks. The tests compare `factorial` and `factorialMod` with exact big integers, compare `trailingZeros` with the zeros at the end of the exact decimal digits for every `n` from 0 to 700, compare the trace with a trace written by loops, and compare each practice class with an exact formula or a search over every arrangement.
