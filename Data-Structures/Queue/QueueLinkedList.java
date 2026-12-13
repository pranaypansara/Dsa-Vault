class QueueLinkedList {

    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node start = null;
    private Node end = null;
    private int size = 0;

    public void push(int x) {

        Node temp = new Node(x);

        if (start == null) {
            start = temp;
            end = temp;
        } else {
            end.next = temp;
            end = temp;
        }

        size++;
    }

    public int pop() {

        if (start == null) {
            throw new IllegalStateException("Queue is empty");
        }

        int element = start.data;

        Node temp = start;
        start = start.next;

        temp.next = null;

        if (start == null) {
            end = null;
        }

        size--;

        return element;
    }

    public int top() {

        if (start == null) {
            throw new IllegalStateException("Queue is empty");
        }

        return start.data;
    }

    public int size() {
        return size;
    }
}
