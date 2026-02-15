package com.example.nofarqueen7;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText et_num;
    Button btn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        et_num = findViewById(R.id.et_num);
        btn = findViewById(R.id.btn);


    }
      public void clicked(View view){
        String input = et_num.getText().toString();

        if (!input.isEmpty()){
            int num = Integer.parseInt(input);
            if(num % 7 == 0) {
                btn.setText("BOOM!");
            }else {
                btn.setText(input);
            }
            et_num.setText("");
            }
        }
      }



