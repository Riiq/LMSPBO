package com.lms.model;

import com.lms.data.Database;
import com.lms.util.InputHelper;

//--- ADMIN ---
public class Admin extends User {
 public Admin(String u, String p, String n) { super(u, p, n); }

 @Override
 public void showDashboard() {
     while (true) {
         System.out.println("\n=== ADMIN DASHBOARD ===");
         System.out.println("1. Kelola User (Tambah/Hapus Soft)");
         System.out.println("2. Kelola Mapel (Tambah/Hapus Hard)");
         System.out.println("3. Kelola Kelas (Tambah/Hapus Hard)");
         System.out.println("4. Kelola Profil Sendiri");
         System.out.println("0. Logout");
         
         int choice = InputHelper.getInt("Pilih");
         if (choice == 0) break;
         
         switch(choice) {
             case 1: Database.menuKelolaUser(); break;
             case 2: Database.menuKelolaMapel(); break;
             case 3: Database.menuKelolaKelas(); break;
             case 4: kelolaProfil(); break;
         }
     }
 }
}