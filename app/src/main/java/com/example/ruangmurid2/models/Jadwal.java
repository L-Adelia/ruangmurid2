package com.example.ruangmurid2.models;

public class Jadwal {
    private int id;
    private String hari;
    private String jam;
    private String materi;

    public Jadwal(int id, String hari, String jam, String materi) {
        this.id = id;
        this.hari = hari;
        this.jam = jam;
        this.materi = materi;
    }

    public int getId() { return id; }
    public String getHari() { return hari; }
    public String getJam() { return jam; }
    public String getMateri() { return materi; }
}
