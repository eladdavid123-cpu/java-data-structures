package segmenttree;

/** A node that keeps the minimum, maximum and sum of the segment [start, end]. */
public class SegmentTreeNode {
    private final int start;
    private final int end;
    private final SegmentTreeNode left;
    private final SegmentTreeNode right;
    private int min;
    private int max;
    private int sum;

    /** Creates a leaf for a single element. */
    public SegmentTreeNode(int index, int value) {
        this.start = index;
        this.end = index;
        this.left = null;
        this.right = null;
        setValue(value);
    }

    /** Creates a node that covers two neighbouring segments. */
    public SegmentTreeNode(SegmentTreeNode left, SegmentTreeNode right) {
        this.start = left.start;
        this.end = right.end;
        this.left = left;
        this.right = right;
        refresh();
    }

    /** Sets the value of a leaf. */
    void setValue(int value) {
        min = value;
        max = value;
        sum = value;
    }

    /** Recalculates the values from the two children. */
    void refresh() {
        min = Math.min(left.min, right.min);
        max = Math.max(left.max, right.max);
        sum = left.sum + right.sum;
    }

    public boolean isLeaf() {
        return left == null;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }

    public SegmentTreeNode getLeft() {
        return left;
    }

    public SegmentTreeNode getRight() {
        return right;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    public int getSum() {
        return sum;
    }
}
