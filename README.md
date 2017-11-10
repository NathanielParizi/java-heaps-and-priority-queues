# Heaps and priority queues in Java

A Java PriorityQueue maintains a heap. Reading its smallest element takes O(1) time. Adding or removing an element takes O(log(h + 1)) time for heap size h.

## Kth-largest value

Keep the largest k values seen so far in a min-heap. Once it is full, its smallest value is the cutoff. Replace that value only when a larger one arrives. At the end, the cutoff is the kth-largest value. Duplicates count separately, so the second-largest value in [5, 5, 1] is 5.

## Merge sorted sequences

Start with one cursor per nonempty input array. The smallest remaining value must be at one of these cursors because each array is sorted in ascending order. Remove the smallest cursor, append its value, then advance it and reinsert it if its array has more values. This preserves duplicates and leaves the input arrays unchanged.

## Big O complexity

| Example | Worst-case time | Auxiliary space | Output space |
| --- | --- | --- | --- |
| Kth-largest of n values | O(n log(k + 1)) | O(k) | O(1) |
| Merge s arrays containing N total values, with m nonempty arrays | O(s + N log(m + 1)) | O(m) | O(N) |

## Run

```sh
javac HeapExamples.java
java HeapExamples
```

Expected output

```text
5
[1, 1, 2, 3, 4, 6, 8]
```
