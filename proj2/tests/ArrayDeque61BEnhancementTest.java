import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArrayDeque61BEnhancementTest {
    private Deque61B<Integer> dequeOf(Integer... values) {
        Deque61B<Integer> ad = new ArrayDeque61B<>();
        for (Integer value : values) {
            ad.addLast(value);
        }
        return ad;
    }

    private Deque61B<Integer> dequeWithRange(int count) {
        Deque61B<Integer> ad = dequeOf();
        for (int i = 0; i < count; i++) {
            ad.addLast(i);
        }
        return ad;
    }

    private Deque61B<Integer> dequeWithWrappedRange() {
        Deque61B<Integer> ad = dequeWithRange(8);
        for (int i = 0; i < 4; i++) {
            ad.removeFirst();
        }
        for (int i = 8; i < 12; i++) {
            ad.addLast(i);
        }
        // Logical contents are [4, ..., 11], spanning the end of the array.
        return ad;
    }

    private Deque61B<Integer> dequeAfterShrink() {
        Deque61B<Integer> ad = dequeWithRange(20);
        for (int i = 0; i < 17; i++) {
            ad.removeFirst();
        }
        return ad;
    }

    @Test
    public void iteratorEmptyTest() {
        Iterator<Integer> iter = dequeOf().iterator();
        assertThat(iter.hasNext()).isFalse();
        assertThrows(NoSuchElementException.class, iter::next);
        assertThat(iter.hasNext()).isFalse();
    }

    @Test
    public void iteratorOrderTest() {
        Iterator<Integer> iter = dequeOf(0, 1, 2).iterator();
        for (int i = 0; i < 3; i++) {
            assertThat(iter.hasNext()).isTrue();
            assertThat(iter.next()).isEqualTo(i);
        }
        assertThat(iter.hasNext()).isFalse();
    }

    @Test
    public void iteratorExhaustedTest() {
        Iterator<Integer> iter = dequeOf(0).iterator();
        assertThat(iter.next()).isEqualTo(0);
        assertThat(iter.hasNext()).isFalse();
        assertThrows(NoSuchElementException.class, iter::next);
        assertThrows(NoSuchElementException.class, iter::next);
    }

    @Test
    public void iteratorRepeatedHasNextTest() {
        Iterator<Integer> iter = dequeOf(0, 1).iterator();
        assertThat(iter.hasNext()).isTrue();
        assertThat(iter.hasNext()).isTrue();
        assertThat(iter.next()).isEqualTo(0);
        assertThat(iter.hasNext()).isTrue();
        assertThat(iter.hasNext()).isTrue();
        assertThat(iter.next()).isEqualTo(1);
        assertThat(iter.hasNext()).isFalse();
    }

    @Test
    public void iteratorIndependentTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        Iterator<Integer> left = ad.iterator();
        Iterator<Integer> right = ad.iterator();
        assertThat(left.next()).isEqualTo(0);
        assertThat(left.next()).isEqualTo(1);
        assertThat(right.next()).isEqualTo(0);
        assertThat(left.next()).isEqualTo(2);
        assertThat(left.hasNext()).isFalse();
        assertThat(right.next()).isEqualTo(1);
        assertThat(right.next()).isEqualTo(2);
        assertThat(right.hasNext()).isFalse();
    }

    @Test
    public void iteratorWrappedArrayTest() {
        Deque61B<Integer> ad = dequeWithWrappedRange();
        assertThat(ad).containsExactly(4, 5, 6, 7, 8, 9, 10, 11).inOrder();
    }

    @Test
    public void iteratorAfterGrowthTest() {
        Deque61B<Integer> ad = dequeWithWrappedRange();
        ad.addLast(12);
        ad.addFirst(3);
        assertThat(ad).containsExactly(3, 4, 5, 6, 7, 8, 9, 10, 11, 12).inOrder();
    }

    @Test
    public void iteratorAfterShrinkTest() {
        Deque61B<Integer> ad = dequeAfterShrink();
        assertThat(ad).containsExactly(17, 18, 19).inOrder();
    }

    @Test
    public void iteratorLeavesDequeIntactTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad).containsExactly(0, 1, 2).inOrder();
        assertThat(ad).containsExactly(0, 1, 2).inOrder();
        assertThat(ad.size()).isEqualTo(3);
        assertThat(ad.removeFirst()).isEqualTo(0);
        assertThat(ad.removeLast()).isEqualTo(2);
    }

    @Test
    public void equalsSameContentsTest() {
        Deque61B<Integer> left = dequeOf(0, 1, 2);
        Deque61B<Integer> right = dequeOf(0, 1, 2);
        assertThat(left.equals(right)).isTrue();
        assertThat(right.equals(left)).isTrue();
    }

    @Test
    public void equalsDistinctObjectsWithEqualValuesTest() {
        Deque61B<String> left = new ArrayDeque61B<>();
        Deque61B<String> right = new ArrayDeque61B<>();
        // Distinct references deliberately catch accidental use of ==.
        left.addLast(new String("hello"));
        right.addLast(new String("hello"));
        assertThat(left.getFirst() == right.getFirst()).isFalse();
        assertThat(left.equals(right)).isTrue();
        assertThat(right.equals(left)).isTrue();
    }

    @Test
    public void equalsDifferentContentsTest() {
        Deque61B<Integer> left = dequeOf(0, 1, 2);
        Deque61B<Integer> right = dequeOf(0, 9, 2);
        assertThat(left.equals(right)).isFalse();
        assertThat(right.equals(left)).isFalse();
    }

    @Test
    public void equalsDifferentOrderTest() {
        Deque61B<Integer> left = dequeOf(0, 1, 2);
        Deque61B<Integer> right = dequeOf(2, 1, 0);
        assertThat(left.equals(right)).isFalse();
        assertThat(right.equals(left)).isFalse();
    }

    @Test
    public void equalsDifferentSizesTest() {
        Deque61B<Integer> left = dequeOf(0, 1);
        Deque61B<Integer> right = dequeOf(0, 1, 2);
        assertThat(left.equals(right)).isFalse();
        assertThat(right.equals(left)).isFalse();
    }

    @Test
    public void equalsSelfTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.equals(ad)).isTrue();
    }

    @Test
    public void equalsEmptyTest() {
        Deque61B<Integer> left = dequeOf();
        Deque61B<Integer> right = dequeOf();
        assertThat(left.equals(right)).isTrue();
        assertThat(right.equals(left)).isTrue();
        assertThat(left.equals(dequeOf(0))).isFalse();
        assertThat(dequeOf(0).equals(left)).isFalse();
    }

    @Test
    public void equalsNullTest() {
        assertThat(dequeOf(0, 1, 2).equals(null)).isFalse();
    }

    @Test
    public void equalsOtherTypeTest() {
        assertThat(dequeOf(0, 1, 2).equals("[0, 1, 2]")).isFalse();
    }

    @Test
    public void equalsDifferentLayoutsTest() {
        Deque61B<Integer> left = dequeWithWrappedRange();
        Deque61B<Integer> right = dequeOf(4, 5, 6, 7, 8, 9, 10, 11);
        assertThat(left.equals(right)).isTrue();
        assertThat(right.equals(left)).isTrue();
    }

    @Test
    public void equalsAfterShrinkTest() {
        Deque61B<Integer> left = dequeAfterShrink();
        Deque61B<Integer> right = dequeOf(17, 18, 19);
        assertThat(left.equals(right)).isTrue();
        assertThat(right.equals(left)).isTrue();
    }

    @Test
    public void toStringEmptyTest() {
        assertThat(dequeOf().toString()).isEqualTo("[]");
    }

    @Test
    public void toStringSingleElementTest() {
        assertThat(dequeOf(0).toString()).isEqualTo("[0]");
    }

    @Test
    public void toStringMultipleElementsTest() {
        assertThat(dequeOf(0, 1, 2).toString()).isEqualTo("[0, 1, 2]");
    }

    @Test
    public void toStringStringsTest() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("front");
        ad.addLast("middle");
        ad.addLast("back");
        assertThat(ad.toString()).isEqualTo("[front, middle, back]");
    }

    @Test
    public void toStringWrappedArrayTest() {
        assertThat(dequeWithWrappedRange().toString()).isEqualTo("[4, 5, 6, 7, 8, 9, 10, 11]");
    }

    @Test
    public void toStringAfterGrowthTest() {
        Deque61B<Integer> ad = dequeWithWrappedRange();
        ad.addLast(12);
        ad.addFirst(3);
        assertThat(ad.toString()).isEqualTo("[3, 4, 5, 6, 7, 8, 9, 10, 11, 12]");
    }

    @Test
    public void toStringAfterShrinkTest() {
        assertThat(dequeAfterShrink().toString()).isEqualTo("[17, 18, 19]");
    }

    @Test
    public void toStringLeavesDequeIntactTest() {
        Deque61B<Integer> ad = dequeOf(0, 1, 2);
        assertThat(ad.toString()).isEqualTo("[0, 1, 2]");
        assertThat(ad.toString()).isEqualTo("[0, 1, 2]");
        assertThat(ad.size()).isEqualTo(3);
        assertThat(ad.removeFirst()).isEqualTo(0);
        assertThat(ad.removeLast()).isEqualTo(2);
    }
}
