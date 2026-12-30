
import java.util.Iterator;

public class Deque <Item> implements Iterable <Item> {
    private class Node {
        Item item;
        Node next;
        Node prev;

        Node(Item item) {
            this.item = item;
        }
    }
    private Node first;
    private Node last;
    private int size;

    public Deque() {
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public int size() {
        return size;
    }
    public void addFirst (Item item) {
        if (item == null) {
            throw new IllegalArgumentException();
        }
        Node oldFirst = first; 
        first = new Node(item);
        first.next = oldFirst;
        first.prev = null;
        if (oldFirst != null) {
            oldFirst.prev = first;
        }
        size++;
    }
    public void addLast(Item item) {
        if (item == null) {
            throw new IllegalArgumentException();
        }
        Node oldLast = last;
        last = new Node(item); 
        last.next = null;
        last.prev = oldLast;
        if (oldLast != null) {
            oldLast.next = last;
        }
        size++;
    }
    public Item removeFirst () {
        if (size == 0) {
            throw new java.util.NoSuchElementException();
        }
        Node oldFirst = first;
        Item item = oldFirst.item;

        first = oldFirst.next;

        if (first != null) {
            first.prev = null;
        } else {
            last = null;
        }
        size--;
        return item;
    } 
    public Item removeLast () {
         if (size == 0) {
            throw new java.util.NoSuchElementException();
        }
        Node oldLast = last;
        Item item = oldLast.item;

        last = oldLast.prev;

        if (last != null) {
            last.next = null;
        } else {
            first = null;
        }
        size--;
        return item;
    }
    public Iterator<Item> iterator() {
        return new Iterator<Item>() {
            private Node curr = first;

            public boolean hasNext() {
               return curr != null;
            }

            public Item next() {
                if (curr == null) {
                throw new java.util.NoSuchElementException();
            }

            Item item = curr.item;
            curr = curr.next;
            return item;
            }

            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }
public static void main(String[] args) {
    Deque<String> deque = new Deque<>();
}
}
