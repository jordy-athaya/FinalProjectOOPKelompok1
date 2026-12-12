package model;

public class Peminjaman {
    public static final int BATAS_HARI = 7;

    private final Koleksi koleksi;
    private boolean selesai = false;
    private int denda = 0;

    public Peminjaman(Koleksi koleksi) {
        this.koleksi = koleksi;
    }

    public Koleksi getKoleksi() {
        return koleksi;
    }

    public boolean isSelesai() {
        return selesai;
    }

    public int selesaikan(int lamaHari) {
        int hariTerlambat = Math.max(0, lamaHari - BATAS_HARI);
        koleksi.kembalikan();
        denda = koleksi.hitungDenda(hariTerlambat);
        selesai = true;
        return denda;
    }

    @Override
    public String toString() {
        String status = selesai ? "Selesai, denda Rp" + denda : "Masih dipinjam";
        return koleksi.getId() + " - " + koleksi.getJudul() + " (" + status + ")";
    }
}
