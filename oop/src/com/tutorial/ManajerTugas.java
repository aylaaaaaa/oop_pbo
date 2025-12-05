package com.tutorial;
import java.util.ArrayList;

public class ManajerTugas {
    private ArrayList<Tugas> daftarTugas = new ArrayList<>();

    public void tambahTugas(Tugas tugas) {
        daftarTugas.add(tugas);
    }

    public void tampilkanSemua() {
        for (Tugas t : daftarTugas) {
            t.tampilkanInfo(); // POLYMORPHISM
        }
    }

    public void tampilkanBelumSelesai() {
        for (Tugas t : daftarTugas) {
            if (!t.getStatus()) {
                t.tampilkanInfo();
            }
        }
    }

    public void tandaiSelesai(String judul) {
        for (Tugas t : daftarTugas) {
            if (t.getJudulTugas().equalsIgnoreCase(judul)) {
                t.selesaikan();
                System.out.println("Tugas \"" + judul + "\" telah diselesaikan.\n");
                return;
            }
        }
        System.out.println("Tugas tidak ditemukan.\n");
    }
}
