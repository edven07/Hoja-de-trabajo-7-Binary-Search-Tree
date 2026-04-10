public interface BinaryTree<K, V> {

    void insert(K key, V value);

    V search(K key);

    void inOrder();
}