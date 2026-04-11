package com.example.ex11042;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    EditText etSearchCategory, etMinPrice, etMaxPrice;
    Spinner spSortBy;
    Button btnSearch;
    RecyclerView rvSearchResults;
    ExpenseAdapter adapter;
    helperDB hlp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        hlp = new helperDB(this);

        etSearchCategory = findViewById(R.id.etSearchCategory);
        etMinPrice = findViewById(R.id.etMinPrice);
        etMaxPrice = findViewById(R.id.etMaxPrice);
        spSortBy = findViewById(R.id.spSortBy);
        btnSearch = findViewById(R.id.btnSearch);
        rvSearchResults = findViewById(R.id.rvSearchResults);
        rvSearchResults.setLayoutManager(new LinearLayoutManager(this));

        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performSearch();
            }
        });
    }

    private void performSearch() {
        String category = etSearchCategory.getText().toString();
        String minStr = etMinPrice.getText().toString();
        String maxStr = etMaxPrice.getText().toString();
        int sortPos = spSortBy.getSelectedItemPosition();

        StringBuilder selection = new StringBuilder();
        List<String> selectionArgs = new ArrayList<>();

        // טווח מחירים
        double min = minStr.isEmpty() ? 0 : Double.parseDouble(minStr);
        double max = maxStr.isEmpty() ? Double.MAX_VALUE : Double.parseDouble(maxStr);

        selection.append(expenc.AMOUNT).append(" >= ? AND ").append(expenc.AMOUNT).append(" <= ?");
        selectionArgs.add(String.valueOf(min));
        selectionArgs.add(String.valueOf(max));

        // סינון לפי קטגוריה
        if (!category.isEmpty()) {
            selection.append(" AND ").append(expenc.CATEGORY).append(" LIKE ?");
            selectionArgs.add("%" + category + "%");
        }

        // מיון
        String orderBy = null;
        switch (sortPos) {
            case 0: orderBy = expenc.DATE + " DESC"; break;
            case 1: orderBy = expenc.DATE + " ASC"; break;
            case 2: orderBy = expenc.AMOUNT + " ASC"; break;
            case 3: orderBy = expenc.AMOUNT + " DESC"; break;
        }

        SQLiteDatabase db = hlp.getReadableDatabase();
        Cursor cursor = db.query(expenc.TABLE_NAME, null, selection.toString(), 
                selectionArgs.toArray(new String[0]), null, null, orderBy);

        List<expenc> results = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                results.add(new expenc(
                    cursor.getInt(cursor.getColumnIndexOrThrow(expenc.EXPENSE_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(expenc.DESCRIPTION)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(expenc.AMOUNT)),
                    cursor.getString(cursor.getColumnIndexOrThrow(expenc.CATEGORY)),
                    cursor.getString(cursor.getColumnIndexOrThrow(expenc.DATE))
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();

        adapter = new ExpenseAdapter(results);
        rvSearchResults.setAdapter(adapter);
    }
}
