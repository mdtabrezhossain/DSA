class MyQueue {
    Stack<Integer> inputStack;
    Stack<Integer> outputStack;

    public MyQueue() {
        inputStack = new Stack<>();
        outputStack = new Stack<>();
    }

    void push(int x) {
        inputStack.push(x);
    }

    int pop() {
        if (!outputStack.isEmpty())
            return outputStack.pop();

        transfer(inputStack, outputStack);

        return outputStack.pop();
    }

    int peek() {
        if (!outputStack.isEmpty())
            return outputStack.peek();

        transfer(inputStack, outputStack);

        return outputStack.peek();
    }

    boolean empty() {
        return inputStack.isEmpty() && outputStack.isEmpty();
    }

    void transfer(Stack<Integer> from, Stack<Integer> to) {
        while (!from.isEmpty())
            to.push(from.pop());
    }
}