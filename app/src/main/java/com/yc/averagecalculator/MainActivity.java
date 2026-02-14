package com.yc.averagecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText Prelims, Midterms, Prefinals, Finals;
    Button compute, clear;
    TextView grade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Prelims = findViewById(R.id.input_prelims);
        Midterms = findViewById(R.id.input_midterms);
        Prefinals = findViewById(R.id.input_prefinals);
        Finals = findViewById(R.id.input_finals);

        compute = findViewById(R.id.btnCompute);
        clear = findViewById(R.id.btnClear);

        grade = findViewById(R.id.AverageGrade);

        grade.setText("Average: 0.00");

        compute.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CalculateGrade();
            }
        });


        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear();
            }
        });
    }
    private void CalculateGrade()
    {
        String pre = Prelims.getText().toString();
        String mid = Midterms.getText().toString();
        String pref = Prefinals.getText().toString();
        String finals = Finals.getText().toString();

        if (pre.isEmpty() || mid.isEmpty() || pref.isEmpty() || finals.isEmpty()) {
            Toast.makeText(MainActivity.this, "Please enter all scores", Toast.LENGTH_SHORT).show();

            return;
        }

        try {
            double elim = Double.parseDouble(pre);
            double mterm = Double.parseDouble(mid);
            double fine = Double.parseDouble(pref);
            double nals = Double.parseDouble(finals);
            double average = (elim + mterm + fine + nals) / 4.0;
            grade.setText(String.format("Average: %.2f", average));
        }
        catch (NumberFormatException e) {
            Toast.makeText(MainActivity.this, "Invalid input. Please enter numbers.", Toast.LENGTH_SHORT).show();
        }
    }
    private void clear() {

        Prelims.setText("");
        Midterms.setText("");
        Prefinals.setText("");
        Finals.setText("");



        grade.setText("Average: 0.00");


    }
}
