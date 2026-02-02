package com.rebikashrestha.assignment_2;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ViewStudentsActivity extends AppCompatActivity {

    ListView listView;
    DBHelper dbHelper;
    ArrayList<String> studentList = new ArrayList<>();
    ArrayList<Integer> idList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_students);

        listView = findViewById(R.id.listView);
        dbHelper = new DBHelper(this);

        loadStudents();

        // Delete on long press
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            showDeleteDialog(position);
            return true;
        });
    }

    private void loadStudents() {
        Cursor cursor = dbHelper.getAllStudents();
        studentList.clear();
        idList.clear();

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String name = cursor.getString(1);
            String program = cursor.getString(2);
            String semester = cursor.getString(5);

            studentList.add(name + " | " + program + " | Sem " + semester);
            idList.add(id);
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1,
                        studentList);

        listView.setAdapter(adapter);
    }

    private void showDeleteDialog(int position) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Student")
                .setMessage("Are you sure?")
                .setPositiveButton("Delete", (d, w) -> {
                    dbHelper.deleteStudent(idList.get(position));
                    loadStudents();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}