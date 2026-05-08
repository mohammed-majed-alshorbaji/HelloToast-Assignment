package com.example.ahellotoast;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private int mCount = 0;
    private TextView mShowCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        mShowCount = findViewById(R.id.textView);
        if (savedInstanceState != null) {
            mCount = savedInstanceState.getInt("count_value");
            if (mShowCount != null) {
                mShowCount.setText(String.valueOf(mCount));
            }
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void countUp(View view) {
        mCount++; // زود العداد واحد
        if (mShowCount != null) {
            mShowCount.setText(Integer.toString(mCount)); // اعرض الرقم الجديد
        }
    }
    public void showToast(View view) {
        Toast.makeText(this, "Hello Toast!", Toast.LENGTH_SHORT).show();
    }
    public void showZero(View view) {
        mCount = 0; // بصفر العداد
        if (mShowCount != null) {
            mShowCount.setText(String.valueOf(mCount)); // بحدث الشاشة لصفر
        }
    }
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("count_value", mCount);
    }
}