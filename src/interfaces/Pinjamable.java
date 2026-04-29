package interfaces;

public interface Pinjamable {
    void pinjam(String namaPeminjam);
    void kembalikan();
    boolean isAvailable();
}