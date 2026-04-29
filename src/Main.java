import collection.Katalog;
import model.Buku;
import model.Item;
import model.Majalah;

public class Main {
    public static void main(String[] args) {
        Katalog<Item> katalog = new Katalog<>();

        Buku b1 = new Buku("B001", "Clean Code", "Robert C. Martin");
        Buku b2 = new Buku("B002", "Pemrograman Java", "Budi Raharjo");
        Majalah m1 = new Majalah("M001", "National Geographic", 215);

        katalog.tambah(b1);
        katalog.tambah(b2);
        katalog.tambah(m1);

        System.out.println("=== KATALOG PERPUSTAKAAN ===");
        for (Item item : katalog.getDaftar()) {
            System.out.println(item.getInfo());
        }

        System.out.println("\n=== TRANSAKSI PEMINJAMAN ===");
        b1.pinjam("Ferdi");
        b1.pinjam("Andi");
        b1.kembalikan();
        b1.pinjam("Andi");
    }
}