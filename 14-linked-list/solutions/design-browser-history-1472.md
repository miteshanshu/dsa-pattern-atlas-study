[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 1472. Design Browser History

Medium. A browser starts on a home page. It visits pages, moves back a number of steps and moves forward a number of steps. A visit clears everything after the current page, and back and forward stop at the ends instead of failing. There is no capacity limit.

## The examples

- Starting on leetcode.com and visiting google.com, facebook.com and youtube.com, then moving back one answers facebook.com, back one answers google.com, forward one answers facebook.com, visiting linkedin.com and forwarding two answers linkedin.com, and back two answers google.com, back seven answers leetcode.com.

## The solution

Each page is a node with the page before it and the page after it, and the history keeps one reference, the current page. A visit makes a node, cuts the current page's forward chain with one write, links the new page behind the current one and makes it current.

Back and forward follow one reference per step and stop when the reference runs out, which is exactly the clamping the problem asks for: asking for more steps than exist simply arrives at the end.

The cut is the row's technique at its smallest. A singly linked list could not cut the forward chain, because the pages after the current one are only reachable through the current page's next reference and there is no way back to the current page from them.

## What it costs

A visit is constant: one node and three writes. Back and forward cost one step per page moved. Memory is one node per page ever visited in the current chain, and the pages that were cut are no longer reachable from the history.

## How it relates to the row

This is the removal of the row's structure used to delete a whole tail at once. The lesson removes one node; here one write removes every page after the current one, because the chain behind them is the only reference to them.

![Diagram: The history](../diagrams/list-links-solution-1472.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One page per node"] --> B["One current page reference"] --> C["A visit cuts the forward chain"] --> D["Back and forward follow one reference"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

An array with an index and a length answers this, and so does a list. Ask which one makes a visit cheap when the pages after the current one have to disappear.

</details>

<details>
<summary>Hint 2</summary>

Keep the current page as a node with a page before it and a page after it. What single write makes every forward page unreachable?

</details>

<details>
<summary>Hint 3</summary>

Set the current page's next reference to nothing before you link the new page behind it, then move the current reference forward. Back and forward are loops that stop when the reference is nothing.

</details>

## The accepted source

The class is kept in the chapter at native/design-browser-history/BrowserHistory.java, and the judge adapter is judge/design-browser-history/Solution.java.

```java
class BrowserHistory {

    private static final class Page {
        final String url;
        Page prev;
        Page next;

        Page(String url) {
            this.url = url;
        }
    }

    private Page current;

    public BrowserHistory(String homepage) {
        current = new Page(homepage);
    }

    public void visit(String url) {
        Page page = new Page(url);
        current.next = null;
        page.prev = current;
        current.next = page;
        current = page;
    }

    public String back(int steps) {
        while (steps > 0 && current.prev != null) {
            current = current.prev;
            steps--;
        }
        return current.url;
    }

    public String forward(int steps) {
        while (steps > 0 && current.next != null) {
            current = current.next;
            steps--;
        }
        return current.url;
    }
}
```
