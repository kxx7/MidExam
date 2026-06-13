package com.example.simplecalc;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNum1, etNum2;
    private TextView tvResult;
    private Button btnAdd, btnSub, btnDiv, btnMul;

    private double num1 = 0, num2 = 0, result = 0;
    private String operationType = "";
    private int lastClickedColor = Color.BLACK;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط عناصر واجهة المستخدم بالأكواد
        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvResult = findViewById(R.id.tvResult);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnDiv = findViewById(R.id.btnDiv);
        btnMul = findViewById(R.id.btnMul);

        // إعداد المستمعات للأزرار الأربعة
        btnAdd.setOnClickListener(v -> performCalculation("+", Color.parseColor("#4CAF50")));
        btnSub.setOnClickListener(v -> performCalculation("-", Color.parseColor("#2196F3")));
        btnDiv.setOnClickListener(v -> performCalculation("/", Color.parseColor("#FF9800")));
        btnMul.setOnClickListener(v -> performCalculation("*", Color.parseColor("#E91E63")));

        // عند الضغط على نص النتيجة يتم الانتقال للشاشة الثانية وإرسال البيانات
        tvResult.setOnClickListener(v -> {
            if (operationType.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please perform a calculation first", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("num1", num1);
            intent.putExtra("num2", num2);
            intent.putExtra("result", result);
            intent.putExtra("operation", operationType);
            startActivity(intent);
        });
    }

    private void performCalculation(String op, int color) {
        String s1 = etNum1.getText().toString().trim();
        String s2 = etNum2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        num1 = Double.parseDouble(s1);
        num2 = Double.parseDouble(s2);
        operationType = op;
        lastClickedColor = color;

        switch (op) {
            case "+": result = num1 + num2; break;
            case "-": result = num1 - num2; break;
            case "*": result = num1 * num2; break;
            case "/":
                if (num2 == 0) {
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                    return;
                }
                result = num1 / num2;
                break;
        }

        tvResult.setText(String.valueOf(result));
        tvResult.setTextColor(color);
    }

    // حفظ حالة التطبيق عند تدوير الشاشة State Management
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putDouble("num1", num1);
        outState.putDouble("num2", num2);
        outState.putDouble("result", result);
        outState.putString("operation", operationType);
        outState.putInt("color", lastClickedColor);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        num1 = savedInstanceState.getDouble("num1");
        num2 = savedInstanceState.getDouble("num2");
        result = savedInstanceState.getDouble("result");
        operationType = savedInstanceState.getString("operation");
        lastClickedColor = savedInstanceState.getInt("color");

        if (!operationType.isEmpty()) {
            tvResult.setText(String.valueOf(result));
            tvResult.setTextColor(lastClickedColor);
        }
    }
}