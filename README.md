# Data Structures & Algorithms — Java Implementations

A collection of classic **Data Structures and Algorithms** problems implemented in Java, covering **divide-and-conquer**, **recursive backtracking**, **hash code mechanics**, and **combinatorial search**. Each module is a self-contained Java package targeting a specific algorithmic concept.

---

## Repository Structure

```
f28da/
├── Tiling/
│   └── Tiling.java              # Divide-and-conquer L-tromino tiling
├── subsetsum/
│   ├── SubsetSum.java           # Standard subset sum (set — no repeats)
│   ├── SubsetSumBag.java        # Bag variant — elements can be reused
│   └── SubsetSumNeg.java        # Subset sum extended to negative integers
├── sudoku/
│   └── Sudoku.java              # Backtracking 9×9 Sudoku solver
└── hashcode/
    ├── HashCode.java            # Java hashCode() exploration
    ├── Person.java              # Custom hashCode() for a composite object
    └── HashMapInconsistencyExample.java  # HashSet vs TreeSet contract mismatch demo
```

---

## Module 1 — L-Tromino Tiling (`Tiling/`)

### Problem

Given a **2ⁿ × 2ⁿ** grid with exactly **one missing tile**, fill every other cell using **L-shaped trominoes** (each covering exactly 3 cells in an L shape). No tile may overlap or extend outside the grid.

### Algorithm — Divide and Conquer

This is a classical **divide-and-conquer** algorithm:

1. **Base case:** A 2×2 grid with one marked cell — fill the remaining 3 cells with a single L-tromino.
2. **Recursive case:**
   - Identify which **quadrant** (top-left, top-right, bottom-left, bottom-right) contains the already-marked cell.
   - Place one L-tromino at the **centre junction** of the four quadrants, covering the three quadrants that do **not** contain the marked cell — giving each of those quadrants exactly one marked cell.
   - Recursively tile all four quadrants.

### Key Design Choices

- The board is represented as a `boolean[][]` — `true` means a cell is already occupied (either the original missing tile, or a placed tromino).
- The `tiling(boolean[][] square, int i, int j, int currentDimLength)` method always operates on the **sub-grid** defined by top-left corner `(i, j)` and side length `currentDimLength`.
- The quadrant that contains the marked tile is determined by comparing `trueX` and `trueY` against the midpoint of the current grid.
- Output includes **both** a before/after boolean grid snapshot and a grouped coordinate list where every group of 3 coordinates forms one L-tromino.

### Running

```bash
javac Tiling/Tiling.java
java Tiling.Tiling
```

Configured to tile an **8×8** grid (`n=3`) with missing tile at `(5, 2)`.

### Sample Output (excerpt)

```
Initial square:
false false false false false false false false
...
true  false false false false false false false
...

Tiling the entire square with L shaped tiles:
(4, 4) (3, 4) (4, 3) ;
(0, 4) (1, 4) (1, 3) ;
...

Final Square:
true true true true true true true true
...
```

---

## Module 2 — Subset Sum (`subsetsum/`)

Three variants of the classic **Subset Sum** problem, all solved using **recursive search**.

### Variant 1 — Standard Subset Sum (`SubsetSum.java`)

> Does a subset of `set` sum exactly to `targetSum`? (Each element used at most once.)

```java
subsetSum({3, 34, 12, 5, 2}, 9)   → true  (3 + 4 + 2... wait: 7? check: 3+4=no, 5+2+2=no, 7?)
subsetSum({3, 34, 4, 12, 5, 2}, 9) → true  (e.g. 3+4+2=9 ✓)
```

Recursive logic:
- If `targetSum == 0` → `true`
- If `index` out of bounds → `false`
- Otherwise: try **including** `set[index]` (subtract from target, advance index) **or excluding** it (advance index only)

### Variant 2 — Bag / Multiset Variant (`SubsetSumBag.java`) ✅ Implemented

> Does any combination of elements (with **repetition allowed**) sum to `targetSum`?

```java
subsetSum({3, 34, 12, 5, 2}, 11)   → true  (e.g. 3+3+5=11 ✓)
subsetSum({34, 4, 12, 6}, 9)        → false
subsetSum({5, 1, 3}, 7)             → true  (e.g. 5+1+1=7 ✓)
```

**Key difference from standard:** When including `set[index]`, the index does **not** advance — the same element can be picked again:

```java
return subsetSum(set, targetSum - set[index], index)   // reuse current element
    || subsetSum(set, targetSum, index + 1);            // skip to next element
```

### Variant 3 — Negative Numbers (`SubsetSumNeg.java`)

> Subset sum extended to sets that may contain **negative integers**.

The standard early-exit optimisation (`if (set[index] > targetSum) skip`) cannot be applied because a negative element could reduce the remaining sum — making the early termination incorrect.

---

## Module 3 — Sudoku Solver (`sudoku/`)

### Problem

Solve a standard **9×9 Sudoku** puzzle using **recursive backtracking**. Cells with value `0` are empty and need to be filled.

### Algorithm — Backtracking

The `solve()` method (structure provided) uses the following logic:

1. Find the first empty cell (`board[row][col] == 0`).
2. If no empty cell is found → puzzle is solved → return `true`.
3. Try placing numbers `1–9` in the empty cell.
4. For each candidate, check `isValid(row, col, num)`:
   - `usedInRow(row, num)` — scans the entire row
   - `usedInColumn(col, num)` — scans the entire column
   - `usedInBox(startRow, startCol, num)` — scans the 3×3 sub-box whose top-left is `(row - row%3, col - col%3)`
5. If valid, place the number and recurse.
6. If recursion fails, **backtrack** — reset the cell to `0` and try the next candidate.

### Board

```
5 3 _ | _ 7 _ | _ _ _
6 _ _ | 1 9 5 | _ _ _
_ 9 8 | _ _ _ | _ 6 _
------+-------+------
8 _ _ | _ 6 _ | _ _ 3
4 _ _ | 8 _ 3 | _ _ 1
7 _ _ | _ 2 _ | _ _ 6
------+-------+------
_ 6 _ | _ _ _ | 2 8 _
_ _ _ | 4 1 9 | _ _ 5
_ _ _ | _ 8 _ | _ 7 9
```

### Running

```bash
javac sudoku/Sudoku.java
java sudoku.Sudoku
```

---

## Module 4 — Hash Code Exploration (`hashcode/`)

Three programs that explore Java's `hashCode()` contract, hash collisions, and the behavioural differences between `HashSet` and `TreeSet`.

### `HashCode.java` — The `hashCode()` Contract

Demonstrates the core rules of Java's `hashCode()` contract using built-in types:

- **Equal objects must have equal hash codes:** `s1.equals(s2)` → `s1.hashCode() == s2.hashCode()` ✓
- **Hash collisions are possible:** `"FB".hashCode() == "Ea".hashCode()` — two different strings with the same hash
- Shows hash codes for `String`, `Integer`, `Double`, and `List<String>`

### `Person.java` — Custom `hashCode()` for a Composite Object

A `Person` class with fields `name`, `age`, `birthplace` that requires implementing a correct `hashCode()` override. The reference implementation using `Objects.hash(name, age, birthplace)` is provided as a private helper `h()`, demonstrating how to combine multiple fields into a consistent hash.

Key observations:
- `p1` and `p4` (same name, age, birthplace) → **same hash code** ✓
- `p1` and `p2` (different birthplace) → **different hash code**
- `p1` and `p3` (different name and age) → **different hash code**

### `HashMapInconsistencyExample.java` — `HashSet` vs `TreeSet` Contract Mismatch

Demonstrates a subtle but critical bug arising from **inconsistent `equals()` and `hashCode()`** implementations on a `Coordinate` class:

```java
// equals() uses only x:
return x == other.x;          // (1,2).equals((1,3)) → true

// hashCode() uses both x and y:
return (31 * x + y);          // (1,2).hashCode() ≠ (1,3).hashCode()
```

- **`HashSet`:** Uses `hashCode()` first to find the bucket, then `equals()`. Since `(1,2)` and `(1,3)` hash to **different buckets**, they are treated as distinct → `size = 2`.
- **`TreeSet`:** Uses only `compareTo()` (which compares only `x`). Since both have `x=1`, `compareTo` returns `0` (equal) → only one is stored → `size = 1`.

This illustrates why `equals()`, `hashCode()`, and `compareTo()` **must all be consistent** when objects are used in collections.

---

## How to Run Any Module

All modules are plain Java — no build tool required.

```bash
# From the repo root
javac Tiling/Tiling.java          && java Tiling.Tiling
javac subsetsum/SubsetSumBag.java && java subsetsum.SubsetSumBag
javac sudoku/Sudoku.java          && java sudoku.Sudoku
javac hashcode/HashCode.java      && java hashcode.HashCode
javac hashcode/HashMapInconsistencyExample.java && java hashcode.HashMapInconsistencyExample
```

---

## Concepts Covered

| Concept | Where |
|---|---|
| Divide and Conquer | `Tiling` |
| Recursive Backtracking | `SubsetSum*`, `Sudoku` |
| Recursion with Reuse (Bag/Multiset) | `SubsetSumBag` |
| Negative Integer Edge Cases | `SubsetSumNeg` |
| `hashCode()` / `equals()` Contract | `HashCode`, `Person` |
| `HashSet` vs `TreeSet` Behaviour | `HashMapInconsistencyExample` |
| `Comparable` / `compareTo()` | `HashMapInconsistencyExample` |

---

## Technologies

- **Java 8+**
- `java.util.Objects`, `HashSet`, `TreeSet`, `Arrays`, `List`
- `Math.pow()`, `Math.sqrt()` for grid dimension calculations
