package com.example.calapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button b0, b1, b2, b3, b4, b5, b6, b7, b8, b9;
    Button bplus, bsub, bmul, bdiv, beql, bclear, bdot;

    EditText ET_Result;

    float v1, v2;
    String operator = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML components
        ET_Result = findViewById(R.id.ET_Result);

        b0 = findViewById(R.id.btn_0);
        b1 = findViewById(R.id.btn_1);
        b2 = findViewById(R.id.btn_2);
        b3 = findViewById(R.id.btn_3);
        b4 = findViewById(R.id.btn_4);
        b5 = findViewById(R.id.btn_5);
        b6 = findViewById(R.id.btn_6);
        b7 = findViewById(R.id.btn_7);
        b8 = findViewById(R.id.btn_8);
        b9 = findViewById(R.id.btn_9);

        bplus = findViewById(R.id.btn_plus);
        bsub = findViewById(R.id.btn_sub);
        bmul = findViewById(R.id.btn_mul);
        bdiv = findViewById(R.id.btn_div);

        beql = findViewById(R.id.btn_eql);
        bclear = findViewById(R.id.btn_clear);
        bdot = findViewById(R.id.btn_dot);

        // Number button operations
        setNumber(b0, "0");
        setNumber(b1, "1");
        setNumber(b2, "2");
        setNumber(b3, "3");
        setNumber(b4, "4");
        setNumber(b5, "5");
        setNumber(b6, "6");
        setNumber(b7, "7");
        setNumber(b8, "8");
        setNumber(b9, "9");
        setNumber(bdot, ".");

        // Arithmetic operations
        setOperator(bplus, "+");
        setOperator(bsub, "-");
        setOperator(bmul, "*");
        setOperator(bdiv, "/");

        // Equal button
        beql.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculate();
            }
        });

        // Clear button
        bclear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ET_Result.setText("");
                v1 = 0;
                v2 = 0;
                operator = "";
            }
        });
    }

    // Display entered numbers
    public void setNumber(Button btn, String value) {

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String input = ET_Result.getText().toString();

                if (value.equals(".") && input.contains(".")) {
                    return;
                }

                ET_Result.setText(input + value);
            }
        });
    }

    // Select operator
    public void setOperator(Button btn, String op) {

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String input = ET_Result.getText().toString();

                if (input.isEmpty()) {
                    return;
                }

                v1 = Float.parseFloat(input);
                operator = op;
                ET_Result.setText("");
            }
        });
    }

    // Calculate result
    public void calculate() {

        String input = ET_Result.getText().toString();

        if (input.isEmpty() || operator.isEmpty()) {
            return;
        }

        v2 = Float.parseFloat(input);

        float result = 0;

        switch (operator) {

            case "+":
                result = v1 + v2;
                break;

            case "-":
                result = v1 - v2;
                break;

            case "*":
                result = v1 * v2;
                break;

            case "/":
                if (v2 == 0) {
                    ET_Result.setText("Cannot divide by zero");
                    operator = "";
                    return;
                }

                result = v1 / v2;
                break;
        }

        // Display final answer
        if (result == (long) result) {
            ET_Result.setText(String.valueOf((long) result));
        } else {
            ET_Result.setText(String.valueOf(result));
        }

        v1 = result;
        operator = "";
    }
}
