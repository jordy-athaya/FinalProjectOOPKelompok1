package util;

import java.util.Scanner;

public class Masukan {
    private final Scanner scanner = new Scanner(System.in);

    public String bacaTeks(String pesan) {
        while (true) {
            String teks = bacaBaris(pesan);
            if (!teks.isEmpty()) {
                return teks;
            }
            System.out.println("Masukan tidak boleh kosong.");
        }
    }

    public int bacaAngka(String pesan, int min, int max) {
        while (true) {
            try {
                int angka = Integer.parseInt(bacaBaris(pesan));
                if (angka >= min && angka <= max) {
                    return angka;
                }
                System.out.println("Angka harus antara " + min + " dan " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }

    private String bacaBaris(String pesan) {
        System.out.print(pesan);
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }
}
