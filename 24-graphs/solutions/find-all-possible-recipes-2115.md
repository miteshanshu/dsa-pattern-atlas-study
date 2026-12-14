# 2115 Find All Possible Recipes from Given Supplies

## The problem

Given the recipes, the ingredients each one needs, and the supplies on the shelf, return every recipe that can be made, counting a recipe as an ingredient once it can be made. The official examples answer one recipe from a shelf that holds its ingredients, and two recipes where the second needs the first.

## The route

Treat the shelf as the courses that start free. Every recipe keeps a count of the ingredients it still lacks. When an ingredient becomes available, the count of each recipe naming it drops, and a recipe whose count reaches zero can be made and becomes available in turn.

That is the row's peel with the free set supplied from outside the graph rather than from within it.

## The pass

```java
                if (left == 0) {
                    made.add(recipe);
                    ready.addLast(recipe);
```

## Why a recipe is an ingredient

A recipe that can be made is a resource for the next one, so it has to join the available set the moment its count reaches zero. Skipping that step answers only the recipes that need nothing but supplies.

## The official examples

- One recipe needing yeast and flour, with both on the shelf, answers that recipe.
- Two recipes where the second needs the first, with the first's ingredients on the shelf, answers both.
- Three recipes where the third needs the second, answers all three.

## Costs

Each recipe's ingredient list is read once to count and once to unlock, so the time is the total number of ingredients and the space is the same in maps.
![Diagram: the shelf unlocking recipes](../diagrams/sched-solution-2115.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Shelf: yeast, flour"] --> B["Bread can be made"]
    B --> C["Bread joins the shelf"]
    C --> D["Sandwich can be made"]
```

</details>
