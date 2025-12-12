package com.lms.model;

import java.util.ArrayList;
import java.util.List;

public class Tugas {
    private String judul;
    private String deskripsi;
    private List<Pengumpulan> daftarPengumpulan = new ArrayList<>();

    public Tugas(String judul, String deskripsi) {
        this.judul = judul;
        this.deskripsi = deskripsi;
    }
    
    public String getJudul() { return judul; }
    public String getDeskripsi() { return deskripsi; }
    public List<Pengumpulan> getDaftarPengumpulan() { return daftarPengumpulan; }

    public void tambahPengumpulan(Siswa s, String jawaban) {
        // Cek jika siswa sudah mengumpulkan (Update jawaban)
        for(Pengumpulan p : daftarPengumpulan) {
            if(p.getSiswa().equals(s)) {
                System.out.println("Update jawaban tugas...");
                // Logika update bisa ditambahkan disini (re-instantiate)
                daftarPengumpulan.remove(p);
                break;
            }
        }
        daftarPengumpulan.add(new Pengumpulan(s, jawaban));
    }
}