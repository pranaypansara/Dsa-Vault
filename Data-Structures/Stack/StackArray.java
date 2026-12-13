class StackArray {

    private int top = -1;
    private final int[] st = new int[10];

    public void push(int x) {
        if (top >= 9) {
            throw new IllegalStateException("Stack is full");
        }

        top = top + 1;
        st[top] = x;
    }

    public int top() {
        if (top == -1) {
            throw new IllegalStateException("Stack is empty");
        }

        return st[top];
    }

    public int pop() {
        if (top == -1) {
            throw new IllegalStateException("Stack is empty");
        }

        int element = st[top];
        top = top - 1;

        return element;
    }

    public int size() {
        return top + 1;
    }
}
