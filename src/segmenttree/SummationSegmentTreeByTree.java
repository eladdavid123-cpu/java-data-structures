package segmenttree;

/** Node-based segment tree for range sum queries. */
public class SummationSegmentTreeByTree extends SegmentTreeByTree {

    public SummationSegmentTreeByTree(int[] arr) {
        super(arr);
    }

    @Override
    protected int valueOf(SegmentTreeNode node) {
        return node.getSum();
    }
}
