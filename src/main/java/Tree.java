package recursionexample;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public interface Tree<E> extends Collection<E> {

    /** Return true if the element is in the tree */
    public boolean search(E e);

    /** Insert element e into the binary tree
     * Return true if the element is inserted successfully */
    public boolean insert(E e);

    /** Delete the specified element from the tree
     * Return true if the element is deleted successfully */
    public boolean delete(E e);

    /** Get the number of elements in the tree */
    public int getSize();

    /** Inorder traversal from the root */
    public default void inorder() {}

    /** Postorder traversal from the root */
    public default void postorder() {}

    /** Preorder traversal from the root */
    public default void preorder() {}

    @Override
    public default boolean isEmpty() {
        return getSize() == 0;
    }

    @Override
    public default boolean contains(Object e) {
        return search((E)e);
    }

    @Override
    public default boolean add(E e) {
        return insert(e);
    }

    @Override
    public default boolean remove(Object e) {
        return delete((E)e);
    }

    @Override
    public default int size() {
        return getSize();
    }

    // =============================
    // ★ Implementing the exercises
    // =============================

    @Override
    public default boolean containsAll(Collection<?> c) {
        for (Object element : c) {
            if (!contains(element)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public default boolean addAll(Collection<? extends E> c) {
        boolean changed = false;
        for (E element : c) {
            if (add(element)) {
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public default boolean removeAll(Collection<?> c) {
        boolean changed = false;
        for (Object element : c) {
            if (remove(element)) {
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public default boolean retainAll(Collection<?> c) {
        boolean changed = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            E element = it.next();
            if (!c.contains(element)) {
                remove(element);
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public default Object[] toArray() {
        Object[] array = new Object[size()];
        int index = 0;
        for (E element : this) {
            array[index++] = element;
        }
        return array;
    }

    @Override
    public default <T> T[] toArray(T[] array) {
        int s = size();
        if (array.length < s) {
            // Make a new array of the same type
            array = (T[]) java.lang.reflect.Array.newInstance(
                    array.getClass().getComponentType(), s);
        }

        int index = 0;
        for (E element : this) {
            array[index++] = (T) element;
        }

        if (array.length > s) {
            array[s] = null;
        }

        return array;
    }
}
