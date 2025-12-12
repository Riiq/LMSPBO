package com.lms.model;

import java.util.ArrayList;
import java.util.List;

public class Kelas {
    private String namaKelas;
    private int grade;
    private Mapel mapel;
    private Guru pengajar;
    private List<Siswa> daftarSiswa = new ArrayList<>();
    private List<Materi> daftarMateri = new ArrayList<>();
    private List<Tugas> daftarTugas = new ArrayList<>();

    public Kelas(String nama, int grade, Mapel mapel, Guru pengajar) {
        this.namaKelas = nama;
        this.grade = grade;
        this.mapel = mapel;
        this.pengajar = pengajar;
    }

    // Getters
    public String getNama() { return namaKelas; }
    public int getGrade() { return grade; }
    public Guru getPengajar() { return pengajar; }
    public Mapel getMapel() { return mapel; }
    public List<Siswa> getSiswa() { return daftarSiswa; }
    public List<Materi> getMateri() { return daftarMateri; }
    public List<Tugas> getTugas() { return daftarTugas; }

    public void addSiswa(Siswa s) { daftarSiswa.add(s); }
    public void removeSiswa(Siswa s) { daftarSiswa.remove(s); }
}