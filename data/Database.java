package com.lms.data;

import com.lms.model.*;
import com.lms.util.InputHelper;
import java.util.ArrayList;
import java.util.List;

public class Database {
    public static List<User> listUser = new ArrayList<>();
    public static List<Mapel> listMapel = new ArrayList<>();
    public static List<Kelas> listKelas = new ArrayList<>();

    // --- SEEDING DATA ---
    public static void init() {
        // Admin
        listUser.add(new Admin("admin", "admin", "Super Admin"));
        // Guru
        Guru g1 = new Guru("guru1", "123", "Pak Budi", "NIP001");
        listUser.add(g1);
        // Siswa
        listUser.add(new Siswa("siswa1", "123", "Ani", "NIS001", 9));
        listUser.add(new Siswa("siswa2", "123", "Budi", "NIS002", 9));
        
        // Mapel
        Mapel m1 = new Mapel("PBO", 9);
        listMapel.add(m1);
        
        // Kelas
        Kelas k1 = new Kelas("9A-PBO", 9, m1, g1);
        listKelas.add(k1);
        
        // Tambah tugas & materi dummy
        k1.getMateri().add(new Materi("Intro Java", "Java adalah..."));
        k1.getTugas().add(new Tugas("Install JDK", "Screenshot versi java"));
    }

    public static Kelas findKelas(String nama) {
        for(Kelas k : listKelas) if(k.getNama().equalsIgnoreCase(nama)) return k;
        return null;
    }

    // --- FITUR ADMIN KELOLA USER (Tambah & Soft Delete) ---
    public static void menuKelolaUser() {
        System.out.println("1. Tambah Siswa\n2. Tambah Guru\n3. Hapus User (Soft Delete)");
        int c = InputHelper.getInt("Pilih");
        
        if(c==1 || c==2) {
            String u = InputHelper.getString("Username");
            String p = InputHelper.getString("Password");
            String n = InputHelper.getString("Nama");
            
            if(c==1) {
                int grade = InputHelper.getInt("Grade");
                String nis = InputHelper.getString("NIS");
                listUser.add(new Siswa(u,p,n,nis,grade));
            } else {
                String nip = InputHelper.getString("NIP");
                listUser.add(new Guru(u,p,n,nip));
            }
            System.out.println("User ditambahkan.");
        } else if (c==3) {
            String target = InputHelper.getString("Username user yg akan dihapus");
            for(User user : listUser) {
                if(user.getUsername().equals(target)) {
                    if(user instanceof Admin) {
                        System.out.println("Tidak bisa menghapus Admin utama.");
                    } else {
                        user.setActive(false); // SOFT DELETE
                        System.out.println("User dinonaktifkan (Soft Delete).");
                    }
                    return;
                }
            }
            System.out.println("User tidak ditemukan.");
        }
    }

    // --- FITUR ADMIN KELOLA MAPEL (Hard Delete) ---
    public static void menuKelolaMapel() {
        System.out.println("1. Tambah Mapel\n2. Hapus Mapel");
        if(InputHelper.getInt("Pilih") == 1) {
            String nm = InputHelper.getString("Nama Mapel");
            int gr = InputHelper.getInt("Grade");
            listMapel.add(new Mapel(nm, gr));
        } else {
            String nm = InputHelper.getString("Nama Mapel yg dihapus");
            listMapel.removeIf(m -> m.getNama().equalsIgnoreCase(nm)); // HARD DELETE
            System.out.println("Mapel dihapus (jika ada).");
        }
    }

    // --- FITUR ADMIN KELOLA KELAS (Hard Delete) ---
    public static void menuKelolaKelas() {
        System.out.println("1. Tambah Kelas\n2. Hapus Kelas");
        if(InputHelper.getInt("Pilih") == 1) {
            String nm = InputHelper.getString("Nama Kelas");
            int gr = InputHelper.getInt("Grade");
            
            System.out.println("Pilih Mapel:");
            for(int i=0; i<listMapel.size(); i++) System.out.println(i + ". " + listMapel.get(i).getNama());
            int mIdx = InputHelper.getInt("Index Mapel");
            
            System.out.println("Pilih Guru:");
            List<Guru> gurus = new ArrayList<>();
            for(User u : listUser) if(u instanceof Guru) gurus.add((Guru)u);
            for(int i=0; i<gurus.size(); i++) System.out.println(i + ". " + gurus.get(i).getNama());
            int gIdx = InputHelper.getInt("Index Guru");

            if(mIdx >=0 && mIdx < listMapel.size() && gIdx >=0 && gIdx < gurus.size()) {
                listKelas.add(new Kelas(nm, gr, listMapel.get(mIdx), gurus.get(gIdx)));
                System.out.println("Kelas dibuat.");
            }
        } else {
            String nm = InputHelper.getString("Nama Kelas yg dihapus");
            listKelas.removeIf(k -> k.getNama().equalsIgnoreCase(nm)); // HARD DELETE
            System.out.println("Kelas dihapus.");
        }
    }
}