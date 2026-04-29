package model;

public abstract class Item {
    private String judul;
    private String kode;

    public Item(String kode, String judul) {
        this.kode = kode;
        this.judul = judul;
    }

    public String getKode() { return kode; }
    public String getJudul() { return judul; }

    public abstract String getInfo();
}
