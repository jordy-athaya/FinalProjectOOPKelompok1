package service;

import java.util.ArrayList;
import java.util.List;
import model.Identitas;

public class Penyimpanan<T extends Identitas> {
    private final List<T> data = new ArrayList<>();

    public void tambah(T item) {
        data.add(item);
    }

    public List<T> semua() {
        return new ArrayList<>(data);
    }

    public T cariBerdasarkanId(String id) {
        for (T item : data) {
            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }

    public boolean hapus(String id) {
        T item = cariBerdasarkanId(id);
        if (item == null) {
            return false;
        }
        return data.remove(item);
    }
}
