package main;

import java.util.Comparator;
import model.Anggota;
import model.Buku;
import model.BukuReferensi;
import model.Koleksi;
import model.Majalah;
import service.Penyimpanan;
import service.Perpustakaan;
import util.Masukan;
import util.Utilitas;

public class Main {
    private static final Masukan masukan = new Masukan();
    private static final Perpustakaan perpustakaan =
            new Perpustakaan(new Penyimpanan<>(), new Penyimpanan<>());

    public static void main(String[] args) {
        isiDataAwal();
        int pilihan;
        do {
            System.out.println("\n=== PERPUSTAKAAN BINUS ===");
            System.out.println("1. Kelola Koleksi");
            System.out.println("2. Kelola Anggota");
            System.out.println("3. Peminjaman");
            System.out.println("0. Keluar");
            pilihan = masukan.bacaAngka("Pilih menu: ", 0, 3);
            switch (pilihan) {
                case 1:
                    menuKoleksi();
                    break;
                case 2:
                    menuAnggota();
                    break;
                case 3:
                    menuPeminjaman();
                    break;
                default:
                    System.out.println("Terima kasih.");
            }
        } while (pilihan != 0);
    }

    private static void isiDataAwal() {
        perpustakaan.tambahKoleksi(new Buku(perpustakaan.buatIdKoleksi(), "Head First Java", 2005, "Kathy Sierra", "O'Reilly"));
        perpustakaan.tambahKoleksi(new Buku(perpustakaan.buatIdKoleksi(), "Clean Code", 2008, "Robert Martin", "Prentice Hall"));
        perpustakaan.tambahKoleksi(new BukuReferensi(perpustakaan.buatIdKoleksi(), "Java Language Specification", 2023, "James Gosling", "Oracle"));
        perpustakaan.tambahKoleksi(new Majalah(perpustakaan.buatIdKoleksi(), "National Geographic", 2023, 12));
        perpustakaan.tambahAnggota(new Anggota(perpustakaan.buatIdAnggota(), "Budi Santoso"));
        perpustakaan.tambahAnggota(new Anggota(perpustakaan.buatIdAnggota(), "Siti Rahma"));
    }

    private static void menuKoleksi() {
        int pilihan;
        do {
            System.out.println("\n--- Kelola Koleksi ---");
            System.out.println("1. Tambah   2. Lihat   3. Ubah");
            System.out.println("4. Hapus    5. Urutkan 6. Cari");
            System.out.println("0. Kembali");
            pilihan = masukan.bacaAngka("Pilih menu: ", 0, 6);
            switch (pilihan) {
                case 1:
                    tambahKoleksi();
                    break;
                case 2:
                    Utilitas.tampilkan(perpustakaan.getSemuaKoleksi());
                    break;
                case 3:
                    ubahKoleksi();
                    break;
                case 4:
                    System.out.println(perpustakaan.hapusKoleksi(masukan.bacaTeks("ID koleksi: ")));
                    break;
                case 5:
                    urutkanKoleksi();
                    break;
                case 6:
                    String kata = masukan.bacaTeks("Kata kunci (judul/penulis): ");
                    Utilitas.tampilkan(perpustakaan.cariKoleksiDenganKata(kata));
                    break;
                default:
                    break;
            }
        } while (pilihan != 0);
    }

    private static void tambahKoleksi() {
        int jenis = masukan.bacaAngka("Jenis (1=Buku, 2=Referensi, 3=Majalah): ", 1, 3);
        String judul = masukan.bacaTeks("Judul: ");
        int tahun = masukan.bacaAngka("Tahun: ", 1000, 2100);
        String id = perpustakaan.buatIdKoleksi();
        if (jenis == 3) {
            int edisi = masukan.bacaAngka("Edisi: ", 1, 9999);
            perpustakaan.tambahKoleksi(new Majalah(id, judul, tahun, edisi));
        } else {
            String penulis = masukan.bacaTeks("Penulis: ");
            String penerbit = masukan.bacaTeks("Penerbit: ");
            if (jenis == 1) {
                perpustakaan.tambahKoleksi(new Buku(id, judul, tahun, penulis, penerbit));
            } else {
                perpustakaan.tambahKoleksi(new BukuReferensi(id, judul, tahun, penulis, penerbit));
            }
        }
        System.out.println("Koleksi berhasil ditambahkan dengan ID " + id + ".");
    }

    private static void ubahKoleksi() {
        Koleksi koleksi = perpustakaan.cariKoleksi(masukan.bacaTeks("ID koleksi: "));
        if (koleksi == null) {
            System.out.println("ID koleksi tidak ditemukan.");
            return;
        }
        koleksi.setJudul(masukan.bacaTeks("Judul baru: "));
        koleksi.setTahun(masukan.bacaAngka("Tahun baru: ", 1000, 2100));
        koleksi.ubahDetail(masukan);
        System.out.println("Data berhasil diubah.");
    }

    private static void urutkanKoleksi() {
        int pilihan = masukan.bacaAngka("Urutkan berdasarkan (1=Judul, 2=Tahun): ", 1, 2);
        Comparator<Koleksi> pembanding;
        if (pilihan == 1) {
            pembanding = (a, b) -> a.getJudul().compareToIgnoreCase(b.getJudul());
        } else {
            pembanding = (a, b) -> Integer.compare(a.getTahun(), b.getTahun());
        }
        Utilitas.tampilkan(perpustakaan.urutkanKoleksi(pembanding));
    }

    private static void menuAnggota() {
        int pilihan;
        do {
            System.out.println("\n--- Kelola Anggota ---");
            System.out.println("1. Tambah   2. Lihat");
            System.out.println("3. Ubah     4. Hapus");
            System.out.println("0. Kembali");
            pilihan = masukan.bacaAngka("Pilih menu: ", 0, 4);
            switch (pilihan) {
                case 1:
                    tambahAnggota();
                    break;
                case 2:
                    Utilitas.tampilkan(perpustakaan.getSemuaAnggota());
                    break;
                case 3:
                    ubahAnggota();
                    break;
                case 4:
                    System.out.println(perpustakaan.hapusAnggota(masukan.bacaTeks("ID anggota: ")));
                    break;
                default:
                    break;
            }
        } while (pilihan != 0);
    }

    private static void tambahAnggota() {
        String id = perpustakaan.buatIdAnggota();
        perpustakaan.tambahAnggota(new Anggota(id, masukan.bacaTeks("Nama: ")));
        System.out.println("Anggota berhasil ditambahkan dengan ID " + id + ".");
    }

    private static void ubahAnggota() {
        Anggota anggota = perpustakaan.cariAnggota(masukan.bacaTeks("ID anggota: "));
        if (anggota == null) {
            System.out.println("ID anggota tidak ditemukan.");
            return;
        }
        anggota.setNama(masukan.bacaTeks("Nama baru: "));
        System.out.println("Data berhasil diubah.");
    }

    private static void menuPeminjaman() {
        int pilihan;
        do {
            System.out.println("\n--- Peminjaman ---");
            System.out.println("1. Pinjam");
            System.out.println("2. Kembalikan");
            System.out.println("3. Riwayat anggota");
            System.out.println("0. Kembali");
            pilihan = masukan.bacaAngka("Pilih menu: ", 0, 3);
            switch (pilihan) {
                case 1:
                    pinjamKoleksi();
                    break;
                case 2:
                    kembalikanKoleksi();
                    break;
                case 3:
                    lihatRiwayat();
                    break;
                default:
                    break;
            }
        } while (pilihan != 0);
    }

    private static void pinjamKoleksi() {
        String idAnggota = masukan.bacaTeks("ID anggota: ");
        String idKoleksi = masukan.bacaTeks("ID koleksi: ");
        System.out.println(perpustakaan.pinjamKoleksi(idAnggota, idKoleksi));
    }

    private static void kembalikanKoleksi() {
        String idAnggota = masukan.bacaTeks("ID anggota: ");
        String idKoleksi = masukan.bacaTeks("ID koleksi: ");
        int lamaHari = masukan.bacaAngka("Lama dipinjam (hari): ", 0, 365);
        System.out.println(perpustakaan.kembalikanKoleksi(idAnggota, idKoleksi, lamaHari));
    }

    private static void lihatRiwayat() {
        Anggota anggota = perpustakaan.cariAnggota(masukan.bacaTeks("ID anggota: "));
        if (anggota == null) {
            System.out.println("ID anggota tidak ditemukan.");
            return;
        }
        Utilitas.tampilkan(anggota.getRiwayat());
    }
}
