package segmenttree;

/** Number analyzer that uses node-based segment trees. */
public class NumberAnalyzerByTrees extends NumberAnalyzer {

    public NumberAnalyzerByTrees(Integer[] numbers) {
        super(numbers,
                new MaximumSegmentTreeByTree(toIntArray(numbers)),
                new MinimumSegmentTreeByTree(toIntArray(numbers)),
                new SummationSegmentTreeByTree(toIntArray(numbers)));
    }
}
