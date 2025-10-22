package com.example.database_if;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.*;
import android.view.View;

public class MainActivity extends AppCompatActivity {


    EditText edtHo, edtTen, edtLop;
    Button btnSave, btnShow;
    DatabaseHelper dbHelper;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //Khoi tao database
        dbHelper = new DatabaseHelper(this);

        //Anh xa
        edtHo = findViewById(R.id.edtHo);
        edtTen = findViewById(R.id.edtTen);
        edtLop = findViewById(R.id.edtLop);
        btnSave = findViewById(R.id.btnSave);
        btnShow = findViewById(R.id.btnShow);


        // xử lý sự kiện click nút save
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveStudentInfo();
            }




        });
        //Xử lý sự kiện nút show
        btnShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showStudentInfo();
            }
        });
    }
    private void showStudentInfo(){
        String studentInfo = dbHelper.getAllStudentsAsString();
        Toast.makeText(this, studentInfo, Toast.LENGTH_LONG).show();
        Toast.makeText(this, "Hiển thị thành công!", Toast.LENGTH_SHORT).show();
    }

    private void saveStudentInfo() {

        String ho = edtHo.getText().toString().trim();
        String ten = edtTen.getText().toString().trim();
        String lop = edtLop.getText().toString().trim();

        if (ho.isEmpty() || ten.isEmpty() || lop.isEmpty()) {
            Toast.makeText(this, "Vui lòng điền đầy đủ thông tin!",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        long result = dbHelper.addSinhVien(ho, ten, lop);

        if (result != -1) {
            Toast.makeText(this, "Lưu thành công!", Toast.LENGTH_SHORT).show();
            clearInputs();
        } else {
            Toast.makeText(this, "Lưu thất bại!", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearInputs() {
        edtHo.setText("");
        edtTen.setText("");
        edtLop.setText("");
        edtHo.requestFocus();

    }

    @Override
    protected void onDestroy(){
        dbHelper.close();
        super.onDestroy();
    }



}

