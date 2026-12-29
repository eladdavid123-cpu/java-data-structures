package segmenttree;

/**
 * Segment tree stored in an array. Nodes are numbered from 1: the children of node i are 2i and 2i+1,
 * and node i is kept in cell i-1. Subclasses choose how two segments are combined.
 */
public abstract class SegmentTreeByArray implements SegmentTree {
    /** Cells that no node uses stay null. */
    protected Integer[] tree;
    protected int size;

    public SegmentTreeByArray(int[] arr) {
        build(arr);
    }

    /** Combines the results of two neighbouring segments. */
    protected abstract int combine(int left, int right);

    @Override
    public void build(int[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("The array is empty");
        }
        size = arr.length;
        int leaves = 1;
        while (leaves < size) {
            leaves *= 2;
        }
        tree = new Integer[2 * leaves - 1];
        build(arr, 1, 0, size - 1);
    }

    private void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node - 1] = arr[start];
            return;
        }
        int middle = (start + end) / 2;
        build(arr, 2 * node, start, middle);
        build(arr, 2 * node + 1, middle + 1, end);
        refresh(node);
    }

    /** Recalculates a node from its two children. */
    private void refresh(int node) {
        tree[node - 1] = combine(tree[2 * node - 1], tree[2 * node]);
    }

    @Override
    public void update(int index, int value) {
        Ranges.check(index, index, size);
        update(index, value, 1, 0, size - 1);
    }

    private void update(int index, int value, int node, int start, int end) {
        if (start == end) {
            tree[node - 1] = value;
            return;
        }
        int middle = (start + end) / 2;
        if (index <= middle) {
            update(index, value, 2 * node, start, middle);
        } else {
            update(index, value, 2 * node + 1, middle + 1, end);
        }
        refresh(node);
    }

    @Override
    public int queryRange(int left, int right) {
        Ranges.check(left, right, size);
        return query(1, 0, size - 1, left, right);
    }

    private int query(int node, int start, int end, int left, int right) {
        if (start == left && end == right) {
            return tree[node - 1];
        }
        int middle = (start + end) / 2;
        if (right <= middle) {
            return query(2 * node, start, middle, left, right);
        }
        if (left > middle) {
            return query(2 * node + 1, middle + 1, end, left, right);
        }
        return combine(query(2 * node, start, middle, left, middle),
                query(2 * node + 1, middle + 1, end, middle + 1, right));
    }

    @Override
    public int size() {
        return size;
    }

    /** Returns the cells in order, with "-" for unused ones, for example " [ 30 20 30 10 20 - - ] ". */
    @Override
    public String toString() {
        StringBuilder text = new StringBuilder(" [ ");
        for (Integer value : tree) {
            text.append(value == null ? "-" : value).append(' ');
        }
        return text.append("] ").toString();
    }
}
