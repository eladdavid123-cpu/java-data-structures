import java.util.*;
import searchtree.BinarySearchTree;
import segmenttree.*;
import spellbook.*;

/** Runs without any library: random checks against the standard Java collections, plus the edge cases. */
public class AllTests {
    private static int checks = 0;

    private static void check(boolean ok, String what) {
        checks++;
        if (!ok) throw new AssertionError(what);
    }

    public static void main(String[] args) {
        Random random = new Random(1);
        avlTree(random);
        hashTables();
        genericMap(random);
        segmentTrees(random);
        segmentTreeEdgeCases();
        numberAnalyzerOrder();
        System.out.println("All " + checks + " checks passed");
    }

    private static void avlTree(Random random) {
        for (int round = 0; round < 100; round++) {
            // power levels repeat on purpose, names are unique
            List<Spell> spells = new ArrayList<>();
            for (int i = 0; i < 200; i++) spells.add(new Spell("spell" + i, "fire", random.nextInt(60), "words"));
            AVLTree tree = new AVLTree(spells.get(0));
            for (Spell s : spells.subList(1, 200)) tree.insert(s);
            check(tree.getSize() == 200, "size");
            check(tree.getTreeHeight() <= 11, "an AVL tree with 200 nodes is at most 11 levels high");
            for (Spell s : spells) check(tree.search(s.getName(), s.getPowerLevel()) == s, "search");
            check(tree.search("no such spell", 5) == null, "a wrong name is not found");
            spells.sort(Comparator.comparingInt(Spell::getPowerLevel).reversed());
            List<Spell> top = tree.getTopK(10);
            for (int i = 0; i < 10; i++) check(top.get(i).getPowerLevel() == spells.get(i).getPowerLevel(), "top k");
        }
    }

    private static void hashTables() {
        DoubleHashTable table = new DoubleHashTable(7);
        for (int i = 0; i < 7; i++) check(table.put(new SpellSimple("name" + i, "words" + i)), "put");
        check(!table.put(new SpellSimple("extra", "words")), "a full table refuses new spells");
        for (int i = 0; i < 7; i++) check(("words" + i).equals(table.getCastWords("name" + i)), "get");
        check(table.getCastWords("missing") == null, "missing name");

        HashAVLSpellTable byCategory = new HashAVLSpellTable(3);
        for (int i = 0; i < 50; i++) byCategory.addSpell(new Spell("spell" + i, "category" + i % 5, i, "words"));
        check(byCategory.getNumberSpells() == 50, "total");
        check(byCategory.getNumberSpells("category" + 2) == 10, "one category");
        check(byCategory.searchSpell("category" + 3, "spell13", 13) != null, "search in a category");
        check(byCategory.getTopK("category" + 4, 1).get(0).getPowerLevel() == 49, "top of a category");
        check(byCategory.getTopK("missing", 3).isEmpty(), "missing category");
    }

    private static void genericMap(Random random) {
        searchtree.Map<Integer, Integer> ours = new searchtree.Map<>();
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        check(!tree.iterator().hasNext(), "an empty tree has nothing to iterate");
        TreeMap<Integer, Integer> expected = new TreeMap<>();
        for (int i = 0; i < 20000; i++) {
            int key = random.nextInt(5000);
            check(ours.add(key, i) == (expected.putIfAbsent(key, i) == null), "add");
            tree.add(key);
        }
        for (int key = 0; key < 5000; key++) check(Objects.equals(ours.get(key), expected.get(key)), "get");
        Iterator<Integer> sorted = expected.keySet().iterator();
        for (int key : tree) check(key == sorted.next(), "iteration is in sorted order");
        check(!sorted.hasNext(), "iteration covers everything");
    }

    /** Compares both kinds of trees with a plain loop over the range, while the numbers keep changing. */
    private static void segmentTrees(Random random) {
        for (int round = 0; round < 300; round++) {
            Integer[] numbers = new Integer[1 + random.nextInt(40)];
            for (int i = 0; i < numbers.length; i++) numbers[i] = random.nextInt(200) - 100;
            NumberAnalyzer[] analyzers = {new NumberAnalyzerByArrays(numbers), new NumberAnalyzerByTrees(numbers)};
            for (int step = 0; step < 50; step++) {
                int index = random.nextInt(numbers.length);
                int value = random.nextInt(200) - 100;
                numbers[index] = value;
                int left = random.nextInt(numbers.length);
                int right = left + random.nextInt(numbers.length - left);
                List<Integer> range = Arrays.asList(numbers).subList(left, right + 1);
                int sum = 0;
                for (int n : range) sum += n;
                for (NumberAnalyzer analyzer : analyzers) {
                    analyzer.update(index, value);
                    check(analyzer.getMax(left, right).equals(Collections.max(range)), "range maximum");
                    check(analyzer.getMin(left, right).equals(Collections.min(range)), "range minimum");
                    check(analyzer.getSum(left, right) == sum, "range sum");
                }
            }
        }
    }

    private static void segmentTreeEdgeCases() {
        // the exact text format, with "-" for unused cells
        SegmentTree nodes = new MaximumSegmentTreeByTree(new int[]{60, 80, 5, 15, 6});
        check(nodes.toString().equals(" [ 80 80 80 60 80 5 15 15 6 ] "), "node tree as text");
        SegmentTree array = new MaximumSegmentTreeByArray(new int[]{10, 15, 55, 15, 9, 12});
        check(array.toString().equals(" [ 55 55 15 15 55 15 12 10 15 - - 15 9 - - ] "), "array tree as text");
        check(nodes.size() == 5 && array.size() == 6, "size");
        check(new MaximumSegmentTreeByArray(new int[]{Integer.MIN_VALUE}).toString()
                .equals(" [ " + Integer.MIN_VALUE + " ] "), "the smallest int is a real value");
        for (SegmentTree tree : new SegmentTree[]{nodes, array}) {
            checkThrows(IndexOutOfBoundsException.class, () -> tree.queryRange(0, 9));
            checkThrows(IndexOutOfBoundsException.class, () -> tree.queryRange(3, 2));
            checkThrows(IndexOutOfBoundsException.class, () -> tree.update(-1, 0));
        }
        checkThrows(IllegalArgumentException.class, () -> new MinimumSegmentTreeByTree(new int[0]));
        checkThrows(IllegalArgumentException.class, () -> new MinimumSegmentTreeByArray(new int[0]));
    }

    private static void numberAnalyzerOrder() {
        Integer[] numbers = {4, 7, -3, 10, 1, -2};
        for (NumberAnalyzer analyzer : new NumberAnalyzer[]{
                new NumberAnalyzerByArrays(numbers), new NumberAnalyzerByTrees(numbers)}) {
            List<Integer> order = new ArrayList<>();
            for (int n : analyzer) order.add(n);
            check(order.equals(Arrays.asList(numbers)), "iteration follows the array");
            order.sort(analyzer);
            check(order.equals(Arrays.asList(-3, 1, 7, -2, 4, 10)), "odd numbers first, then even ones");
            analyzer.update(1, 8);
            Iterator<Integer> updated = analyzer.iterator();
            updated.next();
            check(updated.next() == 8, "iteration sees updates");
            check(analyzer.compare(5, 5) == 0 && analyzer.compare(2, 9) == 1 && analyzer.compare(9, 2) == -1, "compare");
        }
    }

    private static void checkThrows(Class<? extends Exception> expected, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException e) {
            check(expected.isInstance(e), "expected " + expected.getSimpleName() + " but got " + e);
            return;
        }
        check(false, "expected " + expected.getSimpleName());
    }
}
