import org.junit.jupiter.api.Test;

import java.util.List;

import static com.google.common.truth.Truth.assertThat;

public class ArrayDeque61BTest {
    private final List<Integer> answerList = List.of(41, 42, 43);

    private Deque61B<Integer> createEmptyDeque() {
        return new ArrayDeque61B<>();
    }

    private Deque61B<Integer> createTestDeque() {
        Deque61B<Integer> ad = createEmptyDeque();
        ad.addLast(41);
        ad.addLast(42);
        ad.addLast(43);
        return ad;
    }

    private void emptyTestDeque(Deque61B<Integer> ad) {
        assertThat(ad.size()).isEqualTo(3);
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
    }

    private Deque61B<Integer> createLargeTestDeque() {
        Deque61B<Integer> ad = createEmptyDeque();
        for (int i = 0; i < 8; ++i) {
            ad.addLast(i);
        }
        return ad;
    }

    @Test
    public void addFirstFromEmptyTest() {
        // Check addFirst on an empty deque.
        Deque61B<Integer> ad = createEmptyDeque();
        ad.addFirst(43);
        ad.addFirst(42);
        ad.addFirst(41);
        assertThat(ad.toList()).isEqualTo(answerList);
    }

    @Test
    public void addLastFromEmptyTest() {
        // Check addFirst on an empty deque.
        Deque61B<Integer> ad = createEmptyDeque();
        ad.addLast(41);
        ad.addLast(42);
        ad.addLast(43);
        assertThat(ad.toList()).isEqualTo(answerList);
    }

    @Test
    public void addFirstNonEmptyTest() {
        // Check addFirst on a non-empty deque.
        Deque61B<Integer> ad = createTestDeque();
        ad.addFirst(40);
        assertThat(ad.toList()).containsExactly(40, 41, 42, 43).inOrder();
    }

    @Test
    public void addLastNonEmptyTest() {
        // Check addLast on a non-empty deque.
        Deque61B<Integer> ad = createTestDeque();
        ad.addLast(44);
        assertThat(ad.toList()).containsExactly(41, 42, 43, 44).inOrder();
    }

    @Test
    public void addFirstTriggerResizeTest() {
        // Check that addFirst works when called on a full underlying array
        Deque61B<Integer> ad = createLargeTestDeque();
        ad.addFirst(-1);
        assertThat(ad.toList()).containsExactly(-1, 0, 1, 2, 3, 4, 5, 6, 7).inOrder();
    }

    @Test
    public void addLastTriggerResizeTest() {
        // Check that addLast works when called on a full underlying array
        Deque61B<Integer> ad = createLargeTestDeque();
        ad.addLast(8);
        assertThat(ad.toList()).containsExactly(0, 1, 2, 3, 4, 5, 6, 7, 8).inOrder();
    }

    @Test
    public void addFirstAfterRemoveToEmptyTest() {
        // Add elements to a deque and remove them all, then check that addFirst still works.
        Deque61B<Integer> ad = createTestDeque();
        emptyTestDeque(ad);
        ad.addFirst(42);
        assertThat(ad.toList()).containsExactly(42).inOrder();
    }

    @Test
    public void addLastAfterRemoveToEmptyTest() {
        // Add elements to a deque and remove them all, then check that addLast still works.
        Deque61B<Integer> ad = createTestDeque();
        emptyTestDeque(ad);
        ad.addLast(42);
        assertThat(ad.toList()).containsExactly(42).inOrder();
    }

    @Test
    public void removeFirstBasicTest() {
        // Basic check that removeFirst works.
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.removeFirst()).isEqualTo(41);
        assertThat(ad.toList()).containsExactly(42, 43).inOrder();
    }

    @Test
    public void removeLastBasicTest() {
        // Basic check that removeFirst works.
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.removeLast()).isEqualTo(43);
        assertThat(ad.toList()).containsExactly(41, 42).inOrder();
    }

    @Test
    public void removeFirstFromEmptyTest() {
        // Check that removeFirst works on empty deque.
        Deque61B<Integer> ad = createEmptyDeque();
        assertThat(ad.removeFirst()).isNull();
    }

    @Test
    public void removeLastFromEmptyTest() {
        // Check that removeLast works on empty deque.
        Deque61B<Integer> ad = createEmptyDeque();
        assertThat(ad.removeLast()).isNull();
    }

    @Test
    public void removeFirstToEmptyTest() {
        // Add some elements to a deque and remove all of them except one.
        // Check that removeFirst works.
        Deque61B<Integer> ad = createTestDeque();
        ad.removeFirst();
        ad.removeFirst();
        assertThat(ad.toList()).containsExactly(43).inOrder();
        assertThat(ad.removeFirst()).isEqualTo(43);
        assertThat(ad.toList()).isEmpty();
    }

    @Test
    public void removeLastToEmptyTest() {
        // Add some elements to a deque and remove all of them except one.
        // Check that removeLast works.
        Deque61B<Integer> ad = createTestDeque();
        ad.removeFirst();
        ad.removeFirst();
        assertThat(ad.toList()).containsExactly(43).inOrder();
        assertThat(ad.removeLast()).isEqualTo(43);
        assertThat(ad.toList()).isEmpty();
    }

    @Test
    public void removeFirstToOneTest() {
        // Add some elements to a deque and remove all of them except two.
        // Check that removeFirst works.
        Deque61B<Integer> ad = createTestDeque();
        ad.removeFirst();
        assertThat(ad.toList()).containsExactly(42, 43).inOrder();
        assertThat(ad.removeFirst()).isEqualTo(42);
        assertThat(ad.toList()).containsExactly(43).inOrder();
    }

    @Test
    public void removeLastToOneTest() {
        // Add some elements to a deque and remove all of them except two.
        // Check that removeLast works.
        Deque61B<Integer> ad = createTestDeque();
        ad.removeFirst();
        assertThat(ad.toList()).containsExactly(42, 43).inOrder();
        assertThat(ad.removeLast()).isEqualTo(43);
        assertThat(ad.toList()).containsExactly(42).inOrder();
    }

    @Test
    public void removeFirstTriggerResizeTest() {
        // Called when usage factor is <= 25% and array size > 8.
        // Checks that the array resizes appropriately.

        Deque61B<Integer> ad = createEmptyDeque();
        for (int i = 0; i < 20; i++) {
            ad.addLast(i);
        }
        for (int i = 0; i < 17; i++) {
            assertThat(ad.removeFirst()).isEqualTo(i);
        }

        assertThat(ad.size()).isEqualTo(3);
        assertThat(ad.toList()).containsExactly(17, 18, 19).inOrder();
        assertThat(ad.getFirst()).isEqualTo(17);
        assertThat(ad.getLast()).isEqualTo(19);

        ad.addFirst(16);
        ad.addLast(20);
        assertThat(ad.toList())
                .containsExactly(16, 17, 18, 19, 20).inOrder();
    }

    @Test
    public void removeLastTriggerResizeTest() {
        // Called when usage factor is <= 25% and array size > 8.
        // Checks that the array resizes appropriately.

        Deque61B<Integer> ad = createEmptyDeque();
        for (int i = 0; i < 20; i++) {
            ad.addLast(i);
        }
        for (int i = 19; i > 2; i--) {
            assertThat(ad.removeLast()).isEqualTo(i);
        }

        assertThat(ad.size()).isEqualTo(3);
        assertThat(ad.toList()).containsExactly(0, 1, 2).inOrder();
        assertThat(ad.getFirst()).isEqualTo(0);
        assertThat(ad.getLast()).isEqualTo(2);
    }

    @Test
    public void getFirstEmptyTest() {
        // Check that getFirst works on an empty deque.
        Deque61B<Integer> ad = createEmptyDeque();
        assertThat(ad.getFirst()).isNull();
    }

    @Test
    public void getLastEmptyTest() {
        // Check that getLast works on an empty deque.
        Deque61B<Integer> ad = createEmptyDeque();
        assertThat(ad.getLast()).isNull();
    }

    @Test
    public void getFirstValidTest() {
        // Check that getFirst returns the first element on a non-empty deque.
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.getFirst()).isEqualTo(41);
    }

    @Test
    public void getLastValidTest() {
        // Check that getLast returns the last element on a non-empty deque.
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.getLast()).isEqualTo(43);
    }

    @Test
    public void getValidTest() {
        // Check that get works on a valid index.
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.get(0)).isEqualTo(41);
        assertThat(ad.get(1)).isEqualTo(42);
        assertThat(ad.get(2)).isEqualTo(43);
    }

    @Test
    public void getOOBEdgeTest() {
        // Check for get intended behavior on out-of-bounds index.
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.get(ad.size())).isNull();
        assertThat(ad.get(-1)).isNull();
        assertThat(ad.get(1024)).isNull();
    }

    @Test
    public void toListEmptyTest() {
        // toList still works with empty deque
        Deque61B<Integer> ad = createEmptyDeque();
        assertThat(ad.toList()).isEmpty();
    }

    @Test
    public void toListNonEmptyTest() {
        // toList works with non-empty deque
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.toList()).isEqualTo(answerList);
    }

    @Test
    public void toListDequeIntactTest() {
        // toList not change original deque
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.toList()).isEqualTo(answerList);
        assertThat(ad.get(0)).isEqualTo(41);
        assertThat(ad.get(1)).isEqualTo(42);
        assertThat(ad.get(2)).isEqualTo(43);
    }

    @Test
    public void addFirstAfterRemoveTest() {
        // Add elements to a deque and remove them all, then check that addFirst still works.
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.toList()).isEqualTo(answerList);
        emptyTestDeque(ad);
        assertThat(ad.toList()).isEmpty();
        ad.addFirst(42);
        assertThat(ad.toList()).containsExactly(42).inOrder();
    }

    @Test
    public void addLastAfterRemoveTest() {
        // Add elements to a deque and remove them all, then check that addLast still works.
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.toList()).isEqualTo(answerList);
        emptyTestDeque(ad);
        assertThat(ad.toList()).isEmpty();
        ad.addLast(42);
        assertThat(ad.toList()).containsExactly(42).inOrder();
    }

    @Test
    public void sizeBasicTest() {
        // Check that size works.
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.size()).isEqualTo(3);
    }

    @Test
    public void sizeAfterRemoveToEmptyTest() {
        // Add elements to a deque and remove them all, then check that size still works.
        Deque61B<Integer> ad = createTestDeque();
        emptyTestDeque(ad);
        assertThat(ad.size()).isEqualTo(0);
    }

    @Test
    public void sizeAfterRemoveFromEmptyTest() {
        // Remove from an empty deque, then check for size intended output.
        Deque61B<Integer> ad = createEmptyDeque();
        ad.removeFirst();
        assertThat(ad.size()).isEqualTo(0);
    }

    @Test
    public void isEmptyTrueTest() {
        // Check that isEmpty works on an empty deque.
        Deque61B<Integer> ad = createEmptyDeque();
        assertThat(ad.isEmpty()).isTrue();
    }

    @Test
    public void isEmptyFalseTest() {
        // Check that isEmpty works on a non-empty deque.
        Deque61B<Integer> ad = createTestDeque();
        assertThat(ad.isEmpty()).isFalse();
    }

    @Test
    public void resizeUpAndResizeDownTest() {
        // Trigger a resize up and then a resize down in the same test.
        Deque61B<Integer> ad = createLargeTestDeque();
        ad.addFirst(-1);
        assertThat(ad.toList()).containsExactly(-1, 0, 1, 2, 3, 4, 5, 6, 7).inOrder();
        ad.removeLast();
        assertThat(ad.toList()).containsExactly(-1, 0, 1, 2, 3, 4, 5, 6).inOrder();
    }
}
