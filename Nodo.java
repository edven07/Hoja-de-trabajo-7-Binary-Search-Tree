public class Nodo<E> {

    E data;
    Nodo<E> left;
    Nodo<E> right;

    public Nodo(E data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}