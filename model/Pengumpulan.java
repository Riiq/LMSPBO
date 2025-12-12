package com.lms.model;

public class Pengumpulan {
    private Siswa siswa;
    private String jawaban;
    private int nilai;

    public Pengumpulan(Siswa siswa, String jawaban) {
        this.siswa = siswa;
        this.jawaban = jawaban;
        this.nilai = 0; // Default
    }
    public Siswa getSiswa() { return siswa; }
    public String getJawaban() { return jawaban; }
    public int getNilai() { return nilai; }
    public void setNilai(int nilai) { this.nilai = nilai; }
}