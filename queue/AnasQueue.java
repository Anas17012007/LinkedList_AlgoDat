package anaslib.queue;

import anaslib.linkedlist.DoublyLinkedList;

public class AnasQueue<T> {

    private final DoublyLinkedList<T> storage;

    public AnasQueue() {
        this.storage = new DoublyLinkedList<>();
    }

    public void enqueue(T item) {
        storage.append(item);
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new QueueUnderflowException("dequeue() failed: queue is empty");
        }
        return storage.removeFirst();
    }

    public T peekFront() {
        if (isEmpty()) {
            throw new QueueUnderflowException("peekFront() failed: queue is empty");
        }
        return storage.first();
    }

    public T peekRear() {
        if (isEmpty()) {
            throw new QueueUnderflowException("peekRear() failed: queue is empty");
        }
        return storage.last();
    }

    public boolean isEmpty() {
        return storage.isEmpty();
    }

    public int size() {
        return storage.size();
    }

    public void clear() {
        storage.clear();
    }

    @Override
    public String toString() {
        Object[] items = storage.toArray();
        StringBuilder sb = new StringBuilder("FRONT [");
        for (int i = 0; i < items.length; i++) {
            sb.append(items[i]);
            if (i < items.length - 1) {
                sb.append(" -> ");
            }
        }
        return sb.append("] REAR").toString();
    }
}
