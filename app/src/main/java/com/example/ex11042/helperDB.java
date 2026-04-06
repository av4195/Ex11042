package com.example.ex11042;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;

public class helperDB extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "expenses.db";
    public static final int DATABASE_VERSION = 1;
    String strCreate, strDelete;




    public helperDB(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // יוצר טבלה
    @Override
    public void onCreate(SQLiteDatabase db) {
        strCreate = "CREATE TABLE " + expenc.TABLE_NAME;
        strCreate += "(" + expenc.EXPENSE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, ";
        strCreate += expenc.DESCRIPTION + " TEXT, ";
        strCreate += expenc.AMOUNT + " REAL, ";
        strCreate += expenc.CATEGORY + " TEXT, ";
        strCreate += expenc.DATE + " TEXT);";
        db.execSQL(strCreate);
    }

    //מוחק את הטבלה
    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        strDelete = "DROP TABLE IF EXISTS " + expenc.TABLE_NAME;
        sqLiteDatabase.execSQL(strDelete);
    }
}
