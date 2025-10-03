package com.example.ruangmurid2.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "ruangmurid.db";
    public static final int DB_VERSION = 2; // naikin versi kalau ada tabel baru

    // Table Users
    public static final String TABLE_USERS = "users";
    public static final String COL_USER_ID = "id";
    public static final String COL_USERNAME = "username";
    public static final String COL_PASSWORD = "password";

    // Table Materi
    public static final String TABLE_MATERI = "materi";
    public static final String COL_MATERI_ID = "id";
    public static final String COL_JUDUL = "judul";
    public static final String COL_DESKRIPSI = "deskripsi";
    public static final String COL_GURU = "guru";
    public static final String COL_LINK = "link";

    // Table Forum
    public static final String TABLE_FORUM = "forum";
    public static final String COL_FORUM_ID = "id";
    public static final String COL_FORUM_USER = "user";
    public static final String COL_FORUM_KOMENTAR = "komentar";

    // Table Jadwal
    public static final String TABLE_JADWAL = "jadwal";
    public static final String COL_JADWAL_ID = "id";
    public static final String COL_JADWAL_HARI = "hari";
    public static final String COL_JADWAL_JAM = "jam";
    public static final String COL_JADWAL_MATERI = "materi";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabel Users
        String createUsers = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USERNAME + " TEXT UNIQUE, " +
                COL_PASSWORD + " TEXT)";
        db.execSQL(createUsers);

        // Tabel Materi
        String createMateri = "CREATE TABLE " + TABLE_MATERI + " (" +
                COL_MATERI_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_JUDUL + " TEXT, " +
                COL_DESKRIPSI + " TEXT, " +
                COL_GURU + " TEXT, " +
                COL_LINK + " TEXT)";
        db.execSQL(createMateri);

        // Tabel Forum
        String createForum = "CREATE TABLE " + TABLE_FORUM + " (" +
                COL_FORUM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_FORUM_USER + " TEXT, " +
                COL_FORUM_KOMENTAR + " TEXT)";
        db.execSQL(createForum);

        // Tabel Jadwal
        String createJadwal = "CREATE TABLE " + TABLE_JADWAL + " (" +
                COL_JADWAL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_JADWAL_HARI + " TEXT, " +
                COL_JADWAL_JAM + " TEXT, " +
                COL_JADWAL_MATERI + " TEXT)";
        db.execSQL(createJadwal);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MATERI);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FORUM);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_JADWAL);
        onCreate(db);
    }
}
