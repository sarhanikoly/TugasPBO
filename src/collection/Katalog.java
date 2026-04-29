package collection;

import java.util.ArrayList;

public class Katalog<T> {
    private ArrayList<T> daftarItem = new ArrayList<>();

    public void tambah(T item) { daftarItem.add(item); }
    public void hapus(T item) { daftarItem.remove(item); }
    public ArrayList<T> getDaftar() { return daftarItem; }
}
