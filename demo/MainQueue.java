import anaslib.queue.AnasQueue;
import anaslib.queue.QueueUnderflowException;

public class MainQueue {
    public static void main(String[] args) {
        AnasQueue<String> antreanKlinik = new AnasQueue<>();
        antreanKlinik.enqueue("Pasien-01 (Rina)");
        antreanKlinik.enqueue("Pasien-02 (Doni)");
        antreanKlinik.enqueue("Pasien-03 (Sari)");

        System.out.println("Antrean awal : " + antreanKlinik);
        System.out.println("Depan        : " + antreanKlinik.peekFront());
        System.out.println("Belakang     : " + antreanKlinik.peekRear());
        System.out.println("Dipanggil    : " + antreanKlinik.dequeue());
        System.out.println("Setelah call : " + antreanKlinik);

        antreanKlinik.enqueue("Pasien-04 (Bagus)");
        System.out.println("Masuk baru   : " + antreanKlinik + " (size=" + antreanKlinik.size() + ")");

        antreanKlinik.clear();
        System.out.println("Tutup klinik : size=" + antreanKlinik.size() + ", empty=" + antreanKlinik.isEmpty());

        try {
            antreanKlinik.dequeue();
        } catch (QueueUnderflowException ex) {
            System.out.println("Underflow OK : " + ex.getMessage());
        }

        antreanKlinik.enqueue("Pasien-05 (Nadia)");
        System.out.println("Sesi baru    : " + antreanKlinik);
    }
}
