package segmenttree;

/** Node-based segment tree for range minimum queries. */
public class MinimumSegmentTreeByTree extends SegmentTreeByTree {

    public MinimumSegmentTreeByTree(int[] arr) {
        super(arr);
    }

    @Override
    protected int valueOf(SegmentTreeNode node) {
        return node.getMin();
    }
}
