package com.example.simplecalc;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvDisplayDetails = findViewById(R.id.tvDisplayDetails);

        // استقبال البيانات القادمة من الشاشة الأولى
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("operation")) {
            double num1 = intent.getDoubleExtra("num1", 0);
            double num2 = intent.getDoubleExtra("num2", 0);
            double result = intent.getDoubleExtra("result", 0);
            String operation = intent.getStringExtra("operation");

            // تنسيق عرض البيانات الأربعة المطلوبة
            String details = "First Number: " + num1 + "\n"
                    + "Second Number: " + num2 + "\n"
                    + "Operation Performed: [ " + operation + " ]\n"
                    + "Final Result: " + result;

            tvDisplayDetails.setText(details);
        }
    }
}