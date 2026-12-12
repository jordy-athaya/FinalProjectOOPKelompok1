package model;

import util.Masukan;

public abstract class Koleksi implements Identitas, DapatDipinjam {
    private final String id;
    private String judul;
    private int tahun;
    private boolean tersedia = true;

    public Koleksi(String id, String judul, int tahun) {
        this.id = id;
        this.judul = judul;
        this.tahun = tahun;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getJudul() {
        return judul;
    }

    public int getTahun() {
        return tahun;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setTahun(int tahun) {
        this.tahun = tahun;
    }

    @Override
    public boolean pinjam() {
        if (!tersedia) {
            return false;
        }
        tersedia = false;
        return true;
    }

    @Override
    public void kembalikan() {
        tersedia = true;
    }

    @Override
    public boolean isTersedia() {
        return tersedia;
    }

    public boolean cocokDenganKata(String kata) {
        return judul.toLowerCase().contains(kata.toLowerCase());
    }

    public abstract String getJenis();

    public abstract String getDetail();

    public abstract int hitungDenda(int hariTerlambat);

    public abstract void ubahDetail(Masukan masukan);

    @Override
    public String toString() {
        String status = tersedia ? "Tersedia" : "Dipinjam";
        return String.format("%-5s | %-10s | %-30s | %-4d | %-8s | %s",
                id, getJenis(), judul, tahun, status, getDetail());
    }
}
