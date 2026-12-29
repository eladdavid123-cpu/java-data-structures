package segmenttree;

/** Array-based segment tree for range sum queries. */
public class SummationSegmentTreeByArray extends SegmentTreeByArray {

    public SummationSegmentTreeByArray(int[] arr) {
        super(arr);
    }

    @Override
    protected int combine(int left, int right) {
        return left + right;
    }
}
