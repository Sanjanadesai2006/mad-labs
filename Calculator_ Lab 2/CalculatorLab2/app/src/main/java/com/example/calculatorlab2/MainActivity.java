package com.example.calculatorlab2;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import java.math.BigDecimal;
import java.math.MathContext;

public class MainActivity extends Activity {
    private EditText display;
    private BigDecimal first = null;
    private String operation = null;
    private boolean startNew = false;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        display = findViewById(R.id.ET_Result);
        int[] digitIds = {R.id.btn_zero,R.id.btn_one,R.id.btn_two,R.id.btn_three,R.id.btn_four,
                R.id.btn_five,R.id.btn_six,R.id.btn_seven,R.id.btn_eight,R.id.btn_nine};
        for (int n=0; n<digitIds.length; n++) {
            final String digit = Integer.toString(n);
            findViewById(digitIds[n]).setOnClickListener(v -> append(digit));
        }
        findViewById(R.id.btn_dot).setOnClickListener(v -> {
            String current = startNew ? "" : display.getText().toString();
            if (!current.contains(".")) append(current.isEmpty() ? "0." : ".");
        });
        findViewById(R.id.btn_plus).setOnClickListener(v -> choose("+"));
        findViewById(R.id.btn_minus).setOnClickListener(v -> choose("-"));
        findViewById(R.id.btn_multi).setOnClickListener(v -> choose("*"));
        findViewById(R.id.btn_divide).setOnClickListener(v -> choose("/"));
        findViewById(R.id.btn_eql).setOnClickListener(v -> calculate());
        findViewById(R.id.btn_clear).setOnClickListener(v -> {
            first = null; operation = null; startNew = false; display.setText("");
        });
    }
    private void append(String value) {
        String current = startNew ? "" : display.getText().toString();
        if (current.equals("Error") || current.equals("Cannot divide by zero")) current = "";
        display.setText(current + value);
        display.setSelection(display.length());
        startNew = false;
    }
    private void choose(String op) {
        try {
            String text = display.getText().toString().trim();
            if (text.isEmpty()) return;
            first = new BigDecimal(text);
            operation = op;
            startNew = true;
        } catch (NumberFormatException ignored) { display.setText("Error"); startNew = true; }
    }
    private void calculate() {
        if (first == null || operation == null) return;
        try {
            String text = display.getText().toString().trim();
            if (text.isEmpty() || startNew) return;
            BigDecimal second = new BigDecimal(text);
            BigDecimal result;
            switch (operation) {
                case "+": result = first.add(second); break;
                case "-": result = first.subtract(second); break;
                case "*": result = first.multiply(second); break;
                default:
                    if (second.compareTo(BigDecimal.ZERO) == 0) {
                        display.setText("Cannot divide by zero"); first = null; operation = null; startNew = true; return;
                    }
                    result = first.divide(second, MathContext.DECIMAL64);
            }
            display.setText(result.stripTrailingZeros().toPlainString());
        } catch (NumberFormatException ex) { display.setText("Error"); }
        first = null; operation = null; startNew = true;
    }
}
