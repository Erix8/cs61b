import org.junit.jupiter.api.Test;

import java.util.List;

import static com.google.common.truth.Truth.assertThat;

/** Performs some basic linked list tests. */
public class LinkedListDeque61BTest {

    private final List<Integer> answerList = List.of(41, 42, 43);
    
    private Deque61B<Integer> createEmptyDeque() {
        return new LinkedListDeque61B<>();
    }

    private Deque61B<Integer> createTestDeque() {
        Deque61B<Integer> lld = createEmptyDeque();
        lld.addLast(41);
        lld.addLast(42);
        lld.addLast(43);
        return lld;
    }

    private void emptyTestDeque(Deque61B<Integer> lld) {
        assertThat(lld.size()).isEqualTo(3);
        lld.removeLast();
        lld.removeLast();
        lld.removeLast();
    }

    @Test
    public void addFirstFromEmptyTest() {
        // Check addFirst on an empty deque.
        Deque61B<Integer> lld = createEmptyDeque();
        lld.addFirst(43);
        lld.addFirst(42);
        lld.addFirst(41);
        assertThat(lld.toList()).isEqualTo(answerList);
    }

    @Test
    public void addLastFromEmptyTest() {
        // Check addLast on an empty deque.
        Deque61B<Integer> lld = createEmptyDeque();
        lld.addLast(41);
        lld.addLast(42);
        lld.addLast(43);
        assertThat(lld.toList()).isEqualTo(answerList);
    }

    @Test
    public void addFirstNonEmptyTest() {
        // Check addFirst on a non-empty deque.
        Deque61B<Integer> lld = createTestDeque();
        lld.addFirst(40);
        assertThat(lld.toList()).containsExactly(40, 41, 42, 43).inOrder();
    }

    @Test
    public void addLastNonEmptyTest() {
        // Check addLast on a non-empty deque.
        Deque61B<Integer> lld = createTestDeque();
        lld.addLast(44);
        assertThat(lld.toList()).containsExactly(41, 42, 43, 44).inOrder();
    }

    @Test
    public void addFirstAfterRemoveEmptyTest() {
        // Add elements to a deque and remove them all, then check that addFirst still works.
        Deque61B<Integer> lld = createTestDeque();
        emptyTestDeque(lld);
        lld.addFirst(42);
        assertThat(lld.toList()).containsExactly(42).inOrder();
    }

    @Test
    public void addLastAfterRemoveEmptyTest() {
        // Add elements to a deque and remove them all, then check that addLast still works.
        Deque61B<Integer> lld = createTestDeque();
        emptyTestDeque(lld);
        lld.addLast(42);
        assertThat(lld.toList()).containsExactly(42).inOrder();
    }

    @Test
    public void removeFirstBasicTest() {
        // Basic check that removeFirst works.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.removeFirst()).isEqualTo(41);
        assertThat(lld.toList()).containsExactly(42, 43).inOrder();
    }

    @Test
    public void removeLastBasicTest() {
        // Basic check that removeFirst works.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.removeLast()).isEqualTo(43);
        assertThat(lld.toList()).containsExactly(41, 42).inOrder();
    }

    @Test
    public void removeFirstFromEmptyTest() {
        // Check that removeFirst works on empty deque.
        Deque61B<Integer> lld = createEmptyDeque();
        assertThat(lld.removeFirst()).isNull();
    }

    @Test
    public void removeLastFromEmptyTest() {
        // Check that removeLast works on empty deque.
        Deque61B<Integer> lld = createEmptyDeque();
        assertThat(lld.removeLast()).isNull();
    }

    @Test
    public void removeFirstToEmptyTest() {
        // Add some elements to a deque and remove all of them except one.
        // Check that removeFirst works.
        Deque61B<Integer> lld = createTestDeque();
        lld.removeFirst();
        lld.removeFirst();
        assertThat(lld.toList()).containsExactly(43).inOrder();
        assertThat(lld.removeFirst()).isEqualTo(43);
        assertThat(lld.toList()).isEmpty();
    }

    @Test
    public void removeLastToEmptyTest() {
        // Add some elements to a deque and remove all of them except one.
        // Check that removeLast works.
        Deque61B<Integer> lld = createTestDeque();
        lld.removeFirst();
        lld.removeFirst();
        assertThat(lld.toList()).containsExactly(43).inOrder();
        assertThat(lld.removeLast()).isEqualTo(43);
        assertThat(lld.toList()).isEmpty();
    }

    @Test
    public void removeFirstToOneTest() {
        // Add some elements to a deque and remove all of them except two.
        // Check that removeFirst works.
        Deque61B<Integer> lld = createTestDeque();
        lld.removeFirst();
        assertThat(lld.toList()).containsExactly(42, 43).inOrder();
        assertThat(lld.removeFirst()).isEqualTo(42);
        assertThat(lld.toList()).containsExactly(43).inOrder();
    }

    @Test
    public void removeLastToOneTest() {
        // Add some elements to a deque and remove all of them except two.
        // Check that removeLast works.
        Deque61B<Integer> lld = createTestDeque();
        lld.removeFirst();
        assertThat(lld.toList()).containsExactly(42, 43).inOrder();
        assertThat(lld.removeLast()).isEqualTo(43);
        assertThat(lld.toList()).containsExactly(42).inOrder();
    }

    @Test
    public void getFirstEmptyTest() {
        // Check that getFirst works on an empty deque.
        Deque61B<Integer> lld = createEmptyDeque();
        assertThat(lld.getFirst()).isNull();
    }

    @Test
    public void getLastEmptyTest() {
        // Check that getLast works on an empty deque.
        Deque61B<Integer> lld = createEmptyDeque();
        assertThat(lld.getLast()).isNull();
    }

    @Test
    public void getFirstValidTest() {
        // Check that getFirst returns the first element on a non-empty deque.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.getFirst()).isEqualTo(41);
    }

    @Test
    public void getLastValidTest() {
        // Check that getLast returns the last element on a non-empty deque.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.getLast()).isEqualTo(43);
    }

    @Test
    public void getValidTest() {
        // Check that get works on a valid index.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.get(0)).isEqualTo(41);
        assertThat(lld.get(1)).isEqualTo(42);
        assertThat(lld.get(2)).isEqualTo(43);
    }

    @Test
    public void getOOBEdgeTest() {
        // Check for get intended behavior on out-of-bounds index.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.get(lld.size())).isNull();
        assertThat(lld.get(-1)).isNull();
        assertThat(lld.get(1024)).isNull();
    }

    @Test
    public void getRecursiveValidTest() {
        // Check that getRecursive works on a valid index.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.getRecursive(1)).isEqualTo(42);
    }

    @Test
    public void getRecursiveOOBLargeTest() {
        // Check for getRecursive intended behavior on a large, out of bounds index.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.getRecursive(1024)).isNull();
    }

    @Test
    public void getRecursiveOOBNegTest() {
        // Check for getRecursive intended behavior on a negative index.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.getRecursive(-1)).isNull();
    }

    @Test
    public void toListEmptyTest() {
        // toList still works with empty deque
        Deque61B<Integer> lld = createEmptyDeque();
        assertThat(lld.toList()).isEmpty();
    }

    @Test
    public void toListNonEmptyTest() {
        // toList works with non-empty deque
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.toList()).isEqualTo(answerList);
    }

    @Test
    public void toListDequeIntactTest() {
        // toList not change original deque
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.toList()).isEqualTo(answerList);
        assertThat(lld.get(0)).isEqualTo(41);
        assertThat(lld.get(1)).isEqualTo(42);
        assertThat(lld.get(2)).isEqualTo(43);
    }

    @Test
    public void addFirstAfterRemoveTest() {
        // Add elements to a deque and remove them all, then check that addFirst still works.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.toList()).isEqualTo(answerList);
        emptyTestDeque(lld);
        assertThat(lld.toList()).isEmpty();
        lld.addFirst(42);
        assertThat(lld.toList()).containsExactly(42).inOrder();
    }

    @Test
    public void addLastAfterRemoveTest() {
        // Add elements to a deque and remove them all, then check that addLast still works.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.toList()).isEqualTo(answerList);
        emptyTestDeque(lld);
        assertThat(lld.toList()).isEmpty();
        lld.addLast(42);
        assertThat(lld.toList()).containsExactly(42).inOrder();
    }

    @Test
    public void sizeBasicTest() {
        // Check that size works.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.size()).isEqualTo(3);
    }

    @Test
    public void sizeAfterRemoveToEmptyTest() {
        // Add elements to a deque and remove them all, then check that size still works.
        Deque61B<Integer> lld = createTestDeque();
        emptyTestDeque(lld);
        assertThat(lld.size()).isEqualTo(0);
    }

    @Test
    public void sizeAfterRemoveFromEmptyTest() {
        // Remove from an empty deque, then check for size intended output.
        Deque61B<Integer> lld = createEmptyDeque();
        lld.removeFirst();
        assertThat(lld.size()).isEqualTo(0);
    }

    @Test
    public void isEmptyTrueTest() {
        // Check that isEmpty works on an empty deque.
        Deque61B<Integer> lld = createEmptyDeque();
        assertThat(lld.isEmpty()).isTrue();
    }

    @Test
    public void isEmptyFalseTest() {
        // Check that isEmpty works on a non-empty deque.
        Deque61B<Integer> lld = createTestDeque();
        assertThat(lld.isEmpty()).isFalse();
    }
}
