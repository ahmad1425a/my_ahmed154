package com.example.my_ahmed1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class M_Calculator extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mcalculator);

        EditText ed1 = findViewById(R.id.ed1);
        EditText ed2 = findViewById(R.id.ed2);
        TextView te1 = findViewById(R.id.te1);
        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);
        Button btn4 = findViewById(R.id.btn4);
        Button back = findViewById(R.id.back01);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String num1 = ed1.getText().toString();
                String num2 = ed2.getText().toString();
                if (!num1.isEmpty() && !num2.isEmpty()) {
                    Double n1 = Double.parseDouble(num1);
                    Double n2 = Double.parseDouble(num2);
                    Double result = n1 + n2;
                    te1.setText("النتيجه" + result);
                    //Toast.makeText(M_Calculator.this,"النتيجه" + result,Toast.LENGTH_LONG).show();
                    /*
                    AlertDialog.Builder builder = new AlertDialog.Builder(M_Calculator.this);
                    builder.setMessage(  "النتيجه" + result);
                    builder.show();
                    */
                }
                else {
                    te1.setText("لم تقم باي عملية");
                }

                btn2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (!num1.isEmpty() && !num2.isEmpty()) {
                            Double n1 = Double.parseDouble(num1);
                            Double n2 = Double.parseDouble(num2);
                            Double result = n1 - n2;
                            //te1.setText("النتيجه" + result);
                            Toast.makeText(M_Calculator.this,"النتيجه" + result,Toast.LENGTH_LONG).show();
                    /*
                    AlertDialog.Builder builder = new AlertDialog.Builder(M_Calculator.this);
                    builder.setMessage(  "النتيجه" + result);
                    builder.show();
                    */
                        }
                        else {
                            te1.setText("لم تقم باي عملية");
                        }
                    }
                });



                btn3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (!num1.isEmpty() && !num2.isEmpty()) {
                            Double n1 = Double.parseDouble(num1);
                            Double n2 = Double.parseDouble(num2);
                            Double result = n1 * n2;
                           //te1.setText("النتيجه" + result);
                            //Toast.makeText(M_Calculator.this,"النتيجه" + result,Toast.LENGTH_LONG).show();

                    AlertDialog.Builder builder = new AlertDialog.Builder(M_Calculator.this);
                    builder.setMessage(  "النتيجه" + result);
                    builder.show();

                        }
                        else {
                            te1.setText("لم تقم باي عملية");
                        }
                    }
                });



            back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(M_Calculator.this,MainActivity.class);
                    startActivity(intent);
                }
            });
























            btn4.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ed1.setText("");
                    ed2.setText("");
                    te1.setText("");
                    Toast.makeText(M_Calculator.this, "تم مسح القيم", Toast.LENGTH_SHORT).show();
                }
            });

            }
        });

    }
}