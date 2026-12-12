package model;

public class BukuReferensi extends Buku {

    public BukuReferensi(String id, String judul, int tahun, String penulis, String penerbit) {
        super(id, judul, tahun, penulis, penerbit);
    }

    @Override
    public boolean pinjam() {
        return false;
    }

    @Override
    public String getJenis() {
        return "Referensi";
    }

    @Override
    public int hitungDenda(int hariTerlambat) {
        return 0;
    }
}
