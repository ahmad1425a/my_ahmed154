package com.example.my_ahmed1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class M_Spinner extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mspinner);


        Spinner sp1 = findViewById(R.id.spi_1);
        ArrayList<String> student1 = new ArrayList<>();
        student1.add("ahmed");
        student1.add("nasir");
        student1.add("hamad");
        student1.add("Bander");
        ArrayAdapter<String> ad1 = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, student1);
        sp1.setAdapter(ad1);

        /*

        //-----------------------------------------

        ListView sp2 = findViewById(R.id.L1);
        ArrayList<String> student2 = new ArrayList<>();
        student2.add("ahmed");
        student2.add("nasir");
        student2.add("hamad");
        student2.add("Bander");
        ArrayAdapter<String> ad2 = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,student2);
        sp2.setAdapter(ad2);

        //----------------------------------------


        GridView sp3 = findViewById(R.id.G1);
        ArrayList<String> student3 = new ArrayList<>();
        student3.add("ahmed");
        student3.add("nasir");
        student3.add("hamad");
        student3.add("Bander");
        ArrayAdapter<String> ad3 = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,student3);
        sp3.setAdapter(ad3);

        */

        Button b1 = findViewById(R.id.back_btn1);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(M_Spinner.this, MainActivity.class);
                startActivity(intent);
            }

        });
    }
}