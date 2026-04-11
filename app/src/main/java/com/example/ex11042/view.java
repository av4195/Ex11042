package com.example.ex11042;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class view extends AppCompatActivity {

    RecyclerView rvExpenses;
    ExpenseAdapter adapter;
    List<expenc> expenseList;
    helperDB hlp;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rvExpenses = findViewById(R.id.rvExpenses);
        rvExpenses.setLayoutManager(new LinearLayoutManager(this));

        hlp = new helperDB(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();
    }

    private void refreshList() {
        expenseList = getAllExpenses();
        adapter = new ExpenseAdapter(expenseList);
        adapter.setOnItemLongClickListener(new ExpenseAdapter.OnItemLongClickListener() {
            @Override
            public void onItemLongClick(int position) {
                showEditDeleteDialog(position);
            }
        });
        rvExpenses.setAdapter(adapter);
    }

    private void showEditDeleteDialog(int position) {
        expenc selectedExpense = expenseList.get(position);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Choose Action");
        builder.setMessage("What would you like to do with this expense?");
        
        builder.setPositiveButton("Edit", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent(view.this, createExpenc.class);
                intent.putExtra("EDIT", true);
                intent.putExtra("ID", selectedExpense.getId());
                intent.putExtra("DESCRIPTION", selectedExpense.getDescription());
                intent.putExtra("AMOUNT", String.valueOf(selectedExpense.getAmount()));
                intent.putExtra("CATEGORY", selectedExpense.getCategory());
                intent.putExtra("DATE", selectedExpense.getDate());
                startActivity(intent);
            }
        });

        builder.setNegativeButton("Delete", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                deleteExpense(selectedExpense.getId(), position);
            }
        });

        builder.setNeutralButton("Cancel", null);
        builder.show();
    }

    private void deleteExpense(int id, int position) {
        db = hlp.getWritableDatabase();
        int rowsDeleted = db.delete(expenc.TABLE_NAME, expenc.EXPENSE_ID + "=?", new String[]{String.valueOf(id)});
        db.close();

        if (rowsDeleted > 0) {
            expenseList.remove(position);
            adapter.notifyItemRemoved(position);
            Toast.makeText(this, "Expense deleted", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Error deleting expense", Toast.LENGTH_SHORT).show();
        }
    }

    private List<expenc> getAllExpenses() {
        List<expenc> list = new ArrayList<>();
        db = hlp.getReadableDatabase();
        Cursor cursor = db.query(expenc.TABLE_NAME, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(expenc.EXPENSE_ID));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow(expenc.DESCRIPTION));
                double amount = cursor.getDouble(cursor.getColumnIndexOrThrow(expenc.AMOUNT));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(expenc.CATEGORY));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(expenc.DATE));

                list.add(new expenc(id, desc, amount, category, date));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        getMenuInflater().inflate(R.menu.menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item){
        String title = item.getTitle().toString();
        Intent intent = null;

        if (title.equals("main")) {
            intent = new Intent(this, MainActivity.class);
        } else if (title.equals("add")) {
            intent = new Intent(this, createExpenc.class);
        } else if (title.equals("view")) {
            intent = new Intent(this, view.class);
        } else if (title.equals("credits")) {
            intent = new Intent(this, CreditsActivity.class);
        }


        if (intent != null) {
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}