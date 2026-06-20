package com.android.sciencegenius;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class allCategories extends AppCompatActivity {


    ImageView backButton;
    Button skillButton,microButton,livingButton,forcebutton,speedbutton,eclipsebutton,constellationButton,machineButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_categories);


        backButton = (ImageView) findViewById(R.id.back_pressed);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                backtoVideo();
            }
        });

        skillButton = (Button) findViewById(R.id.skillbutton);
        skillButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gotoVideo();
            }
        });

        microButton = (Button) findViewById(R.id.microButton);
        microButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gotoVideo2();
            }
        });

        livingButton = (Button) findViewById(R.id.livingbutton);
        livingButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gotoVideo3();
            }
        });

        forcebutton = (Button) findViewById(R.id.forcebutton);
        forcebutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gotoVideo4();
            }
        });

        speedbutton = (Button) findViewById(R.id.speedbutton);
        speedbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gotoVideo5();
            }
        });

        eclipsebutton = (Button) findViewById(R.id.eclipseButton);
        eclipsebutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gotoVideo6();
            }
        });

        constellationButton = (Button) findViewById(R.id.constellationButton);
        constellationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gotoVideo7();
            }
        });
        machineButton = (Button) findViewById(R.id.machineButton);
        machineButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gotoVideo8();
            }
        });






    }
    public void backtoVideo(){
        Intent intent = new Intent(this, HomePage.class);
        startActivity(intent);
    }

    public void gotoVideo(){
        Intent intent = new Intent(this, VideoPlayer.class);
        startActivity(intent);
    }

    public void gotoVideo2(){
        Intent intent = new Intent(this, VideoPlayer2.class);
        startActivity(intent);
    }

    public void gotoVideo3(){
        Intent intent = new Intent(this, videoPlayer3.class);
        startActivity(intent);
    }
    public void gotoVideo4(){
        Intent intent = new Intent(this, VideoPlayer4.class);
        startActivity(intent);
    }
    public void gotoVideo5(){
        Intent intent = new Intent(this, VideoPlayer5.class);
        startActivity(intent);
    }
    public void gotoVideo6(){
        Intent intent = new Intent(this, videoPlayeer6.class);
        startActivity(intent);
    }
    public void gotoVideo7(){
        Intent intent = new Intent(this, videoPlayeer7.class);
        startActivity(intent);
    }
    public void gotoVideo8(){
        Intent intent = new Intent(this, videoPlayeer8.class);
        startActivity(intent);
    }
}