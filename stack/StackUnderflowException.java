package anaslib.stack;

public class StackUnderflowException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public StackUnderflowException() {
        super("Cannot access element from an empty stack");
    }

    public StackUnderflowException(String detail) {
        super(detail);
    }
}
