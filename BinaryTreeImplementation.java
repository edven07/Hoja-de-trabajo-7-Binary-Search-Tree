public class BinaryTreeImplementation<K extends Comparable<K>, V> implements BinaryTree<K, V> {

    private Nodo<Association<K, V>> root;

    // INSERTAR
    @Override
    public void insert(K key, V value) {
        Association<K, V> assoc = new Association<>(key, value);
        root = insertRec(root, assoc);
    }

    private Nodo<Association<K, V>> insertRec(Nodo<Association<K, V>> nodo, Association<K, V> value) {
        if (nodo == null) {
            return new Nodo<>(value);
        }

        if (value.compareTo(nodo.data) < 0) {
            nodo.left = insertRec(nodo.left, value);
        } else {
            nodo.right = insertRec(nodo.right, value);
        }

        return nodo;
    }

    // BUSCAR
    @Override
    public V search(K key) {
        return searchRec(root, key);
    }

    private V searchRec(Nodo<Association<K, V>> nodo, K key) {
        if (nodo == null) return null;

        int cmp = key.compareTo(nodo.data.getKey());

        if (cmp == 0) return nodo.data.getValue();
        else if (cmp < 0) return searchRec(nodo.left, key);
        else return searchRec(nodo.right, key);
    }

    // IN ORDER
    @Override
    public void inOrder() {
        inOrderRec(root);
    }

    private void inOrderRec(Nodo<Association<K, V>> nodo) {
        if (nodo != null) {
            inOrderRec(nodo.left);
            System.out.println("(" + nodo.data.getKey() + ", " + nodo.data.getValue() + ")");
            inOrderRec(nodo.right);
        }
    }
}