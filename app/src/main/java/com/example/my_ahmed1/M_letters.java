package com.example.my_ahmed1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class M_letters extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mletters);
        Button b121 = findViewById(R.id.letter_btn);

        Button b2 = findViewById(R.id.numper_btn);
        Button b3 = findViewById(R.id.quran_btn);

        b121.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(M_letters.this, letters.class);
                startActivity(intent);
            }
        });
        /*
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, labs.class);
                startActivity(intent);
            }
        });
*/







    }
}