package com.lms.model;

import java.util.ArrayList;
import java.util.List;

import com.lms.data.Database;
import com.lms.util.InputHelper;

public class Siswa extends User {
    private String nim;
    private int grade;
    private List<Kelas> kelasDiikuti = new ArrayList<>();

    public Siswa(String u, String p, String n, String nim, int grade) {
        super(u, p, n);
        this.nim = nim;
        this.grade = grade;
    }
    
    public int getGrade() { return grade; }
    public String getNim() { return nim; }

    @Override
    public void showDashboard() {
        while(true) {
            System.out.println("\n=== SISWA DASHBOARD ("+this.nama+" - Grade "+this.grade+") ===");
            System.out.println("1. Kelola Profil");
            System.out.println("2. Cari & Gabung Kelas (Sesuai Grade)");
            System.out.println("3. Kelas Saya (Masuk/Keluar)");
            System.out.println("4. Rekap Nilai");
            System.out.println("0. Logout");

            int choice = InputHelper.getInt("Pilih");
            if(choice == 0) break;

            switch(choice) {
                case 1: kelolaProfil(); break;
                case 2: gabungKelas(); break;
                case 3: kelasSaya(); break;
                case 4: rekapNilai(); break;
            }
        }
    }

    private void gabungKelas() {
        System.out.println("\n--- Cari Kelas ---");
        for(Kelas k : Database.listKelas) {
            // Validasi Grade
            if(k.getGrade() == this.grade) {
                System.out.println("- Kode: " + k.getNama() + " | Mapel: " + k.getMapel().getNama());
            }
        }
        String kode = InputHelper.getString("Masukkan Nama/Kode Kelas untuk gabung");
        Kelas target = Database.findKelas(kode);
        
        if(target != null) {
            if(target.getGrade() == this.grade) {
                if(!kelasDiikuti.contains(target)) {
                    kelasDiikuti.add(target);
                    target.addSiswa(this);
                    System.out.println("Berhasil gabung kelas!");
                } else System.out.println("Anda sudah masuk kelas ini.");
            } else System.out.println("Grade tidak sesuai!");
        } else System.out.println("Kelas tidak ditemukan.");
    }

    private void kelasSaya() {
        if(kelasDiikuti.isEmpty()) {
            System.out.println("Belum ada kelas."); return;
        }
        for(int i=0; i<kelasDiikuti.size(); i++) {
            System.out.println((i+1) + ". " + kelasDiikuti.get(i).getNama());
        }
        System.out.println((kelasDiikuti.size()+1) + ". Keluar dari Kelas");
        System.out.println("0. Kembali");

        int choice = InputHelper.getInt("Pilih");
        if(choice == 0) return;
        if(choice == kelasDiikuti.size()+1) {
            String namaK = InputHelper.getString("Nama Kelas yang ingin ditinggalkan");
            Kelas target = null;
            for(Kelas k : kelasDiikuti) if(k.getNama().equals(namaK)) target = k;
            
            if(target != null) {
                kelasDiikuti.remove(target);
                target.removeSiswa(this);
                System.out.println("Berhasil keluar kelas.");
            }
            return;
        }

        if(choice > 0 && choice <= kelasDiikuti.size()) {
            aksesKelas(kelasDiikuti.get(choice-1));
        }
    }

    private void aksesKelas(Kelas k) {
        while(true) {
            System.out.println("\n--- Kelas " + k.getNama() + " ---");
            System.out.println("1. Lihat Materi");
            System.out.println("2. Kerjakan Tugas");
            System.out.println("0. Kembali");
            int c = InputHelper.getInt("Pilih");
            if(c==0) break;
            
            if(c==1) {
                for(Materi m : k.getMateri()) System.out.println(m.getInfo());
            } else if(c==2) {
                List<Tugas> tgs = k.getTugas();
                for(int i=0; i<tgs.size(); i++) System.out.println((i+1)+". "+tgs.get(i).getJudul()+" ("+tgs.get(i).getDeskripsi()+")");
                int tIdx = InputHelper.getInt("Pilih Tugas") - 1;
                if(tIdx >= 0 && tIdx < tgs.size()) {
                    String jwb = InputHelper.getString("Masukkan Jawaban/Link");
                    tgs.get(tIdx).tambahPengumpulan(this, jwb);
                    System.out.println("Tugas dikumpulkan.");
                }
            }
        }
    }

    private void rekapNilai() {
        System.out.println("\n--- Rekap Nilai ---");
        int total = 0, count = 0;
        for(Kelas k : kelasDiikuti) {
            System.out.println("Kelas: " + k.getNama());
            for(Tugas t : k.getTugas()) {
                for(Pengumpulan p : t.getDaftarPengumpulan()) {
                    if(p.getSiswa().equals(this)) {
                        System.out.println("  - Tugas: " + t.getJudul() + " | Nilai: " + p.getNilai());
                        total += p.getNilai(); count++;
                    }
                }
            }
        }
        if(count > 0) System.out.println("Rata-rata: " + (total/count));
    }
}