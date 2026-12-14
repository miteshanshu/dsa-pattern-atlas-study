# Product Except Self Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [1822](https://leetcode.com/problems/sign-of-the-product-of-an-array/) (Easy), [1352](https://leetcode.com/problems/product-of-the-last-k-numbers/) (Medium) and [2012](https://leetcode.com/problems/sum-of-beauty-in-the-array/) (Medium). All three were free to read when I checked, and none of them was used in this repository before this row.

Product of Array Except Self (238) is the plain form of this row. It already has its own lesson in the earlier [Product Except Self note of the Arrays chapter](../../04-arrays/notes/18-product-except-self.md) and its own problem page, so it is not repeated here, and the same goes for Maximum Product Subarray (152) and Construct Product Matrix (2906), which appear in earlier Atlas pages. The main class `ProductExceptSelf` still answers the 238 question and is tested on it.

Be aware of three limits. First, no Hard problem is selected here, so the set goes from Easy to Medium. Second, 1822 needs neither cell array, because only the sign of the whole product matters. Third, 2012 keeps a prefix aggregate and a suffix aggregate, but of a maximum and a minimum, not of a product. Only 1352 uses prefix products, and there they are divided, with a restart at each zero.

![Diagram: Product Except Self Practice](../diagrams/product-self-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1822: only the sign of the product"] --> B
 B["1352: prefix products, restart at zero"] --> C
 C["2012: prefix maximum, suffix minimum"] --> D
 D["One idea: keep each side separately"]
```

</details>

[Editable diagram](../diagrams/product-self-practice.mmd).

## Easy

### 1822 Sign of the Product of an Array (Easy)

Official 1822: implement `signFunc(x)` that returns 1 if `x` is positive, -1 if negative and 0 if zero. Given an integer array `nums`, let `product` be the product of all values in the array. Return `signFunc(product)`. Official limits: `1 <= nums.length <= 1000` and `-100 <= nums[i] <= 100`.

<details>
<summary>Hint 1</summary>

The product can be enormous. Which part of the product do you actually need?
</details>

<details>
<summary>Hint 2</summary>

A zero makes the product 0. Otherwise each negative value flips the sign.
</details>

<details>
<summary>Hint 3</summary>

Start with sign 1, return 0 at the first zero and flip the sign for each negative.
</details>

## Medium

### 1352 Product of the Last K Numbers (Medium)

Official 1352: design an algorithm that accepts a stream of integers and retrieves the product of the last `k` integers of the stream. Implement the class `ProductOfNumbers` with a constructor, a method `add(int num)` that appends `num` to the stream, and a method `getProduct(int k)` that returns the product of the last `k` numbers in the current list, where the current list always has at least `k` numbers. The test cases are generated so that the product of any contiguous sequence fits in a 32-bit integer. Official limits: `0 <= num <= 100`, `1 <= k <= 4 * 10^4`, at most `4 * 10^4` calls, and the follow-up asks for O(1) `getProduct` and `add`.

<details>
<summary>Hint 1</summary>

A product of the last `k` values is a product of a prefix divided by a shorter prefix. What is the trouble when a value is 0?
</details>

<details>
<summary>Hint 2</summary>

Keep prefix products since the last zero and restart them at a zero. When `k` reaches back to the zero, the product is 0.
</details>

<details>
<summary>Hint 3</summary>

With a list of size `s` and `k < s`, the answer is the last cell divided by the cell `k` places before it. Start the list with the single cell 1.
</details>

### 2012 Sum of Beauty in the Array (Medium)

Official 2012: given a 0-indexed integer array `nums`, for each index `i` with `1 <= i <= nums.length - 2` the beauty of `nums[i]` is 2 if `nums[j] < nums[i] < nums[k]` for all `0 <= j < i` and all `i < k <= nums.length - 1`, otherwise 1 if `nums[i - 1] < nums[i] < nums[i + 1]`, otherwise 0. Return the sum of the beauty of all `nums[i]` with `1 <= i <= nums.length - 2`. Official limits: `3 <= nums.length <= 10^5` and `1 <= nums[i] <= 10^5`.

<details>
<summary>Hint 1</summary>

The condition for 2 points compares a value with every value before it and every value after it. Which single value on each side decides it?
</details>

<details>
<summary>Hint 2</summary>

The largest value before and the smallest value after decide the first case. The neighbours decide the second.
</details>

<details>
<summary>Hint 3</summary>

Store the smallest value from each position to the right. Keep the largest value so far as one variable, and test before adding the value to the maximum.
</details>

## Hard

No Hard problem is selected in this lesson.

## Order

Do 1822 first, where the product is replaced by its sign and the empty product shows up as the starting sign. Then 1352, where prefix products answer a query by division and a zero has to restart them. Do 2012 last: it needs the two sides, but with a maximum and a minimum, so it shows the idea of this row without the multiplication.
