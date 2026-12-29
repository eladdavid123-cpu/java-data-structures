package segmenttree;

/** Array-based segment tree for range maximum queries. */
public class MaximumSegmentTreeByArray extends SegmentTreeByArray {

    public MaximumSegmentTreeByArray(int[] arr) {
        super(arr);
    }

    @Override
    protected int combine(int left, int right) {
        return Math.max(left, right);
    }
}
