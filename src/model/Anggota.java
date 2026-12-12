package model;

import java.util.ArrayList;
import java.util.List;

public class Anggota implements Identitas {
    private final String id;
    private String nama;
    private final List<Peminjaman> riwayat = new ArrayList<>();

    public Anggota(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public List<Peminjaman> getRiwayat() {
        return new ArrayList<>(riwayat);
    }

    public boolean pinjam(Koleksi koleksi) {
        if (!koleksi.pinjam()) {
            return false;
        }
        riwayat.add(new Peminjaman(koleksi));
        return true;
    }

    public int kembalikan(String idKoleksi, int lamaHari) {
        for (Peminjaman p : riwayat) {
            if (!p.isSelesai() && p.getKoleksi().getId().equalsIgnoreCase(idKoleksi)) {
                return p.selesaikan(lamaHari);
            }
        }
        return -1;
    }

    public boolean masihMeminjam() {
        for (Peminjaman p : riwayat) {
            if (!p.isSelesai()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("%-5s | %-20s | Total pinjaman: %d", id, nama, riwayat.size());
    }
}
