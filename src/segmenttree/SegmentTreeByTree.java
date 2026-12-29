package segmenttree;

/** Segment tree made of linked nodes. Subclasses choose which value of the node is the answer. */
public abstract class SegmentTreeByTree implements SegmentTree {
    protected SegmentTreeNode root;

    public SegmentTreeByTree(int[] arr) {
        build(arr);
    }

    /** Returns the value this tree is about: minimum, maximum or sum. */
    protected abstract int valueOf(SegmentTreeNode node);

    @Override
    public void build(int[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("The array is empty");
        }
        root = build(arr, 0, arr.length - 1);
    }

    private SegmentTreeNode build(int[] arr, int start, int end) {
        if (start == end) {
            return new SegmentTreeNode(start, arr[start]);
        }
        int middle = (start + end) / 2;
        return new SegmentTreeNode(build(arr, start, middle), build(arr, middle + 1, end));
    }

    @Override
    public void update(int index, int value) {
        Ranges.check(index, index, size());
        update(root, index, value);
    }

    private void update(SegmentTreeNode node, int index, int value) {
        if (node.isLeaf()) {
            node.setValue(value);
            return;
        }
        update(index <= node.getLeft().getEnd() ? node.getLeft() : node.getRight(), index, value);
        node.refresh();
    }

    @Override
    public int queryRange(int left, int right) {
        Ranges.check(left, right, size());
        return valueOf(query(root, left, right));
    }

    /** Returns a node that holds the values of exactly [left, right]. */
    private SegmentTreeNode query(SegmentTreeNode node, int left, int right) {
        if (node.getStart() == left && node.getEnd() == right) {
            return node;
        }
        int middle = node.getLeft().getEnd();
        if (right <= middle) {
            return query(node.getLeft(), left, right);
        }
        if (left > middle) {
            return query(node.getRight(), left, right);
        }
        return new SegmentTreeNode(query(node.getLeft(), left, middle), query(node.getRight(), middle + 1, right));
    }

    @Override
    public int size() {
        return root.getEnd() + 1;
    }

    /** Returns the values in pre-order, for example " [ 30 20 10 20 30 ] ". */
    @Override
    public String toString() {
        StringBuilder text = new StringBuilder(" [ ");
        append(root, text);
        return text.append("] ").toString();
    }

    private void append(SegmentTreeNode node, StringBuilder text) {
        text.append(valueOf(node)).append(' ');
        if (!node.isLeaf()) {
            append(node.getLeft(), text);
            append(node.getRight(), text);
        }
    }
}
