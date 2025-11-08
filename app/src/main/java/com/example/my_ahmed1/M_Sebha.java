package com.example.my_ahmed1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class M_Sebha extends AppCompatActivity {
    private int counter = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_msebha);

        TextView t1 = findViewById(R.id.tv1);
        TextView t2 = findViewById(R.id.tv2);

        Button bc = findViewById(R.id.btn_count);
        Button brs = findViewById(R.id.btn_reset);
        Button bac = findViewById(R.id.btn_back1);


        bc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                counter++;
                if (counter >= 1 && counter <= 3) {
                    t1.setText(String.valueOf(counter));
                    t2.setText("سبحان الله");
                }

            else if(counter >=4&&counter <=6)

            {
                t1.setText(String.valueOf(counter));
                t2.setText("الحمد الله");
            }


                else if(counter >=7&&counter <=8)

                {
                    t1.setText(String.valueOf(counter));
                    t2.setText("الله اكبر");
                }


                else if(counter >=9&&counter <=10)

                {
                    t1.setText(String.valueOf(counter));
                    t2.setText("لا اله الا الله");
                }
                else {

                    t1.setText(String.valueOf(counter));
                    t2.setText("استمر بالتسبيح ❤️");
                }

        }
        });

        brs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){

                    counter = 0;
                    t1.setText(String.valueOf(counter));

            }
        });

        bac.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(M_Sebha.this, MainActivity.class);
                startActivity(intent);
            }

        });









    }
}