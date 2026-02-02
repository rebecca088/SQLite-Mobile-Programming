package com.rebikashrestha.assignment_2;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnAddInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAddInfo = findViewById(R.id.btnAddInfo);

        btnAddInfo.setOnClickListener(v -> {
            showAddDialog();
        });
    }

    private void showAddDialog() {

        Dialog dialog = new Dialog(MainActivity.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_add_student);
        dialog.setCancelable(true);

        EditText etName = dialog.findViewById(R.id.etName);
        EditText etProgram = dialog.findViewById(R.id.etProgram);
        EditText etEmail = dialog.findViewById(R.id.etEmail);
        EditText etCode = dialog.findViewById(R.id.etCode);
        EditText etSemester = dialog.findViewById(R.id.etSemester);

        Button btnSave = dialog.findViewById(R.id.btnSave);
        DBHelper dbHelper = new DBHelper(MainActivity.this);

        Button btnViewInfo = findViewById(R.id.btnViewInfo);
        btnViewInfo.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ViewStudentsActivity.class))
        );


        btnSave.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String program = etProgram.getText().toString();
            String email = etEmail.getText().toString();
            String code = etCode.getText().toString();
            String semester = etSemester.getText().toString();

            dbHelper.insertStudent(name, program, email, code, semester);

            dialog.dismiss();
        });

        dialog.show();
    }
}
