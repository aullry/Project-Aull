package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import com.example.projectaull.R;

public class SecondActivity2 extends AppCompatActivity {

    EditText editText;
    RadioButton radio1, radio2, radio3;
    Button buttonSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second2);

        editText = findViewById(R.id.editText);
        radio1 = findViewById(R.id.radioButton1);
        radio2 = findViewById(R.id.radioButton2);
        radio3 = findViewById(R.id.radioButton3);
        buttonSubmit = findViewById(R.id.buttonSubmit);

        // Debug Toast saat activity dimulai
        Toast.makeText(this, "Activity Loaded", Toast.LENGTH_SHORT).show();

        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Debug Toast saat tombol ditekan
                Toast.makeText(SecondActivity2.this, "Tombol Submit ditekan", Toast.LENGTH_SHORT).show();
                showText();
            }
        });
    }

    public void showText() {
        String noPhone = editText.getText().toString().trim();
        String pilihan = "";

        if (radio1.isChecked()) {
            pilihan = "Telp Rumah";
        } else if (radio2.isChecked()) {
            pilihan = "Mobile";
        } else if (radio3.isChecked()) {
            pilihan = "Telp Kantor";
        } else {
            pilihan = "Belum memilih jenis telpon";
        }

        if (noPhone.isEmpty()) {
            Toast.makeText(this, "Nomor telepon belum diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Jenis: " + pilihan + "\nNo HP: " + noPhone, Toast.LENGTH_LONG).show();
    }
}