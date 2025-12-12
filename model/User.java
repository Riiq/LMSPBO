package com.lms.model;

import com.lms.interfaces.IUserAction;
import com.lms.util.InputHelper;

public abstract class User implements IUserAction {
    protected String username;
    protected String password;
    protected String nama;
    protected boolean isActive; // Soft Delete Flag

    public User(String username, String password, String nama) {
        this.username = username;
        this.password = password;
        this.nama = nama;
        this.isActive = true;
    }

    public String getUsername() { return username; }
    public String getNama() { return nama; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }

    public boolean login(String uname, String pass) {
        return this.username.equals(uname) && this.password.equals(pass) && this.isActive;
    }

    @Override
    public void kelolaProfil() {
        System.out.println("\n--- Kelola Profil (" + this.nama + ") ---");
        this.nama = InputHelper.getString("Ganti Nama");
        this.username = InputHelper.getString("Ganti Username");
        String newPass = InputHelper.getString("Ganti Password (isi sama jika tidak ubah)");
        if(!newPass.isEmpty()) this.password = newPass;
        System.out.println("Profil berhasil diperbarui!");
    }

	public abstract void showDashboard();
}