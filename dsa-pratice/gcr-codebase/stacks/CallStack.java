public class CallStack {
    private static class Frame {
        String functionName;
        Frame next;

        Frame(String functionName, Frame next) {
            this.functionName = functionName;
            this.next = next;
        }
    }

    private Frame top;

    public void push(String functionName) {
        top = new Frame(functionName, top);
    }

    public String pop() {
        if (isEmpty()) {
            throw new RuntimeException("No active call to return from");
        }

        String functionName = top.functionName;
        Frame oldTop = top;
        top = top.next;
        oldTop.next = null;
        return functionName;
    }

    public String peek() {
        if (isEmpty()) {
            throw new RuntimeException("No active call to inspect");
        }

        return top.functionName;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public static void main(String[] args) {
        CallStack callStack = new CallStack();

        callStack.push("main");
        callStack.push("parseConfig");
        callStack.push("validateBlock");

        System.out.println("Current frame: " + callStack.peek());
        System.out.println("Returning from: " + callStack.pop());
        System.out.println("Current frame: " + callStack.peek());
        System.out.println("Returning from: " + callStack.pop());
        System.out.println("Returning from: " + callStack.pop());
    }
}