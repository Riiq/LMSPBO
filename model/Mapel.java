package com.lms.model;

public class Mapel {
    private String nama;
    private int grade;

    public Mapel(String nama, int grade) {
        this.nama = nama;
        this.grade = grade;
    }
    public String getNama() { return nama; }
    public int getGrade() { return grade; }
}