package model;

import util.Masukan;

public class Majalah extends Koleksi {
    private int edisi;

    public Majalah(String id, String judul, int tahun, int edisi) {
        super(id, judul, tahun);
        this.edisi = edisi;
    }

    @Override
    public String getJenis() {
        return "Majalah";
    }

    @Override
    public String getDetail() {
        return "Edisi " + edisi;
    }

    @Override
    public int hitungDenda(int hariTerlambat) {
        return hariTerlambat * 500;
    }

    @Override
    public void ubahDetail(Masukan masukan) {
        edisi = masukan.bacaAngka("Edisi baru: ", 1, 9999);
    }
}
