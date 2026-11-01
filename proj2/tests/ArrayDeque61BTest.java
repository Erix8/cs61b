import org.junit.jupiter.api.Test;

import static com.google.common.truth.Truth.assertThat;

public class ArrayDeque61BTest {
    // Create a fresh deque with the supplied elements in order.
    private Deque61B<Integer> dequeOf(Integer... values) {
        Deque61B<Integer> ad = new ArrayDeque61B<>();
        for (Integer value : values) {
            ad.addLast(value);
        }
        return ad;
    }

    // Create [0, count) without writing out a long list of values.
    private Deque61B<Integer> dequeWithRange(int count) {
        Deque61B<Integer> ad = new ArrayDeque61B<>();
        for (int i = 0; i < count; i++) {
            ad.addLast(i);
        }
        return ad;
    }

    private void removeLastNTimes(Deque61B<Integer> ad, int count) {
        for (int i = 0; i < count; i++) {
            ad.removeLast();
        }
    }

    private Deque61B<Integer> dequeWithWrappedRange() {
        Deque61B<Integer> ad = dequeWithRange(8);
        for (int i = 0; i < 4; i++) {
            ad.removeFirst();
        }
        for (int i = 8; i < 12; i++) {
            ad.addLast(i);
        }
        // Logical order: [4, ..., 11]. With capacity 8, the contents wrap around.
        return ad;
    }

    @Test
    public void addFirstFromEmptyTest() {
        Deque61B<Integer> ad = dequeOf();
        ad.addFirst(0);
        assertThat(ad.toList()).containsExactly(0);
    }

    @Test
    public void addLastFromEmptyTest() {
        Deque61B<Integer> ad = dequeOf();
        ad.addLast(0);
        assertThat(ad.toList()).containsExactly(0);
    }

    @Test
    public void addFirstNonEmptyTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        ad.addFirst(-1);
        assertThat(ad.toList()).containsExactly(-1, 0, 1, 2).inOrder();
    }

    @Test
    public void addLastNonEmptyTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        ad.addLast(3);
        assertThat(ad.toList()).containsExactly(0, 1, 2, 3).inOrder();
    }

    @Test
    public void addFirstTriggerResizeTest() {
        Deque61B<Integer> ad = dequeWithRange(8);
        // The initial capacity is 8; these additions cross the growth boundary.
        ad.addFirst(-1);
        ad.addFirst(-2);
        assertThat(ad.toList()).containsExactly(-2, -1, 0, 1, 2, 3, 4, 5, 6, 7).inOrder();
    }

    @Test
    public void addLastTriggerResizeTest() {
        Deque61B<Integer> ad = dequeWithRange(8);
        // The initial capacity is 8; these additions cross the growth boundary.
        ad.addLast(8);
        ad.addLast(9);
        assertThat(ad.toList()).containsExactly(0, 1, 2, 3, 4, 5, 6, 7, 8, 9).inOrder();
    }

    @Test
    public void addFirstTriggerResizeFromWrappedArrayTest() {
        Deque61B<Integer> ad = dequeWithWrappedRange();
        assertThat(ad.toList()).containsExactly(4, 5, 6, 7, 8, 9, 10, 11).inOrder();
        ad.addFirst(3);
        ad.addFirst(2);
        assertThat(ad.size()).isEqualTo(10);
        assertThat(ad.toList()).containsExactly(2, 3, 4, 5, 6, 7, 8, 9, 10, 11).inOrder();
        assertThat(ad.removeFirst()).isEqualTo(2);
        assertThat(ad.removeLast()).isEqualTo(11);
        assertThat(ad.toList()).containsExactly(3, 4, 5, 6, 7, 8, 9, 10).inOrder();
    }

    @Test
    public void addLastTriggerResizeFromWrappedArrayTest() {
        Deque61B<Integer> ad = dequeWithWrappedRange();
        assertThat(ad.toList()).containsExactly(4, 5, 6, 7, 8, 9, 10, 11).inOrder();
        ad.addLast(12);
        ad.addLast(13);
        assertThat(ad.size()).isEqualTo(10);
        assertThat(ad.toList()).containsExactly(4, 5, 6, 7, 8, 9, 10, 11, 12, 13).inOrder();
        assertThat(ad.removeFirst()).isEqualTo(4);
        assertThat(ad.removeLast()).isEqualTo(13);
        assertThat(ad.toList()).containsExactly(5, 6, 7, 8, 9, 10, 11, 12).inOrder();
    }

    @Test
    public void addFirstAfterRemoveToEmptyTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        removeLastNTimes(ad, 3);
        assertThat(ad.toList()).isEmpty();
        ad.addFirst(0);
        assertThat(ad.toList()).containsExactly(0);
    }

    @Test
    public void addLastAfterRemoveToEmptyTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        removeLastNTimes(ad, 3);
        assertThat(ad.toList()).isEmpty();
        ad.addLast(0);
        assertThat(ad.toList()).containsExactly(0);
    }

    @Test
    public void removeFirstBasicTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.removeFirst()).isEqualTo(0);
        assertThat(ad.toList()).containsExactly(1, 2).inOrder();
    }

    @Test
    public void removeLastBasicTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.removeLast()).isEqualTo(2);
        assertThat(ad.toList()).containsExactly(0, 1).inOrder();
    }

    @Test
    public void removeFirstFromEmptyTest() {
        Deque61B<Integer> ad = dequeOf();
        assertThat(ad.removeFirst()).isNull();
    }

    @Test
    public void removeLastFromEmptyTest() {
        Deque61B<Integer> ad = dequeOf();
        assertThat(ad.removeLast()).isNull();
    }

    @Test
    public void removeFirstToEmptyTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        ad.removeFirst();
        ad.removeFirst();
        assertThat(ad.toList()).containsExactly(2);
        assertThat(ad.removeFirst()).isEqualTo(2);
        assertThat(ad.toList()).isEmpty();
    }

    @Test
    public void removeLastToEmptyTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        ad.removeFirst();
        ad.removeFirst();
        assertThat(ad.toList()).containsExactly(2);
        assertThat(ad.removeLast()).isEqualTo(2);
        assertThat(ad.toList()).isEmpty();
    }

    @Test
    public void removeFirstToOneTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        ad.removeFirst();
        assertThat(ad.toList()).containsExactly(1, 2).inOrder();
        assertThat(ad.removeFirst()).isEqualTo(1);
        assertThat(ad.toList()).containsExactly(2);
    }

    @Test
    public void removeLastToOneTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        ad.removeFirst();
        assertThat(ad.toList()).containsExactly(1, 2).inOrder();
        assertThat(ad.removeLast()).isEqualTo(2);
        assertThat(ad.toList()).containsExactly(1);
    }

    @Test
    public void removeFirstTriggerResizeTest() {
        Deque61B<Integer> ad = dequeWithRange(20);
        // Cross the shrink thresholds by removing 17 elements.
        for (int i = 0; i < 17; i++) {
            assertThat(ad.removeFirst()).isEqualTo(i);
        }
        assertThat(ad.size()).isEqualTo(3);
        assertThat(ad.toList()).containsExactly(17, 18, 19).inOrder();
        assertThat(ad.getFirst()).isEqualTo(17);
        assertThat(ad.getLast()).isEqualTo(19);
    }

    @Test
    public void removeLastTriggerResizeTest() {
        Deque61B<Integer> ad = dequeWithRange(20);
        // Cross the shrink thresholds by removing 17 elements.
        for (int i = 19; i >= 3; i--) {
            assertThat(ad.removeLast()).isEqualTo(i);
        }
        assertThat(ad.size()).isEqualTo(3);
        assertThat(ad.toList()).containsExactly(0, 1, 2).inOrder();
        assertThat(ad.getFirst()).isEqualTo(0);
        assertThat(ad.getLast()).isEqualTo(2);
    }

    @Test
    public void getFirstEmptyTest() {
        Deque61B<Integer> ad = dequeOf();
        assertThat(ad.getFirst()).isNull();
    }

    @Test
    public void getLastEmptyTest() {
        Deque61B<Integer> ad = dequeOf();
        assertThat(ad.getLast()).isNull();
    }

    @Test
    public void getFirstValidTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.getFirst()).isEqualTo(0);
    }

    @Test
    public void getLastValidTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.getLast()).isEqualTo(2);
    }

    @Test
    public void getValidTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.get(0)).isEqualTo(0);
        assertThat(ad.get(1)).isEqualTo(1);
        assertThat(ad.get(2)).isEqualTo(2);
    }

    @Test
    public void getEmptyTest() {
        Deque61B<Integer> ad = dequeOf();
        assertThat(ad.get(0)).isNull();
    }

    @Test
    public void getOOBLargeTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.get(ad.size())).isNull();
        assertThat(ad.get(1024)).isNull();
    }

    @Test
    public void getOOBNegativeTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.get(-1)).isNull();
    }

    @Test
    public void toListEmptyTest() {
        Deque61B<Integer> ad = dequeOf();
        assertThat(ad.toList()).isEmpty();
    }

    @Test
    public void toListNonEmptyTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.toList()).containsExactly(0, 1, 2).inOrder();
    }

    @Test
    public void toListDequeIntactTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.toList()).containsExactly(0, 1, 2).inOrder();
        assertThat(ad.get(0)).isEqualTo(0);
        assertThat(ad.get(1)).isEqualTo(1);
        assertThat(ad.get(2)).isEqualTo(2);
    }

    @Test
    public void sizeBasicTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.size()).isEqualTo(3);
    }

    @Test
    public void sizeAfterRemoveToEmptyTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        removeLastNTimes(ad, 3);
        assertThat(ad.size()).isEqualTo(0);
    }

    @Test
    public void sizeAfterRemoveFromEmptyTest() {
        Deque61B<Integer> ad = dequeOf();
        ad.removeFirst();
        assertThat(ad.size()).isEqualTo(0);
    }

    @Test
    public void isEmptyTrueTest() {
        Deque61B<Integer> ad = dequeOf();
        assertThat(ad.isEmpty()).isTrue();
    }

    @Test
    public void isEmptyFalseTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.isEmpty()).isFalse();
    }

    @Test
    public void resizeUpAndResizeDownTest() {
        // With the current doubling strategy, 20 elements grow capacity to 32.
        Deque61B<Integer> ad = dequeWithRange(20);
        // Cross the shrink thresholds, leaving [0, 1, 2].
        for (int i = 19; i >= 3; i--) {
            assertThat(ad.removeLast()).isEqualTo(i);
        }
        assertThat(ad.toList()).containsExactly(0, 1, 2).inOrder();
        ad.addFirst(-1);
        ad.addLast(3);
        assertThat(ad.toList()).containsExactly(-1, 0, 1, 2, 3).inOrder();
    }
}
