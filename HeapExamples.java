import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class HeapExamples {
    static int kthLargest(int[] values, int k) {
        if (k < 1 || k > values.length) {
            throw new IllegalArgumentException("k must be between 1 and the input length");
        }
        PriorityQueue<Integer> largest = new PriorityQueue<>();
        for (int value : values) {
            if (largest.size() < k) {
                largest.add(value);
            } else if (value > largest.element()) {
                largest.remove();
                largest.add(value);
            }
        }
        return largest.element();
    }

    private static class Cursor {
        final int[] sequence;
        int index;

        Cursor(int[] sequence) {
            this.sequence = sequence;
        }

        int value() {
            return sequence[index];
        }
    }

    static List<Integer> mergeSorted(int[][] sequences) {
        PriorityQueue<Cursor> heads = new PriorityQueue<>(Comparator.comparingInt(Cursor::value));
        for (int[] sequence : sequences) {
            if (sequence.length > 0) heads.add(new Cursor(sequence));
        }
        List<Integer> result = new ArrayList<>();
        while (!heads.isEmpty()) {
            Cursor smallest = heads.remove();
            result.add(smallest.value());
            smallest.index++;
            if (smallest.index < smallest.sequence.length) heads.add(smallest);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(kthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2));
        System.out.println(mergeSorted(new int[][] {{1, 4}, {}, {1, 3, 8}, {2, 6}}));
    }
}
