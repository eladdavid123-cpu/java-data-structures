package segmenttree;

/** A segment tree: answers a query on any range of an array, and updates single elements, in O(log n). */
public interface SegmentTree {

    /** Builds the tree from the given array, which must not be empty. */
    void build(int[] arr);

    /** Returns the result for the range [left, right], both ends included. */
    int queryRange(int left, int right);

    /** Replaces the element at the given index. */
    void update(int index, int value);

    /** Returns the number of elements in the original array. */
    int size();
}
