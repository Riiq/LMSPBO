package com.lms.model;

import java.util.ArrayList;
import java.util.List;

import com.lms.data.Database;
import com.lms.util.InputHelper;

public class Guru extends User {
    private String nip;

    public Guru(String u, String p, String n, String nip) {
        super(u, p, n);
        this.nip = nip;
    }

    @Override
    public void showDashboard() {
        while(true) {
            System.out.println("\n=== GURU DASHBOARD: " + this.nama + " ===");
            List<Kelas> kelasAjar = new ArrayList<>();
            // Filter kelas yang diajar guru ini
            for(Kelas k : Database.listKelas) {
                if(k.getPengajar().getUsername().equals(this.username)) kelasAjar.add(k);
            }

            System.out.println("Daftar Kelas Ajar:");
            for(int i=0; i<kelasAjar.size(); i++) {
                System.out.println((i+1) + ". " + kelasAjar.get(i).getNama() + " (" + kelasAjar.get(i).getMapel().getNama() + ")");
            }
            System.out.println((kelasAjar.size()+1) + ". Kelola Profil");
            System.out.println("0. Logout");

            int choice = InputHelper.getInt("Pilih Kelas untuk dikelola");
            if(choice == 0) break;
            if(choice == kelasAjar.size()+1) { kelolaProfil(); continue; }

            if(choice > 0 && choice <= kelasAjar.size()) {
                menuKelasGuru(kelasAjar.get(choice-1));
            }
        }
    }

    private void menuKelasGuru(Kelas k) {
        while(true) {
            System.out.println("\n--- Mengelola: " + k.getNama() + " ---");
            System.out.println("1. Tambah Materi");
            System.out.println("2. Lihat Materi");
            System.out.println("3. Tambah Tugas");
            System.out.println("4. Nilai Tugas Siswa");
            System.out.println("0. Kembali");
            
            int act = InputHelper.getInt("Pilih");
            if(act == 0) break;

            if(act == 1) {
                String judul = InputHelper.getString("Judul Materi");
                String isi = InputHelper.getString("Isi Materi");
                k.getMateri().add(new Materi(judul, isi));
                System.out.println("Materi ditambahkan.");
            } else if(act == 2) {
                for(Materi m : k.getMateri()) System.out.println(m.getInfo());
            } else if(act == 3) {
                String judul = InputHelper.getString("Judul Tugas");
                String desc = InputHelper.getString("Deskripsi");
                k.getTugas().add(new Tugas(judul, desc));
                System.out.println("Tugas dibuat.");
            } else if(act == 4) {
                List<Tugas> tgs = k.getTugas();
                for(int i=0; i<tgs.size(); i++) System.out.println((i+1)+". "+tgs.get(i).getJudul());
                int tIdx = InputHelper.getInt("Pilih Tugas") - 1;
                
                if(tIdx >=0 && tIdx < tgs.size()) {
                    Tugas t = tgs.get(tIdx);
                    List<Pengumpulan> subs = t.getDaftarPengumpulan();
                    if(subs.isEmpty()) System.out.println("Belum ada pengumpulan.");
                    
                    for(int j=0; j<subs.size(); j++) {
                        System.out.println((j+1) + ". " + subs.get(j).getSiswa().getNama() + " | Jwb: " + subs.get(j).getJawaban() + " | Nilai: " + subs.get(j).getNilai());
                    }
                    int pIdx = InputHelper.getInt("Pilih Siswa utk dinilai (0 batal)") - 1;
                    if(pIdx >= 0 && pIdx < subs.size()) {
                        int nilai = InputHelper.getInt("Masukkan Nilai (0-100)");
                        subs.get(pIdx).setNilai(nilai);
                        System.out.println("Nilai tersimpan.");
                    }
                }
            }
        }
    }
}