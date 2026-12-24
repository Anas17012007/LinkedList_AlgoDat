import anaslib.stack.AnasStack;
import anaslib.stack.StackUnderflowException;

public class MainStack {
    public static void main(String[] args) {
        AnasStack<String> undoHistory = new AnasStack<>();
        undoHistory.push("Ketik Judul");
        undoHistory.push("Tambah Paragraf");
        undoHistory.push("Ubah Font");

        System.out.println("Riwayat undo : " + undoHistory);
        System.out.println("Aksi teratas : " + undoHistory.peek());
        System.out.println("Undo terakhir: " + undoHistory.pop());
        System.out.println("Sisa riwayat : " + undoHistory + " (size=" + undoHistory.size() + ")");

        undoHistory.clear();
        System.out.println("Kosong?      : " + undoHistory.isEmpty());

        try {
            undoHistory.pop();
        } catch (StackUnderflowException ex) {
            System.out.println("Underflow OK : " + ex.getMessage());
        }

        System.out.println("\n--- Konversi Infix -> Postfix ---");
        String[] symbolic = {
            "P+Q*R",
            "(P+Q)*R",
            "K^L^M",
            "(A+B)*(C-D)/E"
        };
        for (String expr : symbolic) {
            System.out.println(expr + "  ==>  " + AnasStack.infixToPostfix(expr));
        }

        System.out.println("\n--- Evaluasi Ekspresi Numerik ---");
        String numericInfix = "(3+5)*2-4/2";
        String numericPostfix = AnasStack.infixToPostfix(numericInfix);
        double result = AnasStack.evaluatePostfix(numericPostfix);
        System.out.println("Infix   : " + numericInfix);
        System.out.println("Postfix : " + numericPostfix);
        System.out.println("Hasil   : " + result);
    }
}
