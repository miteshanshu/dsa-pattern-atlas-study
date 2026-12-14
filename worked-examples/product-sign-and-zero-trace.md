# Product signs and zero-ending witnesses

I will use `[-2,3,-4,0,-1]`. A range `[a,b)` includes a and stops before b. The largest and smallest ending products use the same endpoint but can have different starting positions.

## Start from a real interval

At index 0, the only interval is `[0,1)` with product -2. High, low and best all refer to it. There is no empty interval with product 1 competing for the answer.

At index 1, value 3 gives these candidates:

| Candidate | [a,b) | Value |
|---|---|---:|
|Start at current value|[1,2)|3|
|Extend old high|[0,2)|-6|
|Extend old low|[0,2)|-6|

High is 3 from `[1,2)`. Low is -6 from `[0,2)`. Best becomes 3. It would be a mistake to discard low merely because it is negative.

## The negative that makes low useful

At index 2, value -4 multiplies the old states, not a state already updated with -4.

| Candidate | [a,b) | Value |
|---|---|---:|
|Start at current value|[2,3)|-4|
|Extend old high 3|[1,3)|-12|
|Extend old low -6|[0,3)|24|

High is 24 from `[0,3)`, low is -12 from `[1,3)`, and best becomes 24. The old minimum produced the winner. A one-state scan would have retained only 3 at the previous endpoint and would now compare -4 with -12, missing 24.

![Diagram: product sign and zero trace](diagrams/product-sign-and-zero-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["-2: high -2, low -2, best -2"] --> B["3: high 3, low -6, best 3"]
 B --> C["-4: old low -6 becomes high 24"]
 C --> D["0: ending extrema both zero"]
 D --> E["-1: high 0, low -1"]
 E --> F["Global best stays 24, range 0 to 3 exclusive"]
```

</details>

## Zero changes the witness question

At index 3, value 0 makes every interval ending here have product 0. For values, high=low=0 is enough. For our earliest-start tie rule, choose `[0,4)` for both states.

Notice that the previous high happened to start at 0 in this example. That is not guaranteed in every array. The implementation uses index 0 directly rather than assuming an old extreme remembers the earliest possible start.

Best remains 24 from `[0,3)` because zero is smaller. At index 4, value -1 gives a singleton -1 and two zero extensions. High becomes 0 from `[0,5)`, low becomes -1 from `[4,5)`, and best remains 24.

The final ending high is 0, but the answer is 24. This is why the global best is a separate state.

## A zero tie that changes the returned range

For `[-2,0,-1]`, the maximum value is 0. At index 1, every interval ending at the zero ties. The library chooses `[0,2)` over `[1,2)` because the start is earlier. At index 2, extending the zero gives `[0,3)`, also with product 0. The global answer keeps `[0,2)` because the starts tie and its end is earlier.

The official value-only problem accepts 0 without any index requirement. The range rule here belongs to the library and its tests. A different valid witness is not an error unless the API promised a particular tie policy.

## Check the zero rule independently

Take `[0,-2,3,0]`. Before the last zero, the ending products are 0 from `[0,3)`, -6 from `[1,3)` and 3 from `[2,3)`. The earliest start, index 0, belongs to neither extreme. Extending only the retained extrema into the last zero would offer starts 1 and 2, not 0.

The direct rule fixes this without storing every start: at a zero, `[0,i+1)` is always valid and always has the earliest possible start. The independent interval oracle checks the entire witness contract across every five-value array through length 7, rather than only checking the product.

## Cost and testing

There are n endpoint updates. Each has at most two product extensions, constant candidate comparisons and a constant number of live records. Exact products can grow in bit length; this is O(n) arithmetic operations, not a constant-byte bound.

The test oracle recomputes each interval from scratch and visits starts then ends in increasing order. It updates only on a strictly larger product, so equal products naturally retain the earliest start and end. This independently checks the DP's comparator and special zero witness rule.

Two clean Java 17 builds and local execution of verified official examples are evidence of local correctness, not claims of online acceptance or personal interview experience.

[Source note](../04-arrays/notes/25-maximum-product-subarray.md) · [Pattern](../patterns/running-product-extrema.md) · [Comparison](../comparisons/product-extrema-vs-sum-and-prefix.md) · [Practice](../problem-sets/product-state-contracts.md) · [Arrays](../04-arrays/README.md) · [Repository](../README.md)
