# Key-Value Mapping

[Repository](../README.md) | [HashMap note](../08-hashing/notes/01-hashmap-basics.md)

## Decide what one key means

A key groups all requests that refer to the same logical object or state. A value records the information I need about that group. This is the main design decision before selecting a HashMap method. Mapping a value to its first index answers a different question from mapping it to its count or its full history.

A map has at most one current association for each equal key. It does not prohibit repeated values. If `"left"` and `"right"` both map to seven, there are two associations. If I put `"left"` again, the new value replaces its old association. If I need several records per key, the value can be a list, count, set or another carefully chosen structure.

![Diagram: key-value-mapping](../08-hashing/diagrams/key-value-mapping.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Independent choices of value"]
 space
 B["Value to earlier index<br/>Return original positions"]
 space
 C["Name to version history<br/>Retain old answers"]
 space
 D["Key to owned node<br/>Move it without searching"]
```

</details>

## Recognition clues and preconditions

Look for repeated exact-key questions: where did this value first appear, which record belongs to this ID, which history belongs to this name, or which owned node represents this item? A map can avoid repeatedly scanning unrelated records. It does not decide which information is safe to discard.

I need a stable definition of key equality. Equal keys must have equal hash codes in a hash-backed map. A key whose identity changes while stored can become unreachable. A raw array has reference-based equality, so it does not automatically encode an equal sequence of values. Immutable records can help when their components themselves have the intended stable equality.

Absence also needs a contract. A stored zero, minus one, empty string or null may all be meaningful. Java HashMap's null result cannot distinguish absence from a stored null without `containsKey`. The original teaching library returns `Lookup(present,value)` instead. Do not replace presence with a convenient sentinel unless that sentinel cannot occur as data.

## A working template

The compiled [linear and chained maps](../08-hashing/src/main/java/atlas/hashing/MappingLookup.java) implement get, put and remove with the same explicit result shape. Begin with a linear baseline to check the association rules. Change storage only after the contract is correct.

For a previous-index scan, the state is `value -> earlier index`. Query before inserting the current value. For a history store, the state is `name -> ordered versions`; replacing the whole history with the last value would lose answers. For AllOne, the state is `key -> owned key node`, because knowing only the numeric count does not give constant-time access to its position in the count list.

## Template implementation

This exact compiled excerpt keeps the storage assumptions visible. The [full library](../08-hashing/src/main/java/atlas/hashing/MappingLookup.java) supplies its surrounding records and fields.

```java
    public static final class LinearMap<K, V> {
        private final List<Entry<K, V>> entries = new ArrayList<>();
        public int size() { return entries.size(); }
        public Lookup<V> get(K key) {
            for (Entry<K, V> entry : entries)
                if (Objects.equals(key, entry.key())) return new Lookup<>(true, entry.value());
            return new Lookup<>(false, null);
        }
        public Lookup<V> put(K key, V value) {
            for (int i = 0; i < entries.size(); i++) {
                Entry<K, V> old = entries.get(i);
                if (Objects.equals(key, old.key())) {
                    entries.set(i, new Entry<>(old.key(), value));
                    return new Lookup<>(true, old.value());
                }
            }
            entries.add(new Entry<>(key, value));
            return new Lookup<>(false, null);
        }
        public Lookup<V> remove(K key) {
            for (int i = 0; i < entries.size(); i++) {
                Entry<K, V> old = entries.get(i);
                if (Objects.equals(key, old.key())) {
                    entries.remove(i);
                    return new Lookup<>(true, old.value());
                }
            }
            return new Lookup<>(false, null);
        }
    }
```

## Work through replacement

Start empty. Put `("Aa",7)`: no prior association, size one. Put `("BB",3)`: another key, size two. Put `("Aa",null)`: prior value seven, size still two. A get for `"Aa"` now reports present with null. Removing `"BB"` reports its former value three and leaves size one.

The two names happen to share a Java string hash code. That storage collision must not merge their logical associations. Equality, not bucket identity, determines which value is replaced. The [ledger](../worked-examples/mapping-collision-ledger.md) separates those two levels of reasoning.

## Correctness depends on information retained

For each processed input prefix, state the meaning of every stored association. A Two Sum map must contain indices only from the earlier prefix when the complement is queried. Then a returned pair uses distinct positions. A count map must retain how many occurrences are relevant, not just whether one ever appeared. A first-occurrence map must not overwrite the earliest index when maximizing a later distance.

These are different invariants. A map is the container, not the proof. An incorrect replacement policy can produce a fast wrong answer even when every HashMap operation behaves perfectly.

## Costs, alternatives and failure conditions

A linear mapping baseline uses linear lookup in the current association count. A well-dispersed hash-backed map with bounded load supports expected constant basic lookup and amortized expected constant insertion under unit-cost key operations. One insertion may resize, and collisions can create linear chains. A tree map offers ordered queries with different costs. A dense bounded key domain may fit an array.

A plain map does not answer nearest-smaller-key or range queries in constant time. A set is enough when no attached value is needed. A sorted scan may be simpler for a static batch. A map may use more memory than recomputing cheap information once. Choose it because the repeated lookup saves meaningful work, not because a problem mentions duplicates.

## Practice and questions

The [practice route](../08-hashing/problem-sets/hashmap-basics-practice.md) uses Two Sum for earlier-index associations, Time Based Key-Value Store for history values and AllOne for direct node ownership. Their more advanced mechanics have separate explanations. Related later Atlas rows remain unfinished until reviewed on their own.

What exactly is one equal-key class? What value must survive a repeated key? Can a legal value be confused with absence? Does a query need current state, first occurrence, all occurrences or time history? Those answers define the mapping before any optimization.
