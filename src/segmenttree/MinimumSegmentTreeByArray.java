package segmenttree;

/** Array-based segment tree for range minimum queries. */
public class MinimumSegmentTreeByArray extends SegmentTreeByArray {

    public MinimumSegmentTreeByArray(int[] arr) {
        super(arr);
    }

    @Override
    protected int combine(int left, int right) {
        return Math.min(left, right);
    }
}
