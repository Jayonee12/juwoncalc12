package com.juwnil.juwoncalc;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView input;
    TextView output;

    Button btnclear, btnbracketleft, btnbracketright, btndiv;
    Button btn7, btn8, btn9, btnmul;
    Button btn4, btn5, btn6, btnsub;
    Button btn1, btn2, btn3, btnadd;
    Button btn0, btndot, btnback, btnequals;
    Button btncos, btnsin, btntan, btnper;

    double numEnter1 = 0;
    double numEnter2 = 0;
    double result = 0;

    String operator = "";

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnclear = findViewById(R.id.button_clear);
        btnbracketleft = findViewById(R.id.button_bracket_left);
        btnbracketright = findViewById(R.id.button_bracket_right);
        btndiv = findViewById(R.id.button_div);
        btn7 = findViewById(R.id.button_7);
        btn8 = findViewById(R.id.button_8);
        btn9 = findViewById(R.id.button_9);
        btnmul = findViewById(R.id.button_mul);
        btn4 = findViewById(R.id.button_4);
        btn5 = findViewById(R.id.button_5);
        btn6 = findViewById(R.id.button_6);
        btnsub = findViewById(R.id.button_sub);
        btn1 = findViewById(R.id.button_1);
        btn2 = findViewById(R.id.button_2);
        btn3 = findViewById(R.id.button_3);
        btnadd = findViewById(R.id.button_add);
        btn0 = findViewById(R.id.button_0);
        btndot = findViewById(R.id.button_dot);
        btnback = findViewById(R.id.button_back);
        btnequals = findViewById(R.id.button_equals);
        btncos = findViewById(R.id.button_cos);
        btntan = findViewById(R.id.button_tan);
        btnsin = findViewById(R.id.button_sin);
        btnper = findViewById(R.id.button_percent);

        input = findViewById(R.id.input);
        output = findViewById(R.id.output);

        View.OnClickListener numberListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Button button = (Button) v;
                input.append(button.getText().toString());
            }
        };
        btnback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = input.getText().toString();

                if (!currentText.isEmpty()) {
                    String newText = currentText.substring(0, currentText.length() - 1);
                    input.setText(newText);
                }
            }
            
        });
        btn7.setOnClickListener(numberListener);
        btn8.setOnClickListener(numberListener);
        btn9.setOnClickListener(numberListener);
        btn4.setOnClickListener(numberListener);
        btn5.setOnClickListener(numberListener);
        btn6.setOnClickListener(numberListener);
        btn1.setOnClickListener(numberListener);
        btn2.setOnClickListener(numberListener);
        btn3.setOnClickListener(numberListener);
        btn0.setOnClickListener(numberListener);

        btncos.setOnClickListener(v -> input.append("cos("));
        btnsin.setOnClickListener(v -> input.append("sin("));
        btntan.setOnClickListener(v -> input.append("tan("));


        btndot.setOnClickListener(v -> input.append("."));
        btnbracketleft.setOnClickListener(v -> input.append("("));
        btnbracketright.setOnClickListener(v -> input.append(")"));
        btnper.setOnClickListener(v -> input.append("%"));

        btnclear.setOnClickListener(v -> {
            input.setText("");
            output.setText("");
            numEnter1 = 0;
            numEnter2 = 0;
            result = 0;
            operator = "";
        });

        btnadd.setOnClickListener(v -> input.append("+"));
        btnsub.setOnClickListener(v -> input.append("-"));
        btnmul.setOnClickListener(v -> input.append("×"));
        btndiv.setOnClickListener(v -> input.append("÷"));

        btnequals.setOnClickListener(v -> {
            String expression = input.getText().toString().replace(" ",
                    "").toLowerCase();

            if (expression.isEmpty()) return;

            expression = expression.replaceAll("(\\d+)\\(", "$1x(");
            expression = expression.replaceAll("\\)(\\d+)", ")x$1");

            try {
                while (expression.contains("%")) {
                    int index = expression.indexOf("%");
                    int start = index - 1;
                    while (start >= 0 && (Character.isDigit(expression.charAt(start)) ||
                            expression.charAt(start) == '.')) {
                        start--;
                    }
                    start++;
                    String numStr = expression.substring(start, index);
                    double value = Double.parseDouble(numStr) / 100.0;
                    expression = expression.substring(0,
                            start) + value + expression.substring(index + 1);
                }

                while (expression.contains("sin(")) {
                    int start = expression.indexOf("sin(") + 4;
                    int end = expression.indexOf(")", start);
                    if (end == -1) {
                        end = start;
                        while (end < expression.length() && (Character.isDigit
                                (expression.charAt(end)) || expression.charAt(end) == '.')) {
                            end++;
                        }
                    }
                    String innerNum = expression.substring(start, end);
                    double value = Math.sin(Math.toRadians(Double.parseDouble(innerNum)));

                    String targetToReplace = expression.substring(expression.indexOf("sin("), end);
                    if (targetToReplace.endsWith(")")) {
                        expression = expression.replace(targetToReplace, String.valueOf(value));
                    } else {
                        expression = expression.replace(targetToReplace, String.valueOf(value));
                    }
                }

                while (expression.contains("cos(")) {
                    int start = expression.indexOf("cos(") + 4;
                    int end = expression.indexOf(")", start);
                    if (end == -1) {
                        end = start;
                        while (end < expression.length() && (Character.isDigit
                                (expression.charAt(end)) || expression.charAt(end) == '.')) {
                            end++;
                        }
                    }
                    String innerNum = expression.substring(start, end);
                    double value = Math.cos(Math.toRadians(Double.parseDouble(innerNum)));

                    String targetToReplace = expression.substring(expression.indexOf("cos("), end);
                    expression = expression.replace(targetToReplace, String.valueOf(value));
                }

                while (expression.contains("tan(")) {
                    int start = expression.indexOf("tan(") + 4;
                    int end = expression.indexOf(")", start);
                    if (end == -1) {
                        end = start;
                        while (end < expression.length() && (Character.isDigit
                                (expression.charAt(end)) || expression.charAt(end) == '.')) {
                            end++;
                        }
                    }
                    String innerNum = expression.substring(start, end);
                    double value = Math.tan(Math.toRadians(Double.parseDouble(innerNum)));

                    String targetToReplace = expression.substring(expression.indexOf("tan("), end);
                    expression = expression.replace(targetToReplace, String.valueOf(value));
                }

                expression = expression.replace("(", "").replace(")",
                        "");

                java.util.StringTokenizer tokens = new java.util.StringTokenizer(expression,
                        "+-×÷", true);
                double finalResult = 0;
                String currentOp = "+";

                while (tokens.hasMoreTokens()) {
                    String token = tokens.nextToken();

                    if (token.equals("+") ||  token.equals("-") ||
                            token.equals("×") || token.equals("÷")) {
                        currentOp = token;
                    } else {
                        double currentNum = Double.parseDouble(token);
                        switch (currentOp) {
                            case "+": finalResult += currentNum; break;
                            case "-": finalResult -= currentNum; break;
                            case "×": finalResult *= currentNum; break;
                            case "÷":
                                if (currentNum != 0) finalResult /= currentNum;
                                else { output.setText("Error: Div by 0"); return; }
                                break;
                        }
                    }
                }

                output.setText(String.valueOf(finalResult));
                input.setText(String.valueOf(finalResult));

            } catch (Exception e) {
                output.setText("Error");
            }
        });
    }

    private void setOperator(String op) {
        String value = input.getText().toString();
        if (!value.isEmpty()) {
            try {
                String cleanValue = value.replaceAll("[()]", "");
                if (!cleanValue.isEmpty()) {
                    numEnter1 = Double.parseDouble(cleanValue);
                    operator = op;
                    input.setText("");
                }
            } catch (NumberFormatException e) {
            }
        }
    }
}