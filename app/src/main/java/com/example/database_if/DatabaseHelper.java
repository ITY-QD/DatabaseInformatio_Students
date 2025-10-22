package com.example.database_if;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "SinhVienDB";
    private static final int DATABASE_VERSION = 1;

    // Tên bảng và các cột
    private static final String TABLE_SINHVIEN = "sinhvien";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_HO = "ho";
    private static final String COLUMN_TEN = "ten";
    private static final String COLUMN_LOP = "lop";

    // Câu lệnh tạo bảng
    private static final String CREATE_TABLE = "CREATE TABLE " + TABLE_SINHVIEN + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_HO + " TEXT,"
            + COLUMN_TEN + " TEXT,"
            + COLUMN_LOP + " TEXT"
            + ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SINHVIEN);
        onCreate(db);
    }

    // Thêm sinh viên mới
    public long addSinhVien(String ho, String ten, String lop) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_HO, ho);
        values.put(COLUMN_TEN, ten);
        values.put(COLUMN_LOP, lop);

        long result = db.insert(TABLE_SINHVIEN, null, values);
        db.close();
        return result;
    }

    // Lấy tất cả sinh viên (để kiểm tra)
    public Cursor getAllSinhVien() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_SINHVIEN, null);
    }

    // Thêm vào DatabaseHelper để kiểm tra
    public String getAllStudentsAsString() {
        StringBuilder stringBuilder = new StringBuilder();
        Cursor cursor = getAllSinhVien();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String ho = cursor.getString(1);
                String ten = cursor.getString(2);
                String lop = cursor.getString(3);

                stringBuilder.append("ID: ").append(id)
                        .append(", Họ: ").append(ho)
                        .append(", Tên: ").append(ten)
                        .append(", Lớp: ").append(lop)
                        .append("\n");
            } while (cursor.moveToNext());

            cursor.close();
        }

        return stringBuilder.toString();
    }
}