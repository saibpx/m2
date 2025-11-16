package com.example.project2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView result;
    private String currentNumber = "";
    private String leftOperand = "";
    private String rightOperand = "";
    private char operator = ' ';

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        result = findViewById(R.id.result);

        findViewById(R.id.button_0).setOnClickListener(this);
        findViewById(R.id.button_1).setOnClickListener(this);
        findViewById(R.id.button_2).setOnClickListener(this);
        findViewById(R.id.button_3).setOnClickListener(this);
        findViewById(R.id.button_4).setOnClickListener(this);
        findViewById(R.id.button_5).setOnClickListener(this);
        findViewById(R.id.button_6).setOnClickListener(this);
        findViewById(R.id.button_7).setOnClickListener(this);
        findViewById(R.id.button_8).setOnClickListener(this);
        findViewById(R.id.button_9).setOnClickListener(this);
        findViewById(R.id.button_dot).setOnClickListener(this);
        findViewById(R.id.button_add).setOnClickListener(this);
        findViewById(R.id.button_subtract).setOnClickListener(this);
        findViewById(R.id.button_multiply).setOnClickListener(this);
        findViewById(R.id.button_divide).setOnClickListener(this);
        findViewById(R.id.button_clear).setOnClickListener(this);
        findViewById(R.id.button_equals).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        Button button = (Button) v;
        String buttonText = button.getText().toString();

        if (id == R.id.button_clear) {
            clear();
        } else if (id == R.id.button_equals) {
            calculate();
        } else if (id == R.id.button_add || id == R.id.button_subtract || id == R.id.button_multiply || id == R.id.button_divide) {
            handleOperator(buttonText.charAt(0));
        } else {
            appendNumber(buttonText);
        }
    }

    private void appendNumber(String number) {
        currentNumber += number;
        updateResult();
    }

    private void handleOperator(char op) {
        if (currentNumber.isEmpty()) {
            return;
        }
        leftOperand = currentNumber;
        currentNumber = "";
        operator = op;
    }

    private void calculate() {
        if (leftOperand.isEmpty() || currentNumber.isEmpty()) {
            return;
        }
        rightOperand = currentNumber;
        double left = Double.parseDouble(leftOperand);
        double right = Double.parseDouble(rightOperand);
        double res = 0;

        switch (operator) {
            case '+':
                res = left + right;
                break;
            case '-':
                res = left - right;
                break;
            case '*':
                res = left * right;
                break;
            case '/':
                if (right == 0) {
                    result.setText("Error");
                    return;
                }
                res = left / right;
                break;
        }
        currentNumber = String.valueOf(res);
        leftOperand = "";
        rightOperand = "";
        operator = ' ';
        updateResult();
    }

    private void clear() {
        currentNumber = "";
        leftOperand = "";
        rightOperand = "";
        operator = ' ';
        updateResult();
    }

    private void updateResult() {
        result.setText(currentNumber);
    }
}
