class StackLinkedList {

    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top = null;
    private int size = 0;

    public void push(int x) {

        Node temp = new Node(x);

        temp.next = top;
        top = temp;

        size++;
    }

    public int pop() {

        if (top == null) {
            throw new IllegalStateException("Stack is empty");
        }

        int element = top.data;

        Node temp = top;
        top = top.next;

        temp.next = null;
        size--;

        return element;
    }

    public int top() {

        if (top == null) {
            throw new IllegalStateException("Stack is empty");
        }

        return top.data;
    }

    public int size() {
        return size;
    }
}
