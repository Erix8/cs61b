import org.jspecify.annotations.NonNull;

import java.util.Iterator;
import java.util.Set;

public class BSTMap<K extends Comparable<K>, V> implements Map61B<K, V> {
    private class BSTNode {
        /** Stores the key of the key-value pair of this node in the BST. */
        K key;
        /** Stores the value of the key-value pair of this node in the BST. */
        V val;
        /** Stores the left child of this node in the BST. */
        BSTNode left;
        /** Stores the right child of this node in the BST. */
        BSTNode right;

        BSTNode(K k, V v, BSTNode l, BSTNode r) {
            key = k;
            val = v;
            left = l;
            right = r;
        }

        BSTNode(K k, V v) {
            this(k, v, null, null);
        }
    }

    private BSTNode root;
    private int size;

    private BSTNode insert(BSTNode n, K key, V value) {
        if (n == null) {
            return new BSTNode(key, value);
        }
        int cmp = key.compareTo(n.key);
        if (cmp < 0) {
            n.left = insert(n.left, key, value);
        } else if (cmp > 0) {
            n.right = insert(n.right, key, value);
        } else {
            n.val = value;
        }
        return n;
    }

    private BSTNode search(BSTNode n, K key) {
        if (n == null) {
            return null;
        }
        if (key.compareTo(n.key) < 0) {
            return search(n.left, key);
        } else if (key.compareTo(n.key) > 0) {
            return search(n.right, key);
        }
        return n;
    }

    /**
     * Associates the specified value with the specified key in this map.
     * If the map already contains the specified key, replaces the key's mapping
     * with the value specified.
     *
     * @param key
     * @param value
     */
    @Override
    public void put(K key, V value) {
        BSTNode n = search(root, key);
        if (n != null) {
            n.val = value;
        } else {
            root = insert(root, key, value);
            size += 1;
        }
    }

    /**
     * Returns the value to which the specified key is mapped, or null if this
     * map contains no mapping for the key.
     *
     * @param key
     */
    @Override
    public V get(K key) {
        BSTNode n = search(root, key);
        return n != null ? n.val : null;
    }

    /**
     * Returns whether this map contains a mapping for the specified key.
     *
     * @param key
     */
    @Override
    public boolean containsKey(K key) {
        return search(root, key) != null;
    }

    /**
     * Returns the number of key-value mappings in this map.
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Removes every mapping from this map.
     */
    @Override
    public void clear() {
        size = 0;
        root = null;
    }

    /**
     * Returns a Set view of the keys contained in this map. Not required for Lab 7.
     * If you don't implement this, throw an UnsupportedOperationException.
     */
    @Override
    public Set<K> keySet() {
        throw new UnsupportedOperationException();
    }

    /**
     * Removes the mapping for the specified key from this map if present,
     * or null if there is no such mapping.
     * Not required for Lab 7. If you don't implement this, throw an
     * UnsupportedOperationException.
     *
     * @param key
     */
    @Override
    public V remove(K key) {
        throw new UnsupportedOperationException();
    }

    /**
     * Returns an iterator over elements of type {@code T}.
     *
     * @return an Iterator.
     */
    @Override
    public @NonNull Iterator<K> iterator() {
        throw new UnsupportedOperationException();
    }
}
