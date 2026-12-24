package anaslib.linkedlist;

public class DoublyLinkedList<T> {

    private static class Node<T> {
        private T item;
        private Node<T> prev;
        private Node<T> next;

        private Node(T item, Node<T> prev, Node<T> next) {
            this.item = item;
            this.prev = prev;
            this.next = next;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int count;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.count = 0;
    }

    public void append(T item) {
        Node<T> node = new Node<>(item, tail, null);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        count++;
    }

    public void prepend(T item) {
        Node<T> node = new Node<>(item, null, head);
        if (head == null) {
            tail = node;
        } else {
            head.prev = node;
        }
        head = node;
        count++;
    }

    public void insertAt(int index, T item) {
        if (index < 0 || index > count) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        if (index == 0) {
            prepend(item);
            return;
        }
        if (index == count) {
            append(item);
            return;
        }
        Node<T> target = locate(index);
        Node<T> node = new Node<>(item, target.prev, target);
        target.prev.next = node;
        target.prev = node;
        count++;
    }

    public T get(int index) {
        return locate(index).item;
    }

    public void set(int index, T item) {
        locate(index).item = item;
    }

    public T first() {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        return head.item;
    }

    public T last() {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        return tail.item;
    }

    public T removeFirst() {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        T value = head.item;
        head = head.next;
        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }
        count--;
        return value;
    }

    public T removeLast() {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        T value = tail.item;
        tail = tail.prev;
        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }
        count--;
        return value;
    }

    public T removeAt(int index) {
        Node<T> target = locate(index);
        return unlink(target);
    }

    public boolean removeValue(T item) {
        for (Node<T> cur = head; cur != null; cur = cur.next) {
            if (sameItem(cur.item, item)) {
                unlink(cur);
                return true;
            }
        }
        return false;
    }

    public void reverse() {
        Node<T> cur = head;
        Node<T> swap;
        while (cur != null) {
            swap = cur.prev;
            cur.prev = cur.next;
            cur.next = swap;
            cur = cur.prev;
        }
        swap = head;
        head = tail;
        tail = swap;
    }

    public boolean contains(T item) {
        return indexOf(item) >= 0;
    }

    public int indexOf(T item) {
        int idx = 0;
        for (Node<T> cur = head; cur != null; cur = cur.next) {
            if (sameItem(cur.item, item)) {
                return idx;
            }
            idx++;
        }
        return -1;
    }

    public DoublyLinkedList<T> copy() {
        DoublyLinkedList<T> clone = new DoublyLinkedList<>();
        for (Node<T> cur = head; cur != null; cur = cur.next) {
            clone.append(cur.item);
        }
        return clone;
    }

    public Object[] toArray() {
        Object[] result = new Object[count];
        int i = 0;
        for (Node<T> cur = head; cur != null; cur = cur.next) {
            result[i++] = cur.item;
        }
        return result;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public void clear() {
        head = null;
        tail = null;
        count = 0;
    }

    public String toReverseString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<T> cur = tail; cur != null; cur = cur.prev) {
            sb.append(cur.item);
            if (cur.prev != null) {
                sb.append(" <-> ");
            }
        }
        return sb.append("]").toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<T> cur = head; cur != null; cur = cur.next) {
            sb.append(cur.item);
            if (cur.next != null) {
                sb.append(" <-> ");
            }
        }
        return sb.append("]").toString();
    }

    private Node<T> locate(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        if (index < (count >> 1)) {
            Node<T> cur = head;
            for (int i = 0; i < index; i++) {
                cur = cur.next;
            }
            return cur;
        } else {
            Node<T> cur = tail;
            for (int i = count - 1; i > index; i--) {
                cur = cur.prev;
            }
            return cur;
        }
    }

    private T unlink(Node<T> node) {
        T value = node.item;
        if (node.prev == null) {
            head = node.next;
        } else {
            node.prev.next = node.next;
        }
        if (node.next == null) {
            tail = node.prev;
        } else {
            node.next.prev = node.prev;
        }
        count--;
        return value;
    }

    private boolean sameItem(T a, T b) {
        return a == null ? b == null : a.equals(b);
    }
}
