package service;

import java.util.Comparator;
import java.util.List;
import model.Anggota;
import model.Koleksi;
import util.Utilitas;

public class Perpustakaan {
    private final Penyimpanan<Koleksi> daftarKoleksi;
    private final Penyimpanan<Anggota> daftarAnggota;
    private int nomorKoleksi = 0;
    private int nomorAnggota = 0;

    public Perpustakaan(Penyimpanan<Koleksi> daftarKoleksi, Penyimpanan<Anggota> daftarAnggota) {
        this.daftarKoleksi = daftarKoleksi;
        this.daftarAnggota = daftarAnggota;
    }

    public String buatIdKoleksi() {
        nomorKoleksi++;
        return String.format("K%03d", nomorKoleksi);
    }

    public String buatIdAnggota() {
        nomorAnggota++;
        return String.format("A%03d", nomorAnggota);
    }

    public void tambahKoleksi(Koleksi koleksi) {
        daftarKoleksi.tambah(koleksi);
    }

    public void tambahAnggota(Anggota anggota) {
        daftarAnggota.tambah(anggota);
    }

    public Koleksi cariKoleksi(String id) {
        return daftarKoleksi.cariBerdasarkanId(id);
    }

    public Anggota cariAnggota(String id) {
        return daftarAnggota.cariBerdasarkanId(id);
    }

    public List<Koleksi> getSemuaKoleksi() {
        return daftarKoleksi.semua();
    }

    public List<Anggota> getSemuaAnggota() {
        return daftarAnggota.semua();
    }

    public List<Koleksi> urutkanKoleksi(Comparator<Koleksi> pembanding) {
        List<Koleksi> hasil = daftarKoleksi.semua();
        Utilitas.urutkan(hasil, pembanding);
        return hasil;
    }

    public List<Koleksi> cariKoleksiDenganKata(String kata) {
        return Utilitas.cari(daftarKoleksi.semua(), k -> k.cocokDenganKata(kata));
    }

    public String hapusKoleksi(String id) {
        Koleksi koleksi = daftarKoleksi.cariBerdasarkanId(id);
        if (koleksi == null) {
            return "ID koleksi tidak ditemukan.";
        }
        if (!koleksi.isTersedia()) {
            return "Koleksi sedang dipinjam, tidak bisa dihapus.";
        }
        daftarKoleksi.hapus(id);
        return "Koleksi berhasil dihapus.";
    }

    public String hapusAnggota(String id) {
        Anggota anggota = daftarAnggota.cariBerdasarkanId(id);
        if (anggota == null) {
            return "ID anggota tidak ditemukan.";
        }
        if (anggota.masihMeminjam()) {
            return "Anggota masih punya pinjaman, tidak bisa dihapus.";
        }
        daftarAnggota.hapus(id);
        return "Anggota berhasil dihapus.";
    }

    public String pinjamKoleksi(String idAnggota, String idKoleksi) {
        Anggota anggota = daftarAnggota.cariBerdasarkanId(idAnggota);
        Koleksi koleksi = daftarKoleksi.cariBerdasarkanId(idKoleksi);
        if (anggota == null || koleksi == null) {
            return "ID anggota atau ID koleksi tidak ditemukan.";
        }
        if (anggota.pinjam(koleksi)) {
            return koleksi.getJudul() + " berhasil dipinjam oleh " + anggota.getNama() + ".";
        }
        return koleksi.getJudul() + " tidak bisa dipinjam.";
    }

    public String kembalikanKoleksi(String idAnggota, String idKoleksi, int lamaHari) {
        Anggota anggota = daftarAnggota.cariBerdasarkanId(idAnggota);
        if (anggota == null) {
            return "ID anggota tidak ditemukan.";
        }
        int denda = anggota.kembalikan(idKoleksi, lamaHari);
        if (denda < 0) {
            return "Tidak ada pinjaman aktif dengan ID tersebut.";
        }
        return "Koleksi dikembalikan. Denda: Rp" + denda;
    }
}
