package com.lms.main;

import com.lms.data.Database;
import com.lms.model.User;
import com.lms.util.InputHelper;

public class Main {
    public static void main(String[] args) {
        Database.init();
        System.out.println("=== SISTEM LMS SEKOLAH (Java Edition) ===");

        while (true) {
            System.out.println("\n--- LOGIN ---");
            String uname = InputHelper.getString("Username");
            String pass = InputHelper.getString("Password");

            User currentUser = null;
            for (User u : Database.listUser) {
                if (u.login(uname, pass)) {
                    currentUser = u;
                    break;
                }
            }

            if (currentUser != null) {
                System.out.println("Login Berhasil! Selamat datang, " + currentUser.getNama());
                currentUser.showDashboard(); // POLYMORPHISM
            } else {
                System.out.println("Login Gagal! Username/Pass salah atau Akun Non-Aktif.");
            }

            if (!InputHelper.getConfirmation("Login kembali?")) {
                System.out.println("Aplikasi ditutup.");
                break;
            }
        }
    }
}