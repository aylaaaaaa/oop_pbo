package com.tutorial;

public class TugasAkademik extends Tugas {
    private MataKuliah mataKuliah;

    public TugasAkademik(String judulTugas, String deadline, MataKuliah mataKuliah) {
        super(judulTugas, deadline);
        this.mataKuliah = mataKuliah;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[TUGAS AKADEMIK]");
        System.out.println("Judul     : " + judulTugas);
        System.out.println("Deadline  : " + deadline);
        System.out.println("Status    : " + (status ? "Selesai" : "Belum Selesai"));
        System.out.println("MataKuliah: " + mataKuliah.getNamaMatkul());
        System.out.println("-----------------------------------");
    }
}
