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

public class letters extends AppCompatActivity {
    int index = 0;
    String[] letters = {"أ","ب","ت","ث"};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_letters);


            TextView t = findViewById(R.id.t1);
            Button b0 = findViewById(R.id.next_btn);

            Button b111 = findViewById(R.id.back_btn);
            b111.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(letters.this,MainActivity.class);
                    startActivity(intent);
                }
                ;
            });
            b0.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (index < letters.length-1){
                        index++;
                    }
                    else {
                        index = 0;
                    }

                    t.setText(letters[index]);

                }
            });






    }
}