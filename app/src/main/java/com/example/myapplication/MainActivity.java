package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {

    private TextView tvAnswer;
    private double firstNum = 0;
    private String operator = "";
    private String input = "";
    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    Button btnEqual, btnAdd, btnSub, btnMul, btnDiv, btnCls;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        tvAnswer = findViewById(R.id.textView);
        tvAnswer.setText("0");

        btn0 = findViewById(R.id.zero);
        btn1 = findViewById(R.id.one);
        btn2 = findViewById(R.id.two);
        btn3 = findViewById(R.id.three);
        btn4 = findViewById(R.id.four);
        btn5 = findViewById(R.id.five);
        btn6 = findViewById(R.id.six);
        btn7 = findViewById(R.id.seven);
        btn8 = findViewById(R.id.eight);
        btn9 = findViewById(R.id.nine);

        btnAdd = findViewById(R.id.add);
        btnSub = findViewById(R.id.sub);
        btnMul = findViewById(R.id.mul);
        btnDiv = findViewById(R.id.div);
        btnEqual = findViewById(R.id.equal);

        setButton(btn0);
        setButton(btn1);
        setButton(btn2);
        setButton(btn3);
        setButton(btn4);
        setButton(btn5);
        setButton(btn6);
        setButton(btn7);
        setButton(btn8);
        setButton(btn0);

        setOperator(btnAdd, "+");
        setOperator(btnSub, "-");
        setOperator(btnMul, "*");
        setOperator(btnDiv, "/");
        setOperator(btnEqual, "=");


        btnCls = findViewById(R.id.cls);
        btnCls.setOnClickListener(v -> {
            input = "";
            firstNum = 0;
            operator = "";
            tvAnswer.setText("0");

        });

        btnEqual.setOnClickListener(v -> {
            if (!input.isEmpty() && !operator.isEmpty()) {
                double secondNum = Double.parseDouble(input);
                double result = 0;

                switch (operator) {
                    case "+":
                        result = firstNum + secondNum;
                        break;
                    case "-":
                        result = firstNum - secondNum;
                        break;
                    case "*":
                        result = firstNum * secondNum;
                        break;
                    case "/":
                        if (secondNum != 0) {
                            result = firstNum / secondNum;
                        } else {
                            tvAnswer.setText(R.string.error);
                            input = "";
                            operator = "";
                            return;
                        }
                        break;
                }

                if (result == (long) result) {
                    tvAnswer.setText(String.valueOf((long) result));
                } else {
                    tvAnswer.setText(String.valueOf(result));
                }

                input = String.valueOf(result);
                operator = "";
            }
        });
    }

    private void setButton(Button btn) {
        btn.setOnClickListener(v -> {
            String value = btn.getText().toString();
            input += value;
            tvAnswer.setText(input);
        });
    }

    private void setOperator(Button btn, String op) {
        btn.setOnClickListener(v -> {
            if (!input.isEmpty()) {
                firstNum = Double.parseDouble(input);
                operator = op;
                input = "";
            }
        });
    }
}