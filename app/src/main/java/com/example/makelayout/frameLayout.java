package com.example.makelayout;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class frameLayout extends AppCompatActivity {
    ImageView i1, i2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_frame_layout);
        i1 = (ImageView) findViewById(R.id.imageView2);
        i2 = (ImageView) findViewById(R.id.imageView4);

        i1.setVisibility(View.VISIBLE);
        i2.setVisibility(View.INVISIBLE);
    }

    public void onClick(View view) {
        i1.setVisibility(View.INVISIBLE);
        i2.setVisibility(View.INVISIBLE);

        int id = view.getId();

        if (id == R.id.button1) {
            i1.setVisibility(View.VISIBLE);
        } else if (id == R.id.button2) {
            i2.setVisibility(View.VISIBLE);
        }
    }
}