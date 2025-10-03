package com.example.ruangmurid2.models;

public class Materi {
    private int id;
    private String judul;
    private String deskripsi;
    private String guru;
    private String link;

    public Materi(int id, String judul, String deskripsi, String guru, String link) {
        this.id = id;
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.guru = guru;
        this.link = link;
    }

    public int getId() { return id; }
    public String getJudul() { return judul; }
    public String getDeskripsi() { return deskripsi; }
    public String getGuru() { return guru; }
    public String getLink() { return link; }
}
