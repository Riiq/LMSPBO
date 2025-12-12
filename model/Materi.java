package com.lms.model;

public class Materi {
    private String judul;
    private String isi;

    public Materi(String judul, String isi) {
        this.judul = judul;
        this.isi = isi;
    }
    public String getInfo() { return "Materi: " + judul + " | Isi: " + isi; }
}