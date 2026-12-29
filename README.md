# Java Data Structures

An AVL tree, two hash tables, segment trees and a generic map, implemented from scratch in Java and checked against
Java's own collections on random data.

| Folder | What is inside |
|---|---|
| [`src/spellbook`](src/spellbook) | A spell catalogue: AVL tree, double hashing table, and a hash table of AVL trees |
| [`src/segmenttree`](src/segmenttree) | Range maximum, minimum and sum queries, with a node-based and an array-based tree |
| [`src/searchtree`](src/searchtree) | Generic binary search tree and a key-value map on top of it |
| [`test`](test) | Randomized tests and edge cases, no libraries needed |

## `spellbook`

Stores spells, each with a name, a category, a power level and the words that cast it.

- **`AVLTree`** orders spells by power level, then by name. After every insert, the heights are updated on the way back
  up and one of the four rotation cases (LL, LR, RR, RL) restores the balance. `getTopK` walks the tree from the largest
  spell down and stops after *k*.
- **`HashAVLSpellTable`** hashes the category and resolves collisions by chaining. Each category has its own AVL tree,
  so a search only touches spells of that category.
- **`DoubleHashTable`** finds the casting words by name using open addressing. The step size comes from a second hash
  function, and `getLastSteps` reports how many occupied cells the last operation passed. The capacity is fixed and
  should be a prime above 2, so that probing can reach every cell.

```java
HashAVLSpellTable book = new HashAVLSpellTable(11);
book.addSpell(new Spell("Fireball", "fire", 70, "ignis"));
book.addSpell(new Spell("Spark", "fire", 15, "scintilla"));
book.getTopK("fire", 1);                  // the strongest fire spell: Fireball
book.searchSpell("fire", "Spark", 15);    // finds Spark
```

## `segmenttree`

Answers "what is the maximum / minimum / sum between index *l* and index *r*?" while the numbers keep changing.
A plain loop needs O(n) per query. A segment tree keeps the answer for nested segments and needs O(log n).

- **`SegmentTreeByTree`** uses linked nodes, and each node keeps the minimum, maximum and sum of its segment.
- **`SegmentTreeByArray`** keeps the tree in one array: the children of node *i* are *2i* and *2i+1*.
- **Shared code**: building, updating and querying are written once in each abstract class. The maximum, minimum and sum
  versions only supply the operation that differs (template method pattern).
- **`NumberAnalyzer`** combines three trees to answer all the queries on one list. It is iterable, and is also a
  comparator that ranks even numbers above odd ones.

```java
NumberAnalyzer numbers = new NumberAnalyzerByArrays(new Integer[]{1, 3, 5, 7, 9, 11});
numbers.getSum(1, 3);     // 15
numbers.update(0, 10);
numbers.getSum(0, 5);     // 45
```

## `searchtree`

- **`BinarySearchTree<T extends Comparable<T>>`** is a generic tree of unique values. Its iterator uses a stack to
  return them in sorted order.
- **`Map<T, E>`** stores key-value pairs in that tree, compared by key only. `add` returns `false` and keeps the old value
  if the key already exists.

```java
Map<String, Integer> ages = new Map<>();
ages.add("Dana", 24);     // true
ages.get("Dana");         // 24
```

## Running time

| Structure | Insert / update | Search / query | Notes |
|---|---|---|---|
| `AVLTree` | O(log n) | O(log n) | Top *k* in O(k + log n) |
| `DoubleHashTable` | O(1) on average | O(1) on average | O(n) when nearly full |
| `SegmentTree` | O(log n) | O(log n) | Built in O(n) |
| `BinarySearchTree`, `Map` | O(h) | O(h) | *h* is the height: about log n for random input, n for sorted input |

## Run the tests

Tested with JDK 20.

```bash
javac -encoding UTF-8 -d out src/spellbook/*.java src/segmenttree/*.java src/searchtree/*.java test/AllTests.java
java -cp out AllTests
```
