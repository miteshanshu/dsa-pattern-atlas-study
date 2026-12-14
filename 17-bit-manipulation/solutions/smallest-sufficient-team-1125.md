[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 1125. Smallest Sufficient Team

## What the problem asks

A list of required skills and a list of people with their skills are given, and the answer is the smallest set of people that covers every required skill.

The official contract is at https://leetcode.com/problems/smallest-sufficient-team/ and its examples answer `[0,2]` and `[1,2]`.

## Three hints, in order

- Give each person a mask of the required skills they hold.
- Let the state be the mask of skills covered so far, and the value the fewest people that reach it.
- Keep the person who reached each state, so the team can be rebuilt at the end.

## The solution

```java
    public static int[] smallestSufficientTeam(String[] reqSkills, List<List<String>> people) {
        if (reqSkills == null || people == null) {
            throw new IllegalArgumentException("missing skills or people");
        }
        if (reqSkills.length == 0 || people.isEmpty()) {
            throw new IllegalArgumentException("empty skills or people");
        }
        Map<String, Integer> index = new HashMap<>();
        for (int i = 0; i < reqSkills.length; i++) {
            if (reqSkills[i] == null || reqSkills[i].isEmpty()) {
                throw new IllegalArgumentException("empty skill at " + i);
            }
            index.put(reqSkills[i], i);
        }
        int[] masks = new int[people.size()];
        for (int p = 0; p < people.size(); p++) {
            List<String> skills = people.get(p);
            if (skills == null) {
                throw new IllegalArgumentException("missing skills for person " + p);
            }
            int mask = 0;
            for (String skill : skills) {
                Integer bit = index.get(skill);
                if (bit == null) {
                    throw new IllegalArgumentException("skill not required: " + skill);
                }
                mask |= 1 << bit;
            }
            masks[p] = mask;
        }
        int full = (1 << reqSkills.length) - 1;
        int[] best = new int[full + 1];
        Arrays.fill(best, Integer.MAX_VALUE);
        int[] prev = new int[full + 1];
        int[] person = new int[full + 1];
        Arrays.fill(prev, -1);
        Arrays.fill(person, -1);
        best[0] = 0;
        for (int mask = 0; mask <= full; mask++) {
            if (best[mask] == Integer.MAX_VALUE) {
                continue;
            }
            for (int p = 0; p < masks.length; p++) {
                int next = mask | masks[p];
                if (next != mask && best[mask] + 1 < best[next]) {
                    best[next] = best[mask] + 1;
                    prev[next] = mask;
                    person[next] = p;
                }
            }
        }
        if (best[full] == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("no team covers every skill");
        }
        List<Integer> team = new ArrayList<>();
        int mask = full;
        while (mask != 0) {
            int chosen = person[mask];
            if (chosen < 0) {
                throw new IllegalStateException("team could not be rebuilt");
            }
            team.add(chosen);
            mask = prev[mask];
        }
        int[] answer = new int[team.size()];
        for (int i = 0; i < answer.length; i++) {
            answer[i] = team.get(answer.length - 1 - i);
        }
        return answer;
    }
```

The table is filled by relaxing each covered mask with each person, and the team is rebuilt by following the recorded person back to zero. A person who adds no new skill is skipped, which is why the recorded state always shrinks.

## What it costs

- Two to the number of required skills states, each relaxed over every person.
- Two tables the size of the state space, for the count and for the person.
- No search over subsets of people, which would be exponential in the number of people instead.

## What the tests check

- Both official examples, a single skill and a skill nobody holds.
- The agreement with every possible team on five hundred random small cases.
- Missing skills or people, an unknown skill and an empty skill, all refused.

![Diagram: a mask per person, fewest people, rebuild](../diagrams/sb-solution-1125.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Required skills] --> B[A mask per person]
  B --> C[Fewest people covering the full mask]
  C --> D[Rebuild the team]
```

</details>
