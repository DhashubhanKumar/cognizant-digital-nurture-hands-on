# Asymptotic Complexity Analysis - Friend's Exercises

This document reviews the complexity analysis of the data structures and algorithms selected for the friend's practice exercises.

---

## Exercise 1: Inventory Management System (ArrayList)

### Chosen Data Structure
- `ArrayList<Product>`

### Complexity Analysis
- **Add**: $O(1)$ amortized time as elements are appended at the end of the list.
- **Update**: $O(N)$ since we must iterate through the list to find the matching ID.
- **Delete**: $O(N)$ due to finding the element and shifting downstream elements.
- **Search**: $O(N)$ linear scanning.

### Contrast
This differs from the $O(1)$ `HashMap` solution by showing list-based storage characteristics, where search, updates, and deletes scale linearly with size.

---

## Exercise 2 & 6: Search Algorithms (SearchService & BookSearchEngine)

- **Linear Search**: Checks each item sequentially. Time complexity is $O(N)$ on average and worst-case.
- **Binary Search**: Halves the search space. Time complexity is $O(\log N)$ on average and worst-case. Requires elements to be sorted.

---

## Exercise 3: Sorting Book Records (BookSorter)

- **Bubble Sort**: Comparison sort running in $O(N^2)$ average and worst-case time.
- **Quick Sort**: Divide-and-conquer sort running in $O(N \log N)$ average-case and $O(N^2)$ worst-case.
- **Space Complexity**: Bubble Sort requires $O(1)$ auxiliary memory (in-place). Quick Sort requires $O(\log N)$ auxiliary space due to recursion.

---

## Exercise 4: Employee Management System (Array Directory)

- Stored in a fixed-size `Employee[]` array.
- **Add**: $O(1)$ if space exists.
- **Search**: $O(N)$ scan.
- **Delete**: $O(N)$ to shift items left and fill the gap.

---

## Exercise 5: Task Management (Linked List with Tail Pointer)

- **Add (Append)**: $O(1)$ since we maintain a `tail` pointer, allowing direct attachment to the tail node. This is an upgrade from standard head-only lists which require $O(N)$ scanning to append.
- **Search / Delete**: $O(N)$ to scan the list.

---

## Exercise 7: Financial Forecasting (Iterative)

- **Iterative Loop**:
  - Time Complexity: $O(N)$
  - Space Complexity: $O(1)$ auxiliary space. This is highly optimal compared to the recursive call stack overhead ($O(N)$ space) in the previous version.
