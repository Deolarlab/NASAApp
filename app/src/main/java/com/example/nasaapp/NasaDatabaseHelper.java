package com.example.nasaapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class NasaDatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "nasa_favourites.db";
    public static final int VERSION_NUM = 1;

    public static final String TABLE_NAME = "FAVOURITES";
    public static final String COL_ID = "_id";
    public static final String COL_TITLE = "TITLE";
    public static final String COL_DATE = "NASA_DATE";
    public static final String COL_EXPLANATION = "EXPLANATION";
    public static final String COL_URL = "IMAGE_URL";
    public static final String COL_HD_URL = "HD_IMAGE_URL";

    public NasaDatabaseHelper(Context ctx) {
        super(ctx, DATABASE_NAME, null, VERSION_NUM);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TITLE + " TEXT, " +
                COL_DATE + " TEXT, " +
                COL_EXPLANATION + " TEXT, " +
                COL_URL + " TEXT, " +
                COL_HD_URL + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long insertFavourite(NasaItem item) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TITLE, item.getTitle());
        values.put(COL_DATE, item.getDate());
        values.put(COL_EXPLANATION, item.getExplanation());
        values.put(COL_URL, item.getImageUrl());
        values.put(COL_HD_URL, item.getHdImageUrl());
        return db.insert(TABLE_NAME, null, values);
    }

    public ArrayList<NasaItem> getAllFavourites() {
        ArrayList<NasaItem> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor results = db.query(TABLE_NAME, null, null, null, null, null, COL_ID + " DESC");

        while (results.moveToNext()) {
            NasaItem item = new NasaItem();
            item.setId(results.getLong(results.getColumnIndexOrThrow(COL_ID)));
            item.setTitle(results.getString(results.getColumnIndexOrThrow(COL_TITLE)));
            item.setDate(results.getString(results.getColumnIndexOrThrow(COL_DATE)));
            item.setExplanation(results.getString(results.getColumnIndexOrThrow(COL_EXPLANATION)));
            item.setImageUrl(results.getString(results.getColumnIndexOrThrow(COL_URL)));
            item.setHdImageUrl(results.getString(results.getColumnIndexOrThrow(COL_HD_URL)));
            list.add(item);
        }

        results.close();
        return list;
    }

    public int deleteFavourite(long id) {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete(TABLE_NAME, COL_ID + "=?", new String[]{String.valueOf(id)});
    }
}
