# 2071. Maximum Number of Tasks You Can Assign

## The statement

Tasks are given by strength requirement and workers by strength. Each worker takes at most one task and needs strength at least the requirement. A limited number of pills raise a worker's strength by a fixed amount, one pill per worker at most. The question asks for the largest number of tasks that can be finished.

The official examples answer three for tasks 3, 2, 1 with workers 0, 3, 3 and one pill of 1; one for tasks 5, 4 with three workers of 0 and one pill of 5; and two for tasks 10, 15, 30 with workers 0, 10, 10, 10, 10 and three pills of 10.

## Hints

Finish one more task is never harder than finishing one fewer, so the answer can be halved over the count.

If a set of k tasks can be finished, the k easiest can, so the test always attempts the k smallest requirements with the k strongest workers.

Place the hardest of the chosen tasks first, and use the strongest free worker when that worker covers it without a pill. Otherwise spend a pill on the weakest free worker who reaches the requirement once boosted.

## The solution

The count is halved between nought and the smaller list. Each probe sorts nothing, because both arrays are sorted once, and it keeps the k strongest workers in a sorted pool.

```java
int low = 0;
int high = Math.min(w.length, t.length);
while (low < high) {
    int middle = (low + high + 1) / 2;
    if (covers(w, t, middle, boosters, boost)) {
        low = middle;
    } else {
        high = middle - 1;
    }
}
return low;
```

The probe walks the chosen tasks from the hardest down and takes one worker per task.

```java
for (int i = count - 1; i >= 0; i--) {
    int need = t[i];
    int strongest = pool.lastKey();
    if (strongest >= need) {
        take(pool, strongest);
        continue;
    }
    if (left == 0) {
        return false;
    }
    Integer fit = pool.ceilingKey(need - boost);
    if (fit == null) {
        return false;
    }
    left--;
    take(pool, fit);
}
return true;
```

The pool is a sorted map from strength to how many free workers hold it, so the largest key is the strongest free worker and the smallest key at or above a value is the weakest worker who can reach it boosted.

## Why the pill goes to the weakest worker it rescues

Every free worker is below the requirement at that point, because the strongest one was checked first. A pill helps exactly those at or above the requirement minus the boost, and among them the weakest should get it: the stronger ones still cover easier tasks bare, and the weakest covers nothing bare.

## Why the count and not the pill budget

The answer is a number of tasks. Pills unspent are not a cost, and the third official example finishes two tasks with one pill still in hand, so a search over pills would answer a different question.

## What it costs

The sort is the logarithm of each list once. A probe copies k workers and walks k tasks with one pool operation per task, so the answer costs the sort plus the logarithm of the smaller list times k log k, which is small for fifty thousand tasks and workers.

![Diagram: the count, the pool and the pill decision](../diagrams/ag-solution-2071.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Halve the count k] --> B[The k easiest tasks]
    B --> C[The k strongest workers in a pool]
    C --> D[Hardest task first]
    D --> E{Strongest free covers it?}
    E -->|yes| F[Take that worker, no pill]
    E -->|no| G{Pill left and a worker reaches need minus boost?}
    G -->|yes| H[Take the weakest such worker, spend a pill]
    G -->|no| I[k fails]
    F --> J{More tasks?}
    H --> J
    J -->|yes| D
    J -->|no| K[k passes]
```

</details>

## Where to read next

- [The practice route](../problem-sets/ag-practice.md)
- [2861. Maximum Number of Alloys](../solutions/maximum-number-of-alloys-2861.md)
- [Why the greedy test is exact](../explanations/ag-greedy.md)
- [The row itself](../notes/20-binary-search-plus-greedy.md)
- [Chapter 23](../README.md)
