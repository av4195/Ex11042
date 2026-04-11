package com.example.ex11042;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * <p>
 * This activity allows the user to create a new expense or edit an existing one.
 */
public class createExpenc extends AppCompatActivity {
    SQLiteDatabase db;
    helperDB hlp;
    EditText etDisc, edAmount, etCategory, etDate;
    Button btnAdd;

    Intent in;

    /**
     * Called when the activity is first created.
     * @param savedInstanceState If the activity is being re-initialized.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_expenc);
        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        hlp = new helperDB(this);

        etDisc = findViewById(R.id.etDisc);
        edAmount = findViewById(R.id.edAmount);
        etCategory = findViewById(R.id.etCategory);
        etDate = findViewById(R.id.etDate);
        btnAdd = findViewById(R.id.btnAdd);

        in = getIntent();
        if (in.getBooleanExtra("EDIT", false)) {
            etDisc.setText(in.getStringExtra("DESCRIPTION"));
            edAmount.setText(in.getStringExtra("AMOUNT"));
            etCategory.setText(in.getStringExtra("CATEGORY"));
            etDate.setText(in.getStringExtra("DATE"));
            btnAdd.setText("Update");
        }
    }

    /**
     * Adds a new expense to the database or updates an existing one based on the intent extras.
     * @param view The view that was clicked.
     */
    public void addExpense(View view) {
        ContentValues cv = new ContentValues();
        cv.put(expenc.DESCRIPTION, etDisc.getText().toString());
        cv.put(expenc.AMOUNT, edAmount.getText().toString());
        cv.put(expenc.CATEGORY, etCategory.getText().toString());
        cv.put(expenc.DATE, etDate.getText().toString());

        db = hlp.getWritableDatabase();
        if (!in.getBooleanExtra("EDIT", false)) {
            db.insert(expenc.TABLE_NAME, null, cv);
        }
        else{
            db.update(expenc.TABLE_NAME, cv, expenc.EXPENSE_ID + "=?", new String[]{String.valueOf(in.getIntExtra("ID", 0))});
        }
        db.close();

        String msg = in.getBooleanExtra("EDIT", false) ? "Expense updated successfully" : "Expense added successfully";
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        finish();
    }

    /**
     * Inflates the menu; this adds items to the action bar if it is present.
     * @param menu the options menu in which you place your items.
     * @return true for the menu to be displayed.
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        getMenuInflater().inflate(R.menu.menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    /**
     * This hook is called whenever an item in your options menu is selected.
     * @param item The menu item that was selected.
     * @return boolean Return false to allow normal menu processing to proceed, true to consume it here.
     */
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
        }


        if (intent != null) {
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
