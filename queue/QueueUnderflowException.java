package anaslib.queue;

public class QueueUnderflowException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public QueueUnderflowException() {
        super("Cannot access element from an empty queue");
    }

    public QueueUnderflowException(String detail) {
        super(detail);
    }
}
