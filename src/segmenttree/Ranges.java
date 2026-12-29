package segmenttree;

/** Input check shared by both kinds of segment tree. */
final class Ranges {
    private Ranges() {
    }

    static void check(int left, int right, int size) {
        if (left < 0 || right >= size || left > right) {
            throw new IndexOutOfBoundsException("Bad range [" + left + ", " + right + "] for size " + size);
        }
    }
}
