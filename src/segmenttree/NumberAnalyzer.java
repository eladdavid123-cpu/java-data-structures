package segmenttree;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

/**
 * Answers maximum, minimum and sum queries on ranges of a list of numbers, using one segment tree for each.
 * Subclasses choose the kind of segment tree.
 *
 * <p>As a comparator, it ranks every even number above every odd one, and numbers of the same parity by value.
 * Sorting with it puts the odd numbers first, then the even ones. Iteration follows the order of the array.
 */
public abstract class NumberAnalyzer implements Iterable<Integer>, Comparator<Integer> {
    private final Integer[] numbers;
    private final SegmentTree maxTree;
    private final SegmentTree minTree;
    private final SegmentTree sumTree;

    protected NumberAnalyzer(Integer[] numbers, SegmentTree maxTree, SegmentTree minTree, SegmentTree sumTree) {
        this.numbers = numbers.clone();
        this.maxTree = maxTree;
        this.minTree = minTree;
        this.sumTree = sumTree;
    }

    protected static int[] toIntArray(Integer[] numbers) {
        int[] result = new int[numbers.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = numbers[i];
        }
        return result;
    }

    public Integer getMax(int left, int right) {
        return maxTree.queryRange(left, right);
    }

    public Integer getMin(int left, int right) {
        return minTree.queryRange(left, right);
    }

    public Integer getSum(int left, int right) {
        return sumTree.queryRange(left, right);
    }

    public void update(int index, int value) {
        maxTree.update(index, value);
        minTree.update(index, value);
        sumTree.update(index, value);
        numbers[index] = value;
    }

    @Override
    public int compare(Integer a, Integer b) {
        boolean aEven = a % 2 == 0;
        boolean bEven = b % 2 == 0;
        return aEven == bEven ? Integer.compare(a, b) : Boolean.compare(aEven, bEven);
    }

    /** Goes over the numbers in their order in the array. */
    @Override
    public Iterator<Integer> iterator() {
        return Arrays.asList(numbers).iterator();
    }
}
