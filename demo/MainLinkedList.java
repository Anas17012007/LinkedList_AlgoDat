import anaslib.linkedlist.DoublyLinkedList;

public class MainLinkedList {
    public static void main(String[] args) {
        DoublyLinkedList<String> playlist = new DoublyLinkedList<>();
        playlist.append("Lagu-1");
        playlist.append("Lagu-2");
        playlist.append("Lagu-3");

        System.out.println("Playlist awal  : " + playlist);
        System.out.println("Dari belakang  : " + playlist.toReverseString());
        System.out.println("Jumlah lagu    : " + playlist.size());
        System.out.println("Pertama / Akhir: " + playlist.first() + " / " + playlist.last());

        playlist.prepend("Intro");
        playlist.insertAt(2, "Interlude");
        System.out.println("Setelah sisip  : " + playlist);

        playlist.set(2, "Acoustic");
        System.out.println("Ubah index 2   : " + playlist);
        System.out.println("get(3)         : " + playlist.get(3));
        System.out.println("indexOf Lagu-2 : " + playlist.indexOf("Lagu-2"));
        System.out.println("Ada Lagu-9?    : " + playlist.contains("Lagu-9"));

        playlist.reverse();
        System.out.println("Setelah reverse: " + playlist);

        System.out.println("Hapus depan    : " + playlist.removeFirst());
        System.out.println("Hapus belakang : " + playlist.removeLast());
        System.out.println("Hapus Acoustic : " + playlist.removeValue("Acoustic"));
        System.out.println("Sisa playlist  : " + playlist);

        DoublyLinkedList<String> backup = playlist.copy();
        backup.append("Bonus");
        System.out.println("Original / Copy: " + playlist + " | " + backup);

        playlist.clear();
        System.out.println("Setelah clear  : size=" + playlist.size() + ", empty=" + playlist.isEmpty());

        try {
            playlist.get(0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("Error teruji   : " + ex.getMessage());
        }
    }
}
