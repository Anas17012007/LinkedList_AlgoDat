package anaslib.stack;

import anaslib.linkedlist.DoublyLinkedList;

public class AnasStack<T> {

    private final DoublyLinkedList<T> storage;

    public AnasStack() {
        this.storage = new DoublyLinkedList<>();
    }

    public void push(T item) {
        storage.append(item);
    }

    public T pop() {
        if (isEmpty()) {
            throw new StackUnderflowException("pop() failed: stack is empty");
        }
        return storage.removeLast();
    }

    public T peek() {
        if (isEmpty()) {
            throw new StackUnderflowException("peek() failed: stack is empty");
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
        StringBuilder sb = new StringBuilder("TOP [");
        for (int i = items.length - 1; i >= 0; i--) {
            sb.append(items[i]);
            if (i > 0) {
                sb.append(" | ");
            }
        }
        return sb.append("] BOTTOM").toString();
    }

    public static String infixToPostfix(String expression) {
        if (expression == null) {
            throw new IllegalArgumentException("Expression cannot be null");
        }
        AnasStack<Character> operators = new AnasStack<>();
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (ch == ' ') {
                continue;
            }
            if (isOperand(ch)) {
                out.append(ch);
            } else if (ch == '(') {
                operators.push(ch);
            } else if (ch == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    out.append(operators.pop());
                }
                if (operators.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                operators.pop();
            } else if (isOperator(ch)) {
                while (!operators.isEmpty() && operators.peek() != '('
                        && (rank(operators.peek()) > rank(ch)
                        || (rank(operators.peek()) == rank(ch) && ch != '^'))) {
                    out.append(operators.pop());
                }
                operators.push(ch);
            } else {
                throw new IllegalArgumentException("Unsupported token: " + ch);
            }
        }

        while (!operators.isEmpty()) {
            char op = operators.pop();
            if (op == '(') {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            out.append(op);
        }
        return out.toString();
    }

    public static double evaluatePostfix(String postfix) {
        if (postfix == null) {
            throw new IllegalArgumentException("Postfix expression cannot be null");
        }
        AnasStack<Double> values = new AnasStack<>();
        for (int i = 0; i < postfix.length(); i++) {
            char ch = postfix.charAt(i);
            if (ch == ' ') {
                continue;
            }
            if (ch >= '0' && ch <= '9') {
                values.push((double) (ch - '0'));
            } else if (isOperator(ch)) {
                if (values.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression");
                }
                double right = values.pop();
                double left = values.pop();
                values.push(applyOp(left, right, ch));
            } else {
                throw new IllegalArgumentException("Numeric evaluation supports digits 0-9 only: " + ch);
            }
        }
        if (values.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression");
        }
        return values.pop();
    }

    private static int rank(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return -1;
        }
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    private static boolean isOperand(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
    }

    private static double applyOp(double a, double b, char op) {
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b == 0.0) {
                    throw new ArithmeticException("Division by zero");
                }
                return a / b;
            case '^':
                return Math.pow(a, b);
            default:
                throw new IllegalArgumentException("Unknown operator: " + op);
        }
    }
}
