# Prefix Conversion and Strict Integer Parsing

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## Same output type, different accepted text

Returning an int does not define a parser's contract. Atoi reads a permitted numeric prefix and can ignore the rest. Integer.parseInt requires the complete supplied token to be a valid representation and throws on invalid or out-of-range input. Neither contract is more correct in general. They answer different questions.

![Diagram: choose grammar and overflow policy before implementation](../05-strings/diagrams/integer-parser-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["What does the caller require?"] --> B{"Whole token or prefix?"}
    B -->|Whole token| C["Strict parser with explicit failure"]
    B -->|Prefix| D["Define spaces sign and digit alphabet"]
    D --> E["Choose clamp or another overflow policy"]
    C --> F["Check API contract and task restrictions"]
    E --> F
```

</details>

## Numeric prefix with saturation

The educational atoi library skips only leading ASCII spaces, consumes one optional sign and reads one contiguous ASCII digit run. It returns zero when no digits were read and clamps when the mathematical prefix is outside int. Thus `" 42words"` returns 42, `"words42"` returns zero and `"2147483648"` returns Integer.MAX_VALUE.

This is useful when a specification explicitly requests permissive prefix conversion. It is a poor default for validating an account number, a configuration field or a form value that must reject trailing junk. Permissiveness is a contract decision, not a convenience that should be added silently.

## Strict Java parsing

The Java 17 Integer API says parseInt requires digits for the selected radix, with an optional leading ASCII sign. It uses Character.digit for digit recognition. It throws NumberFormatException for a missing or invalid token or a value outside int. It does not skip leading spaces or accept an arbitrary suffix. It therefore has different alphabet, termination and failure rules from this ASCII prefix parser.

For ordinary application code, use the standard API when its contract matches and the task permits it. For this verified atoi problem, the official statement explicitly prohibits built-in string-to-number functions. Calling parseInt, even behind try/catch, is not an allowed solution and would not reproduce saturation or prefix stopping anyway. The Java17 Integer API gives the strict parser contract; the [official atoi statement](https://leetcode.com/problems/string-to-integer-atoi/) gives the task restriction.

## Indexed phases versus explicit states

The indexed parser has separate loops or branches for spaces, sign and digits. The state-machine parser has one loop and a LEADING/NUMBER permission change. Both visit each position at most once, use O(n) worst-case time and O(1) auxiliary space, and return the same specified result. State tracking is not a claim of asymptotic optimisation.

The indexed version uses a bounded long magnitude for simpler positive arithmetic. The state machine uses only int arithmetic and a negative accumulator. The latter exposes signed asymmetry and pre-operation checks directly. Both check before updating; an unchecked long is not sufficient for arbitrary-length input. Choose based on clarity and numeric constraints, not a belief that a wider type removes the need for proof.

## Result-only parsing versus a reusable tokenizer

Early clamping is safe when the only output is the saturated number. A tokenizer may also need the exact ending index, whether digits were present, whether saturation happened, or whether a suffix is valid. That richer result would require continued scanning or additional status. It cannot reuse an early-return implementation unchanged and still claim the same output contract.

Likewise, no-digit and numeric zero happen to share the same result here. A validation API may need to distinguish them. A digit-seen flag would then be meaningful rather than redundant. The correct state comes from what the caller needs to know.

## Prefix conversion versus digit reversal

Reverse Integer takes an int rather than a string. Its input is already numeric, so there are no spaces, signs or suffix characters to parse. It extracts signed decimal digits by remainder and division. Its overflow response is zero, and its environment forbids a 64-bit stored value. Only the pre-update bound reasoning is shared. The [overflow guide](../patterns/decimal-overflow-handling.md) and [practice solutions](../problem-sets/integer-parsing-practice.md) keep these differences explicit.

Use the [main note](../05-strings/notes/18-string-to-integer-conversion.md) to compare contracts before choosing code. A known function name is not evidence that two parsing tasks are equivalent.
