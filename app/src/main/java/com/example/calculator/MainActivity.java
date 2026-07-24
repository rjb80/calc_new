package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;

    // 계산 상태
    private String currentInput = "0";   // 현재 입력 중인 숫자
    private double storedValue = 0;       // 이전 피연산자
    private String pendingOp = null;      // 대기 중인 연산자 (+, -, *, /)
    private boolean startNewInput = true; // 다음 숫자 입력 시 새로 시작할지 여부

    private final DecimalFormat df = new DecimalFormat("#.##########");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        // 숫자 버튼
        int[] digitIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };
        View.OnClickListener digitListener = v -> onDigit(((Button) v).getText().toString());
        for (int id : digitIds) {
            findViewById(id).setOnClickListener(digitListener);
        }

        findViewById(R.id.btnDot).setOnClickListener(v -> onDot());
        findViewById(R.id.btnClear).setOnClickListener(v -> onClear());
        findViewById(R.id.btnSign).setOnClickListener(v -> onSign());
        findViewById(R.id.btnPercent).setOnClickListener(v -> onPercent());

        findViewById(R.id.btnAdd).setOnClickListener(v -> onOperator("+"));
        findViewById(R.id.btnSubtract).setOnClickListener(v -> onOperator("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> onOperator("*"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> onOperator("/"));
        findViewById(R.id.btnEquals).setOnClickListener(v -> onEquals());

        updateDisplay();
    }

    private void onDigit(String d) {
        if (startNewInput) {
            currentInput = d;
            startNewInput = false;
        } else {
            if (currentInput.equals("0")) {
                currentInput = d;
            } else {
                currentInput += d;
            }
        }
        updateDisplay();
    }

    private void onDot() {
        if (startNewInput) {
            currentInput = "0.";
            startNewInput = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        updateDisplay();
    }

    private void onClear() {
        currentInput = "0";
        storedValue = 0;
        pendingOp = null;
        startNewInput = true;
        updateDisplay();
    }

    private void onSign() {
        if (currentInput.equals("0")) return;
        if (currentInput.startsWith("-")) {
            currentInput = currentInput.substring(1);
        } else {
            currentInput = "-" + currentInput;
        }
        updateDisplay();
    }

    private void onPercent() {
        double value = parse(currentInput) / 100.0;
        currentInput = format(value);
        startNewInput = true;
        updateDisplay();
    }

    private void onOperator(String op) {
        // 이미 대기 중인 연산이 있고, 새 숫자가 입력된 상태면 먼저 계산
        if (pendingOp != null && !startNewInput) {
            storedValue = compute(storedValue, parse(currentInput), pendingOp);
            currentInput = format(storedValue);
        } else {
            storedValue = parse(currentInput);
        }
        pendingOp = op;
        startNewInput = true;
        updateDisplay();
    }

    private void onEquals() {
        if (pendingOp == null) return;
        double result = compute(storedValue, parse(currentInput), pendingOp);
        currentInput = format(result);
        storedValue = result;
        pendingOp = null;
        startNewInput = true;
        updateDisplay();
    }

    private double compute(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0) return Double.NaN; // 0으로 나누기
                return a / b;
            default: return b;
        }
    }

    private double parse(String s) {
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String format(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return "오류";
        }
        return df.format(value);
    }

    private void updateDisplay() {
        tvDisplay.setText(currentInput);
    }
}
