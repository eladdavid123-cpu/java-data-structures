package segmenttree;

/** Node-based segment tree for range maximum queries. */
public class MaximumSegmentTreeByTree extends SegmentTreeByTree {

    public MaximumSegmentTreeByTree(int[] arr) {
        super(arr);
    }

    @Override
    protected int valueOf(SegmentTreeNode node) {
        return node.getMax();
    }
}
