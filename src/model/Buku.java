package model;

import util.Masukan;

public class Buku extends Koleksi {
    private String penulis;
    private String penerbit;

    public Buku(String id, String judul, int tahun, String penulis, String penerbit) {
        super(id, judul, tahun);
        this.penulis = penulis;
        this.penerbit = penerbit;
    }

    public String getPenulis() {
        return penulis;
    }

    @Override
    public boolean cocokDenganKata(String kata) {
        return super.cocokDenganKata(kata) || penulis.toLowerCase().contains(kata.toLowerCase());
    }

    @Override
    public String getJenis() {
        return "Buku";
    }

    @Override
    public String getDetail() {
        return penulis + " (" + penerbit + ")";
    }

    @Override
    public int hitungDenda(int hariTerlambat) {
        return hariTerlambat * 1000;
    }

    @Override
    public void ubahDetail(Masukan masukan) {
        penulis = masukan.bacaTeks("Penulis baru: ");
        penerbit = masukan.bacaTeks("Penerbit baru: ");
    }
}
