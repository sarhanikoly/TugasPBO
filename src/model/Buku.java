package model;
import interfaces.Pinjamable;

public class Buku extends Item implements Pinjamable {
    private String penulis;
    private boolean available = true;
    private String peminjam;

    public Buku(String kode, String judul, String penulis) {
        super(kode, judul);
        this.penulis = penulis;
    }

    @Override
    public String getInfo() {
        return "[BUKU] " + getJudul() + " | Penulis: " + penulis;
    }

    @Override
    public void pinjam(String namaPeminjam) {
        if (available) {
            available = false;
            peminjam = namaPeminjam;
            System.out.println(getJudul() + " dipinjam oleh " + namaPeminjam);
        } else {
            System.out.println(getJudul() + " sedang dipinjam oleh " + peminjam);
        }
    }

    @Override
    public void kembalikan() {
        available = true;
        System.out.println(getJudul() + " telah dikembalikan.");
        peminjam = null;
    }

    @Override
    public boolean isAvailable() { return available; }
}