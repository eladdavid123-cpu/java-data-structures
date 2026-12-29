package segmenttree;

/** Number analyzer that uses array-based segment trees. */
public class NumberAnalyzerByArrays extends NumberAnalyzer {

    public NumberAnalyzerByArrays(Integer[] numbers) {
        super(numbers,
                new MaximumSegmentTreeByArray(toIntArray(numbers)),
                new MinimumSegmentTreeByArray(toIntArray(numbers)),
                new SummationSegmentTreeByArray(toIntArray(numbers)));
    }
}
