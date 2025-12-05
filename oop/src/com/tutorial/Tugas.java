package com.tutorial;

public class Tugas {
    protected String judulTugas;
    protected String deadline;
    protected boolean status;

    public Tugas(String judulTugas, String deadline) {
        this.judulTugas = judulTugas;
        this.deadline = deadline;
        this.status = false;
    }

    public void selesaikan() {
        status = true;
    }

    public boolean getStatus() {
        return status;
    }

    public String getJudulTugas() {
        return judulTugas;
    }

    // ini nanti di override oleh anaknya (POLYMORPHISM)
    public void tampilkanInfo() {
        System.out.println("Judul    : " + judulTugas);
        System.out.println("Deadline : " + deadline);
        System.out.println("Status   : " + (status ? "Selesai" : "Belum Selesai"));
        System.out.println("-----------------------------------");
    }
}
