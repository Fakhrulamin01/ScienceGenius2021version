package com.android.sciencegenius;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;


public class VideoPlayer extends AppCompatActivity {

    ImageView scienceskillBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);


        scienceskillBack = (ImageView) findViewById(R.id.scienceskillBack);
        scienceskillBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                backtoHome();
            }
        });
    }

    public void backtoHome(){
        Intent intent = new Intent(this, allCategories.class);
        startActivity(intent);
    }
}