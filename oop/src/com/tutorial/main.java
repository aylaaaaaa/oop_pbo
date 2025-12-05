package com.tutorial;

public class main {
    public static void main(String[] args) {

        User ayla = new User("Ayla", "23050123");

        System.out.println("=== Info User ===");
        ayla.getInfo();
        System.out.println();

        MataKuliah pbo = new MataKuliah("Pemrograman Berorientasi Objek", "IF302");
        MataKuliah etika = new MataKuliah("Etika Profesi", "IF204");

        // INI BAGIAN PENTING: objek yang sama-sama "Tugas" tapi beda class nyata
        Tugas t1 = new TugasAkademik("Membuat Class Diagram", "2025-12-01", pbo);
        Tugas t2 = new TugasAkademik("Makalah Etika Profesi", "2025-12-05", etika);
        Tugas t3 = new TugasPribadi("Bersihin Kamar", "2025-11-20", "Kebersihan");
        Tugas t4 = new TugasPribadi("Beli Facewash", "2025-11-22", "Belanja");

        ManajerTugas manajer = new ManajerTugas();
        manajer.tambahTugas(t1);
        manajer.tambahTugas(t2);
        manajer.tambahTugas(t3);
        manajer.tambahTugas(t4);

        System.out.println("=== Semua Tugas ===");
        manajer.tampilkanSemua();

        manajer.tandaiSelesai("Bersihin Kamar");

        System.out.println("=== Tugas Belum Selesai ===");
        manajer.tampilkanBelumSelesai();
    }
}
