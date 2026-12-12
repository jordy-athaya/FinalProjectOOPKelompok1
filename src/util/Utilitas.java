package util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class Utilitas {

    public static <T> void urutkan(List<T> daftar, Comparator<T> pembanding) {
        for (int i = 1; i < daftar.size(); i++) {
            T kunci = daftar.get(i);
            int j = i - 1;
            while (j >= 0 && pembanding.compare(daftar.get(j), kunci) > 0) {
                daftar.set(j + 1, daftar.get(j));
                j--;
            }
            daftar.set(j + 1, kunci);
        }
    }

    public static <T> List<T> cari(List<T> daftar, Predicate<T> syarat) {
        List<T> hasil = new ArrayList<>();
        for (T item : daftar) {
            if (syarat.test(item)) {
                hasil.add(item);
            }
        }
        return hasil;
    }

    public static <T> void tampilkan(List<T> daftar) {
        if (daftar.isEmpty()) {
            System.out.println("Data kosong.");
            return;
        }
        for (T item : daftar) {
            System.out.println(item);
        }
    }
}
