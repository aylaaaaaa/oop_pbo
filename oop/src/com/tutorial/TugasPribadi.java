package com.tutorial;

public class TugasPribadi extends Tugas {
    private String kategori; // contoh: belanja, kesehatan, kebersihan, hobi

    public TugasPribadi(String judulTugas, String deadline, String kategori) {
        super(judulTugas, deadline);
        this.kategori = kategori;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[TUGAS PRIBADI]");
        System.out.println("Judul     : " + judulTugas);
        System.out.println("Deadline  : " + deadline);
        System.out.println("Status    : " + (status ? "Selesai" : "Belum Selesai"));
        System.out.println("Kategori  : " + kategori);
        System.out.println("-----------------------------------");
    }
}
