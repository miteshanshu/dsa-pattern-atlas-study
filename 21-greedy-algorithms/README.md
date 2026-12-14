# Greedy Algorithms: the best choice now, and the proof that it is safe

[Repository root](../README.md) | Source inventory

## What this topic covers

A greedy reading builds an answer one move at a time and never takes a move back. That is the whole of the idea and the whole of the risk: the best-looking move now is sometimes the wrong one for the whole answer, so a greedy reading is only as good as the argument that says the move is safe. This chapter follows the source's twenty three rows in order, from the two ideas that make the reading work, the local choice and the exchange argument, through the scheduling and interval problems where the rule is to sort by an end or by a difference, to the constructions and the heap-backed readings at the end.

The first row states the two ideas and shows both sides of them. A coin system of 1, 5, 10 and 25 gives 6 coins for 63 and 2 for 30 by taking the largest coin that fits, and the same reading matches the fewest possible coins on every amount up to a thousand. The system 1, 3 and 4 gives 3 coins for 6 by the same rule, where 3 plus 3 uses 2, which is the counterexample that makes the point: the local choice is a claim, not a fact. The exchange argument is the way to check the claim, and the second half of the row states it on a problem where it works: sorting interview costs by the difference between the two cities and splitting the sorted order in half is safe because swapping any two people across the halves never lowers the total. The practice is 860, which gives change from a till at every twenty, and 1029, which is the exchange argument itself. Local Optimal Choice and Exchange Argument are both new to the atlas, so the row writes patterns/local-optimal-choice.md and patterns/exchange-argument.md with compiled templates. The second row is the first row's loop on activities: a room holds one at a time, so the most it can host is the most activities that do not overlap, and sorting by the time each activity ends and taking every one that starts at or after the last end answers it, because an activity that frees the room earlier leaves at least as much room for the rest as any other. On the lesson activities the rule takes 1 to 4, 5 to 7, 8 to 11 and 12 to 16, which is four, and a thousand activities take 181 in 1000 steps. The second reading sorts by the same key and keeps the best total up to every end, which is what the weighted version needs: three activities 1 to 3, 2 to 4 and 3 to 5 with weights 1, 100 and 1 take two by the count, worth 2, and one by the table, worth 100. The practice is 646, which chains pairs by their right end with a strict comparison, and 1235, which weighs jobs by their end; both are free, one Medium and one Hard. Sort by Ending Time is new to the atlas, so the row writes patterns/sort-by-ending-time.md with a compiled template. All of that is locally reviewed here. No source rows remain unfinished.

## Why it matters and where it appears

A greedy reading is the cheapest answer a problem can have: one pass, one sort, no table of subanswers. Scheduling, packing, coin systems, compression and interval problems all have a greedy reading that is either exactly right or right under a stated condition, and knowing which one you have is the difference between a proof and a guess. The exchange argument is the tool that decides it, and it is the same tool behind every "sort by this key" rule in this chapter.

## Prerequisites

- Sorting with a comparator, which every row of this chapter uses.
- The idea of a proof by swapping two choices, which is the exchange argument in one line.
- Feasibility: a partial answer that can still be finished.
- The difference between the best answer and the best-looking answer.

## Fundamental concepts and terminology

| Term | What it means |
| --- | --- |
| Greedy choice | the single best-looking move at the current step, taken without looking ahead |
| Local optimum | the best value reachable by one move, which need not be the best overall |
| Exchange argument | a proof that swaps a solution that disagrees with the greedy rule and never makes it worse |
| Feasible | still able to be completed into a full answer |
| Canonical system | a coin system where taking the largest coin always uses the fewest coins |
| Counterexample | a small input where the greedy rule gives a worse answer than the best one |
| Certificate | the small piece of evidence that makes a choice safe, such as a difference of costs |
| Tie | two choices that score the same, which any rule may take |
| Step | one pass of the local choice loop, counted so two readings can be compared |
| Search | the reading that tries every way of choosing, used to check a greedy rule |
| Earliest end | the activity that frees the room soonest, which leaves the most room |
| Weighted | every activity carries a value, so the earliest end may not be the best total |
| Table of totals | the best total up to every end, which the weighted reading keeps |
| Touching | two intervals that share an endpoint, which this chapter treats as not overlapping |
| Removal count | the intervals minus the most that can stay |
| Stabbing point | a point inside an interval, which is what an arrow is |
| Ratio | the value one unit of weight buys, which is what the knapsack sorts on |
| Fractional | an item may be taken in part, so the capacity can always be filled |
| Whole only | an item is taken as it is, which is the problem the ratio order does not answer |
| Slot | one unit of time that a job may occupy |
| Deadline | the last slot a job may start in |
| Parent array | a slot that points at the next free slot, which is the union-find find |

## Complete source-order subtopic index

1. [Greedy Fundamentals](notes/01-greedy-fundamentals.md). Locally reviewed teaching and code. Mapped techniques: [Local Optimal Choice](../patterns/local-optimal-choice.md) and [Exchange Argument](../patterns/exchange-argument.md).
2. [Activity Selection](notes/02-activity-selection.md). Locally reviewed teaching and code. Mapped technique: [Sort by Ending Time](../patterns/sort-by-ending-time.md).
3. [Maximum Non-Overlapping Intervals](notes/03-maximum-non-overlapping-intervals.md). Locally reviewed teaching and code. Mapped technique: [Sort by Ending Time](../patterns/sort-by-ending-time.md).
4. [Fractional Knapsack](notes/04-fractional-knapsack.md). Locally reviewed teaching and code. Mapped technique: [Value-to-Weight Ratio Sorting](../patterns/value-to-weight-ratio-sorting.md).
5. [Job Sequencing With Deadlines](notes/05-job-sequencing-with-deadlines.md). Locally reviewed teaching and code. Mapped technique: [Sorting + Slot Allocation / DSU](../patterns/sorting-slot-allocation.md).
6. [Minimum Platforms](notes/06-minimum-platforms.md). Locally reviewed teaching and code. Mapped technique: [Sorting + Two Pointers / Sweep Line](../patterns/endpoint-sweep-counting.md).
7. [Jump Game I](notes/07-jump-game-i.md). Locally reviewed teaching and code. Mapped technique: [Maximum Reach Tracking](../patterns/maximum-reach-tracking.md).
8. [Jump Game II](notes/08-jump-game-ii.md). Locally reviewed teaching and code. Mapped technique: [Greedy Range Expansion](../patterns/greedy-range-expansion.md).
9. [Gas Station](notes/09-gas-station.md). Locally reviewed teaching and code. Mapped technique: [Running Balance + Greedy Restart](../patterns/running-balance-restart.md).
10. [Candy Distribution](notes/10-candy-distribution.md). Locally reviewed teaching and code. Mapped technique: [Two-Pass Greedy](../patterns/two-pass-greedy.md).
11. [Assign Cookies](notes/11-assign-cookies.md). Locally reviewed teaching and code. Mapped technique: [Sorting + Two Pointers](../patterns/fixed-anchor-pair-search.md).
12. [Minimum Coins](notes/12-minimum-coins.md). Locally reviewed teaching and code. Mapped techniques: [Greedy on suitable denomination systems](../patterns/greedy-denomination-systems.md) and [The table when greedy fails](../patterns/dp-when-greedy-fails.md).
13. [Huffman Coding](notes/13-huffman-coding.md). Locally reviewed teaching and code. Mapped technique: [Huffman merging](../patterns/huffman-merging.md).
14. [Connect Ropes](notes/14-connect-ropes.md). Locally reviewed teaching and code. Mapped technique: [Huffman merging](../patterns/huffman-merging.md).
15. [Non-Overlapping Intervals](notes/15-non-overlapping-intervals.md). Locally reviewed teaching and code. Mapped technique: [Interval sorting](../patterns/interval-sorting.md).
16. [Insert / Merge Intervals](notes/16-insert-merge-intervals.md). Locally reviewed teaching and code. Mapped technique: [Sorting with a greedy merge](../patterns/sorting-greedy-merge.md).
17. [Partition Labels](notes/17-partition-labels.md). Locally reviewed teaching and code. Mapped technique: [Last occurrence tracking](../patterns/last-occurrence-tracking.md).
18. [Remove K Digits](notes/18-remove-k-digits.md). Locally reviewed teaching and code. Mapped technique: [Monotonic stack with a greedy pop](../patterns/monotonic-stack-greedy.md).
19. [Valid Parenthesis String With Wildcards](notes/19-valid-parenthesis-string-with-wildcards.md). Locally reviewed teaching and code. Mapped technique: [Greedy min-max balance](../patterns/greedy-min-max-balance.md).
20. [Minimum Number of Arrows](notes/20-minimum-number-of-arrows.md). Locally reviewed teaching and code. Mapped technique: [Interval stabbing with a greedy shot](../patterns/interval-stabbing.md).
21. [Stock Profit With Unlimited Transactions](notes/21-stock-profit-with-unlimited-transactions.md). Locally reviewed teaching and code. Mapped technique: [Greedy by positive daily rises](../patterns/stock-positive-rises-greedy.md), the existing guide this row reuses.
22. [Lexicographically Smallest Construction](notes/22-lexicographically-smallest-construction.md). Locally reviewed teaching and code. Mapped technique: [Lexicographical greedy with a feasible prefix](../patterns/lexicographical-feasible-prefix.md), the existing guide this row reuses.
23. [Greedy With Priority Queue](notes/23-greedy-with-priority-queue.md). Locally reviewed teaching and code. Mapped technique: [Select the best available candidate](../patterns/select-best-available-candidate.md).

## Important algorithms and recognition

- A greedy reading is a loop: pick the best-looking move, take it, and never look back.
- The loop is only correct with an argument, and the argument is almost always an exchange.
- Sorting by the right key is what makes the local choice the same as the safe one.
- A counterexample on a tiny input is enough to show a greedy rule is wrong.
- When no argument holds, the search reading is the honest answer, and it is what checks the greedy one.

## Related patterns and comparisons

- [Local Optimal Choice](../patterns/local-optimal-choice.md) is the loop itself.
- [Exchange Argument](../patterns/exchange-argument.md) is the proof that makes the loop safe.
- [Two Heaps Facing](../patterns/two-heaps-facing.md) and [Min Heap + Greedy](../patterns/min-heap-greedy-merge.md) are the chapter 20 readings this chapter's later rows build on.

## Available Java implementations and tests

- `atlas.greedy.CoinGreedy` with the greedy loop and the search, `atlas.greedy.Q860` and `atlas.greedy.Q1029`, and `atlas.greedy.GreedyDemo`.
- `atlas.greedy.ActivityPick` with the count and the table, `atlas.greedy.Q646` and `atlas.greedy.Q1235`, and `atlas.greedy.ActivityDemo`.
- `atlas.greedy.Intervals` with the keep pass, the removal count and the stabbing pass, `atlas.greedy.Q435` and `atlas.greedy.Q452`, and `atlas.greedy.IntervalsDemo`.
- `atlas.greedy.FractionalKnapsack` with the ratio pass and the whole-only pass, `atlas.greedy.Q1710` and `atlas.greedy.Q1833`, and `atlas.greedy.FractionalDemo`.
- `atlas.greedy.JobSequencing` with the slots reading and the parent-array reading, `atlas.greedy.Q2037` and `atlas.greedy.Q1665`, and `atlas.greedy.JobsDemo`.
- `atlas.greedy.Platforms` with the two-pointer sweep, the handover reading, the event list and the buckets, `atlas.greedy.Q1943` and `atlas.greedy.Q2251`, and `atlas.greedy.PlatformsDemo`.
- `atlas.greedy.JumpGame` with the frontier walk, the furthest reach and the search, `atlas.greedy.Q55` and `atlas.greedy.Q1871`, and `atlas.greedy.JumpGameDemo`.
- `atlas.greedy.RangeExpansion` with the level walk, the level ranges and the search, `atlas.greedy.Q45` and `atlas.greedy.Q1024`, and `atlas.greedy.RangeExpansionDemo`.
- `atlas.greedy.GasStation` with the balance and restart, the balances from a start and the search, `atlas.greedy.Q134` and `atlas.greedy.Q871`, and `atlas.greedy.GasStationDemo`.
- `atlas.greedy.Candy` with the two passes, the bounds from each side and the search, `atlas.greedy.Q941` and `atlas.greedy.Q376`, and `atlas.greedy.CandyDemo`.
- `atlas.greedy.AssignCookies` with the walk, the search reading and the exhaustive search, `atlas.greedy.Q881` and `atlas.greedy.Q561`, and `atlas.greedy.AssignCookiesDemo`.
- `atlas.greedy.MinimumCoins` with the greedy walk, the table and the exhaustive search, `atlas.greedy.Q1217` and `atlas.greedy.Q2944`, and `atlas.greedy.MinimumCoinsDemo`.
- `atlas.greedy.Huffman` with the heap build, the depths and the exhaustive search, `atlas.greedy.Q2208` and `atlas.greedy.Q2558`, and `atlas.greedy.HuffmanDemo`.
- `atlas.greedy.RemoveKDigits` with the stack reading, the window reading and the exhaustive search, `atlas.greedy.Q402`, `atlas.greedy.Q1081` and `atlas.greedy.Q1047`, and `atlas.greedy.RemoveKDigitsDemo`.
- `atlas.greedy.PartitionLabels` with the furthest-last-index scan, the closure reading and the exhaustive search, `atlas.greedy.Q763`, `atlas.greedy.Q2405` and `atlas.greedy.Q1525`, and `atlas.greedy.PartitionLabelsDemo`.
- `atlas.greedy.MergeIntervals` with the sorted merge, the one-pass insert and the point-grid search, `atlas.greedy.Q56` and `atlas.greedy.Q57`, and `atlas.greedy.MergeIntervalsDemo`.
- `atlas.greedy.NonOverlap` with the end-side reading, the start-side reading and the exhaustive search, `atlas.greedy.Q1288` and `atlas.greedy.Q757`, and `atlas.greedy.NonOverlapDemo`.
- `atlas.greedy.ConnectRopes` with the heap, the two queues and the exhaustive search, `atlas.greedy.Q2530` and `atlas.greedy.Q1834`, and `atlas.greedy.ConnectRopesDemo`.
- `atlas.greedy.ParenWildcards` with the range reading, the set reading, the two-pass reading and the exhaustive search, `atlas.greedy.Q678`, `atlas.greedy.Q1249` and `atlas.greedy.Q32`, and `atlas.greedy.ParenWildcardsDemo`.
- `atlas.greedy.Arrows` with the end-sorted scan, the chain table and the search over point sets, `atlas.greedy.Q2054` and `atlas.greedy.Q1326`, and `atlas.greedy.ArrowsDemo`.
- `atlas.greedy.StockProfit` with the sum of the positive changes, the valley and peak walk and the search over strategies, `atlas.greedy.Q1911` and `atlas.greedy.Q188`, and `atlas.greedy.StockProfitDemo`.
- `atlas.greedy.LexSmallest` with the feasible-prefix reading, the right-to-left reading and the search over strings, `atlas.greedy.Q1053` and `atlas.greedy.Q1717`, and `atlas.greedy.LexSmallestDemo`.
- `atlas.greedy.BestCandidate` with the heap reading, the scan reading and the search over sequences, `atlas.greedy.Q1792` and `atlas.greedy.Q1845`, and `atlas.greedy.BestCandidateDemo`.
- Tests: `CoinGreedyTest` and `GreedyPracticeTest`, thirteen methods, `ActivityPickTest` and `ActivityPracticeTest`, thirteen more, `IntervalsTest` and `IntervalsPracticeTest`, fourteen more, `FractionalKnapsackTest` and `FractionalPracticeTest`, thirteen more, `JobSequencingTest` and `JobsPracticeTest`, twelve more, `PlatformsTest` and `PlatformsPracticeTest`, thirteen more, `JumpGameTest` and `JumpGamePracticeTest`, thirteen more, `RangeExpansionTest` and `RangeExpansionPracticeTest`, thirteen more, `GasStationTest` and `GasStationPracticeTest`, thirteen more, `CandyTest` and `CandyPracticeTest`, thirteen more, and `AssignCookiesTest` and `AssignCookiesPracticeTest`, twenty four more, and `MinimumCoinsTest` and `MinimumCoinsPracticeTest`, twenty four more, and `HuffmanTest` and `HuffmanPracticeTest`, twenty four more, `ConnectRopesTest` and `ConnectRopesPracticeTest`, twenty four more, `NonOverlapTest` and `NonOverlapPracticeTest`, twenty four more, `MergeIntervalsTest` and `MergeIntervalsPracticeTest`, twenty four more, `PartitionLabelsTest` and `PartitionLabelsPracticeTest`, twenty five more, and `RemoveKDigitsTest` and `RemoveKDigitsPracticeTest`, twenty five more, and `ParenWildcardsTest` and `ParenWildcardsPracticeTest`, twenty five more. and `ArrowsTest` and `ArrowsPracticeTest`, twenty six more. and `StockProfitTest` and `StockProfitPracticeTest`, twenty six more. and `LexSmallestTest` and `LexSmallestPracticeTest`, twenty two more, and `BestCandidateTest` and `BestCandidatePracticeTest`, twenty five more.

## Available diagrams

- [Greedy With Priority Queue](diagrams/23-greedy-with-priority-queue.png), [why the best candidate is safe](diagrams/sbc-candidates.png), [the scan reading](diagrams/sbc-scan.png), [the three readings](diagrams/sbc-forms.png), [the twenty-third ledger](diagrams/sbc-ledger.png), [the twenty-third practice route](diagrams/sbc-practice.png), [the pass-ratio solution](diagrams/sbc-solution-1792.png), [the seat solution](diagrams/sbc-solution-1845.png).
- [Lexicographically Smallest Construction](diagrams/22-lexicographically-smallest-construction.png), [the feasible prefix rule](diagrams/lxc-feasible.png), [filling from the right](diagrams/lxc-right-to-left.png), [the readings](diagrams/lxc-forms.png), [the twenty-second ledger](diagrams/lxc-ledger.png), [the twenty-second practice route](diagrams/lxc-practice.png), [the one-swap solution](diagrams/lxc-solution-1053.png), and [the pair-removal solution](diagrams/lxc-solution-1717.png).
- [Stock Profit With Unlimited Transactions](diagrams/21-stock-profit-with-unlimited-transactions.png), [why the sum is the answer](diagrams/stp-sum.png), [the valley and peak walk](diagrams/stp-peaks.png), [the readings](diagrams/stp-forms.png), [the twenty-first ledger](diagrams/stp-ledger.png), [the twenty-first practice route](diagrams/stp-practice.png), [the alternating-sum solution](diagrams/stp-solution-1911.png), and [the capped-trades solution](diagrams/stp-solution-188.png).
- [Minimum Number of Arrows](diagrams/20-minimum-number-of-arrows.png), [why the shot goes at the right end](diagrams/mna-scan.png), [the chain reading](diagrams/mna-chain.png), [the readings](diagrams/mna-forms.png), [the twentieth ledger](diagrams/mna-ledger.png), [the twentieth practice route](diagrams/mna-practice.png), [the events solution](diagrams/mna-solution-2054.png), [the taps solution](diagrams/mna-solution-1326.png), and the new guide's diagram.
- [Valid Parenthesis String With Wildcards](diagrams/19-valid-parenthesis-string-with-wildcards.png), [why a range is enough](diagrams/vpw-range.png), [the set reading](diagrams/vpw-reachable.png), [the readings](diagrams/vpw-forms.png), [the nineteenth ledger](diagrams/vpw-ledger.png), [the nineteenth practice route](diagrams/vpw-practice.png), [the removal solution](diagrams/vpw-solution-1249.png), [the longest-run solution](diagrams/vpw-solution-32.png), and the new guide's diagram.
- [Remove K Digits](diagrams/18-remove-k-digits.png), [why the pop is the greedy step](diagrams/rkd-stack.png), [the window reading](diagrams/rkd-window.png), [the readings](diagrams/rkd-forms.png), [the eighteenth ledger](diagrams/rkd-ledger.png), [the eighteenth practice route](diagrams/rkd-practice.png), [the subsequence solution](diagrams/rkd-solution-1081.png), [the duplicates solution](diagrams/rkd-solution-1047.png), and the new guide's diagram.
- [Partition Labels](diagrams/17-partition-labels.png), [why the cut is forced](diagrams/plb-last-occurrence.png), [the closure reading](diagrams/plb-closure.png), [the readings](diagrams/plb-forms.png), [the seventeenth ledger](diagrams/plb-ledger.png), [the seventeenth practice route](diagrams/plb-practice.png), [the partition solution](diagrams/plb-solution-2405.png), [the split solution](diagrams/plb-solution-1525.png), and the new guide's diagram.
- [Insert / Merge Intervals](diagrams/16-insert-merge-intervals.png), [why touching merges here](diagrams/mrg-touching-rule.png), [the insert as one pass](diagrams/mrg-insert-one-pass.png), [the readings](diagrams/mrg-forms.png), [the sixteenth ledger](diagrams/mrg-ledger.png), [the sixteenth practice route](diagrams/mrg-practice.png), [the merge solution](diagrams/mrg-solution-56.png), [the insert solution](diagrams/mrg-solution-57.png), and the new guide's diagram.
- [Non-Overlapping Intervals](diagrams/15-non-overlapping-intervals.png), [why the count is the same](diagrams/nov-removals.png), [the touching rule](diagrams/nov-touching-rule.png), [the three readings](diagrams/nov-forms.png), [the fifteenth ledger](diagrams/nov-ledger.png), [the fifteenth practice route](diagrams/nov-practice.png), [the covered solution](diagrams/nov-solution-1288.png), [the points solution](diagrams/nov-solution-757.png), and the new guide's diagram.
- [Connect Ropes](diagrams/14-connect-ropes.png), [the two queues](diagrams/rop-two-queues.png), [the long ropes wait](diagrams/rop-long-last.png), [the three readings](diagrams/rop-forms.png), [the fourteenth ledger](diagrams/rop-ledger.png), [the fourteenth practice route](diagrams/rop-practice.png), [the score solution](diagrams/rop-solution-2530.png), [the cpu solution](diagrams/rop-solution-1834.png).
- [Huffman Coding](diagrams/13-huffman-coding.png), [the two lightest](diagrams/huf-two-lightest.png), [the cost](diagrams/huf-prefix-cost.png), [the three readings](diagrams/huf-forms.png), [the thirteenth ledger](diagrams/huf-ledger.png), [the thirteenth practice route](diagrams/huf-practice.png), [the halving solution](diagrams/huf-solution-2208.png), [the gifts solution](diagrams/huf-solution-2558.png), and the new guide's diagram.
- [Minimum Coins](diagrams/12-minimum-coins.png), [when the walk is exact](diagrams/mnc-greedy-when.png), [the counterexample](diagrams/mnc-counterexample.png), [the three readings](diagrams/mnc-forms.png), [the twelfth ledger](diagrams/mnc-ledger.png), [the twelfth practice route](diagrams/mnc-practice.png), [the chips solution](diagrams/mnc-solution-1217.png), [the fruits solution](diagrams/mnc-solution-2944.png), and the two new guides' diagrams.
- [Assign Cookies](diagrams/11-assign-cookies.png), [the smallest cookie that fits](diagrams/asg-smallest-that-fits.png), [the count](diagrams/asg-optimal-count.png), [the three readings](diagrams/asg-forms.png), [the eleventh ledger](diagrams/asg-ledger.png), [the eleventh practice route](diagrams/asg-practice.png), [the boats solution](diagrams/asg-solution-881.png), [the pairs solution](diagrams/asg-solution-561.png).
- [Candy Distribution](diagrams/10-candy-distribution.png), [the two sides](diagrams/cdy-left-right.png), [the bounds](diagrams/cdy-bounds.png), [the three readings](diagrams/cdy-forms.png), [the tenth ledger](diagrams/cdy-ledger.png), [the tenth practice route](diagrams/cdy-practice.png), [the mountain solution](diagrams/cdy-solution-941.png), [the wiggle solution](diagrams/cdy-solution-376.png).
- [Gas Station](diagrams/09-gas-station.png), [the restart](diagrams/gsn-restart.png), [the total](diagrams/gsn-total.png), [the three readings](diagrams/gsn-forms.png), [the ninth ledger](diagrams/gsn-ledger.png), [the ninth practice route](diagrams/gsn-practice.png), [the circuit solution](diagrams/gsn-solution-134.png), [the road solution](diagrams/gsn-solution-871.png).
- [Jump Game II](diagrams/08-jump-game-ii.png), [the levels](diagrams/rng-levels.png), [the count and the reach](diagrams/rng-count.png), [the three readings](diagrams/rng-forms.png), [the eighth ledger](diagrams/rng-ledger.png), [the eighth practice route](diagrams/rng-practice.png), [the jump solution](diagrams/rng-solution-45.png), [the clip solution](diagrams/rng-solution-1024.png).
- [Jump Game I](diagrams/07-jump-game-i.png), [the stretch of reachable indexes](diagrams/jmp-reach.png), [the window](diagrams/jmp-window.png), [the three readings](diagrams/jmp-forms.png), [the seventh ledger](diagrams/jmp-ledger.png), [the seventh practice route](diagrams/jmp-practice.png), [the jump game solution](diagrams/jmp-solution-55.png), [the window solution](diagrams/jmp-solution-1871.png).
- [Minimum Platforms](diagrams/06-minimum-platforms.png), [the count that is enough](diagrams/mnp-sweep.png), [the tie](diagrams/mnp-ties.png), [the four readings](diagrams/mnp-forms.png), [the sixth ledger](diagrams/mnp-ledger.png), [the sixth practice route](diagrams/mnp-practice.png), [the painting solution](diagrams/mnp-solution-1943.png), [the garden solution](diagrams/mnp-solution-2251.png).
- [Job Sequencing With Deadlines](diagrams/05-job-sequencing-with-deadlines.png), [the latest free slot](diagrams/jseq-slots.png), [the parent array](diagrams/jseq-union.png), [the two readings](diagrams/jseq-forms.png), [the fifth ledger](diagrams/jseq-ledger.png), [the fifth practice route](diagrams/jseq-practice.png), [the seating solution](diagrams/jseq-solution-2037.png), [the energy solution](diagrams/jseq-solution-1665.png).
- [Fractional Knapsack](diagrams/04-fractional-knapsack.png), [the ratio order](diagrams/fkn-ratio.png), [the whole pass](diagrams/fkn-whole.png), [the four readings](diagrams/fkn-forms.png), [the fourth ledger](diagrams/fkn-ledger.png), [the fourth practice route](diagrams/fkn-practice.png), [the truck solution](diagrams/fkn-solution-1710.png), [the purse solution](diagrams/fkn-solution-1833.png).
- [Maximum Non-Overlapping Intervals](diagrams/03-maximum-non-overlapping-intervals.png), [the removal count](diagrams/mno-removals.png), [the stabbing reading](diagrams/mno-stabbing.png), [the three questions](diagrams/mno-forms.png), [the third ledger](diagrams/mno-ledger.png), [the third practice route](diagrams/mno-practice.png), [the removal solution](diagrams/mno-solution-435.png), [the arrow solution](diagrams/mno-solution-452.png).
- [Activity Selection](diagrams/02-activity-selection.png), [the earliest end](diagrams/asl-end.png), [when a weight changes the reading](diagrams/asl-weights.png), [the count or the table](diagrams/asl-forms.png), [the second ledger](diagrams/asl-ledger.png), [the second practice route](diagrams/asl-practice.png), [the pair chain solution](diagrams/asl-solution-646.png), [the job scheduling solution](diagrams/asl-solution-1235.png).
- [Greedy Fundamentals](diagrams/01-greedy-fundamentals.png), [the local choice](diagrams/gfd-local.png), [the exchange](diagrams/gfd-exchange.png), [greedy or search](diagrams/gfd-forms.png), [the ledger](diagrams/gfd-ledger.png), [the practice route](diagrams/gfd-practice.png), [the lemonade solution](diagrams/gfd-solution-860.png), [the scheduling solution](diagrams/gfd-solution-1029.png), and the seven guides' diagrams.

## Practice by difficulty

- Easy: [860 Lemonade Change](solutions/lemonade-change-860.md).
- Medium: [1029 Two City Scheduling](solutions/two-city-scheduling-1029.md).
- Medium: [646 Maximum Length of Pair Chain](solutions/maximum-length-of-pair-chain-646.md).
- Hard: [1235 Maximum Profit in Job Scheduling](solutions/maximum-profit-in-job-scheduling-1235.md).
- Medium: [435 Non-overlapping Intervals](solutions/non-overlapping-intervals-435.md).
- Medium: [452 Minimum Number of Arrows to Burst Balloons](solutions/minimum-number-of-arrows-to-burst-balloons-452.md).
- Easy: [1710 Maximum Units on a Truck](solutions/maximum-units-on-a-truck-1710.md).
- Medium: [1833 Maximum Ice Cream Bars](solutions/maximum-ice-cream-bars-1833.md).
- Easy: [2037 Minimum Number of Moves to Seat Everyone](solutions/minimum-number-of-moves-to-seat-everyone-2037.md).
- Hard: [1665 Minimum Initial Energy to Finish Tasks](solutions/minimum-initial-energy-to-finish-tasks-1665.md).
- Medium: [1943 Describe the Painting](solutions/describe-the-painting-1943.md).
- Hard: [2251 Number of Flowers in Full Bloom](solutions/number-of-flowers-in-full-bloom-2251.md).
- Medium: [55 Jump Game](solutions/jump-game-55.md).
- Medium: [1871 Jump Game VII](solutions/jump-game-vii-1871.md).
- Medium: [45 Jump Game II](solutions/jump-game-ii-45.md).
- Medium: [1024 Video Stitching](solutions/video-stitching-1024.md).
- Medium: [134 Gas Station](solutions/gas-station-134.md).
- Hard: [871 Minimum Number of Refueling Stops](solutions/minimum-number-of-refueling-stops-871.md).
- Easy: [941 Valid Mountain Array](solutions/valid-mountain-array-941.md).
- Medium: [376 Wiggle Subsequence](solutions/wiggle-subsequence-376.md).
- Medium: [881 Boats to Save People](solutions/boats-to-save-people-881.md).
- Easy: [561 Array Partition](solutions/array-partition-561.md).
- Easy: [1217 Minimum Cost to Move Chips to The Same Position](solutions/minimum-cost-to-move-chips-to-the-same-position-1217.md).
- Medium: [2944 Minimum Number of Coins for Fruits](solutions/minimum-number-of-coins-for-fruits-2944.md).
- Medium: [2208 Minimum Operations to Halve Array Sum](solutions/minimum-operations-to-halve-array-sum-2208.md).
- Easy: [2558 Take Gifts From the Richest Pile](solutions/take-gifts-from-the-richest-pile-2558.md).
- Medium: [2530 Maximal Score After Applying K Operations](solutions/maximal-score-after-applying-k-operations-2530.md).
- Medium: [1834 Single-Threaded CPU](solutions/single-threaded-cpu-1834.md).

## Recommended learning order

1. Read [the row](notes/01-greedy-fundamentals.md) and the counterexample it turns on.
2. Read [the local choice](../patterns/local-optimal-choice.md), then solve 860.
3. Read [the exchange argument](../patterns/exchange-argument.md), then solve 1029.
4. Rows 2 to 23 follow in the source order shown above.

## Common mistakes

- Believing a greedy rule because it works on the examples, without a counterexample search or an exchange argument.
- Sorting by the wrong key, which turns a safe rule into a wrong one.
- Taking the largest of something when the smallest is what leaves room for the rest.
- Forgetting that a local choice can block a later one, which is what the coin counterexample shows.
- Comparing a greedy answer with another greedy answer instead of with the best possible one.

## Related topics and limits

- Chapter 20's heap readings supply the priority queue this chapter's later rows use.
- A greedy reading is not a proof of optimality; where no exchange argument holds, the row says so and shows the search.

## Final revision checklist

- Can you state the local choice of a problem in one sentence?
- Can you state the exchange that proves it?
- Can you give a tiny counterexample where the rule fails?
- Do you know which key the sort has to use, and why?

## Lesson outcomes

- On the first lesson the canonical system 1, 5, 10, 25 gives 6 coins for 63, 2 for 30 and 9 for 99, matching the search on every amount to a thousand, while the system 1, 3, 4 gives 3 coins for 6 where the best is 2.
- On the first lesson the practice answers true and false for the till, and 110 and 1859 for the two-city costs.
- On the second lesson the eleven activities take four in eleven steps, a pair that touches counts as two, and a thousand activities take 181.
- On the second lesson the weighted lesson takes two by the count and one worth 100 by the table, and the practice answers 2 and 3 for the chain and 120, 150 and 6 for the jobs.
- On the third lesson the four intervals keep three and remove one, a touching pair keeps both and removes none, and a thousand intervals keep 355 and remove 645.
- On the third lesson the arrows take 2 for the lesson balloons, 4 for four that are apart and 2 for four in a chain, and the practice answers 1, 2 and 0 for the removals and 2, 4 and 2 for the arrows.
- On the fourth lesson the three items fill a capacity of fifty for 240 fractionally, 160 when they must be whole, and the best whole selection is 220.
- On the fourth lesson a thousand items fill a capacity of five thousand to 126533.63 in 379 steps, and the practice answers 8 and 91 for the truck and 4, 0 and 6 for the purse.
- On the fifth lesson the jobs take three for 142 in 8 slot steps and 5 parent steps, and three jobs on one slot take the best one.
- On the fifth lesson a thousand jobs take 399 for 320946 in 119339 slot steps against 1000 parent steps, and the practice answers 4, 7 and 4 for the seats and 8, 32 and 27 for the energy.
- On the sixth lesson the six trains need three platforms in 10 pointer steps, the pair that touches needs two or one depending on the comparison, and a thousand trains need 46.
- On the sixth lesson the painting answers 14 and 16, then 9, 24, 15 and 7, then two pieces of 12, and the garden answers 1, 2, 2, 2 and 2, 2, 1.
- On the seventh lesson the five indexes reach the end in 2 steps with a reach of 4, a zero stalls the walk at index 3, and a thousand indexes are walked in 998 steps.
- On the seventh lesson the furthest reach of the lesson array is 8 while the walk stops at 4, and the practice answers true and false for the jump game and true, false and true for the window.
- On the eighth lesson the five indexes take 2 jumps in 3 steps over the ranges 0 to 0, 1 to 2 and 3 to 4, and a thousand indexes take 477 jumps in 999 steps.
- On the eighth lesson a dead end answers minus one, and the practice answers 2 and 2 for the jumps and 3, minus one and 2 for the clips.
- On the ninth lesson the circuit starts at station 3 after three restarts, its balances run 3, 6, 4, 2 and 0, and a circuit with a negative total answers minus one.
- On the ninth lesson a thousand stations with one rich station start at 500 after 49 restarts, and the practice answers 3 and minus one for the circuit and 0, minus one and 2 for the road.
- On the tenth lesson ratings 1, 0, 2 take 5 sweets as 2, 1, 2 and the peak 1, 3, 4, 5, 2 takes 11, with bounds from the left of 1, 2, 3, 4, 1 and from the right of 1, 1, 1, 2, 1.
- On the tenth lesson a thousand children take 2019 sweets in 1998 steps, and the practice answers false, false and true for the mountain and 6, 7 and 2 for the wiggle.
- On the eleventh lesson children 1, 2 and 3 with two cookies of 1 feed 1 in 2 steps, and children 10, 9, 8 and 7 against 5, 6, 7 and 8 feed 2 in 4 steps.
- On the eleventh lesson a hundred children feed 98 in 100 steps and a thousand feed 934 in 1000 steps, and the practice answers 1, 3 and 4 for the boats and 4 and 9 for the pairs.
- On the twelfth lesson 63 takes 6 coins by the greedy walk and 6 by the table in 252 tries, while 6 on 1, 3 and 4 takes 3 by the walk and 2 by the table, and 10 takes 4 and 3.
- On the twelfth lesson an amount of 3 with only a 5 has no answer, a thousand amounts of the money system agree between the two readings, and the practice answers 1, 2 and 1 for the chips and 4 and 2 for the fruits.
- On the thirteenth lesson weights 1, 2, 3 and 4 cost 19 in three joins with depths 3, 3, 2 and 1, and weights 1, 1, 1, 1 and 100 cost 112 with the heavy weight at depth 1.
- On the thirteenth lesson a hundred weights take 99 joins and two hundred random sets agree with the exhaustive search, and the practice answers 3 for both halving examples and leaves 29 and 4 for the gifts.
- On the fourteenth lesson ropes 4, 3, 2 and 6 cost 29 in three joins, one rope costs nothing, four ropes of 5 cost 40, and 1, 1, 1, 1 and 100 cost 112.
- On the fourteenth lesson a hundred ropes cost 12579 in 99 joins and the heap and the two queues agree on every case, and the practice scores 50 and 17 and orders the tasks as 0, 2, 3, 1 and 4, 3, 2, 0, 1.
