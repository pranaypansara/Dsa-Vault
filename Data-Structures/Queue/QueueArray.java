class QueueArray {

    private final int size = 10;
    private final int[] q = new int[size];

    private int start = -1;
    private int end = -1;
    private int currSize = 0;

    public void push(int x) {

        if (currSize == size) {
            throw new IllegalStateException("Queue is full");
        }

        if (currSize == 0) {
            start = 0;
            end = 0;
        } else {
            end = (end + 1) % size;
        }

        q[end] = x;
        currSize++;
    }

    public int pop() {

        if (currSize == 0) {
            throw new IllegalStateException("Queue is empty");
        }

        int element = q[start];

        if (currSize == 1) {
            start = -1;
            end = -1;
        } else {
            start = (start + 1) % size;
        }

        currSize--;

        return element;
    }

    public int top() {

        if (currSize == 0) {
            throw new IllegalStateException("Queue is empty");
        }

        return q[start];
    }

    public int size() {
        return currSize;
    }
}
