package com.android.sciencegenius;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;


public class SecondActivity extends AppCompatActivity {

    Toolbar toolbar;
    Button btnChapter1,btnChapter2,btnChapter3,btnChapter4,btnChapter5,btnChapter6,btnChapter7,btnChapter8,btnChapter9,btnChapter10,btnChapter11,btnChapter12;
    ImageView backImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        toolbar=findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);

        btnChapter1 = (Button) findViewById(R.id.btnChapter1);
        btnChapter1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter1();
            }
        });

        btnChapter2 = (Button) findViewById(R.id.btnChapter2);
        btnChapter2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter2();
            }
        });

        btnChapter3 = (Button) findViewById(R.id.btnChapter3);
        btnChapter3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter3();
            }
        });

        btnChapter4 = (Button) findViewById(R.id.btnChapter4);
        btnChapter4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter4();
            }
        });
        btnChapter5 = (Button) findViewById(R.id.btnChapter5);
        btnChapter5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter5();
            }
        });
        btnChapter6 = (Button) findViewById(R.id.btnChapter6);
        btnChapter6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter6();
            }
        });
        btnChapter7 = (Button) findViewById(R.id.btnChapter7);
        btnChapter7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter7();
            }
        });
        btnChapter8 = (Button) findViewById(R.id.btnChapter8);
        btnChapter8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter8();
            }
        });
        btnChapter9 = (Button) findViewById(R.id.btnChapter9);
        btnChapter9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter9();
            }
        });
        btnChapter10 = (Button) findViewById(R.id.btnChapter10);
        btnChapter10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter10();
            }
        });

        btnChapter11 = (Button) findViewById(R.id.btnChapter11);
        btnChapter11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter11();
            }
        });
        btnChapter12 = (Button) findViewById(R.id.btnChapter12);
        btnChapter12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChapter12();
            }
        });

        backImage = (ImageView) findViewById(R.id.imageView7);
        backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                backtoHome();
            }
        });
    }
    public void openChapter1(){
        Intent intent = new Intent(this, chapterOne.class);
        startActivity(intent);
    }
    public void openChapter2(){
        Intent intent = new Intent(this, chapterTwo.class);
        startActivity(intent);
    }
    public void openChapter3(){
        Intent intent = new Intent(this, chapterThree.class);
        startActivity(intent);
    }
    public void openChapter4(){
        Intent intent = new Intent(this, chapterFour.class);
        startActivity(intent);
    }
    public void openChapter5(){
        Intent intent = new Intent(this, chapterFivee.class);
        startActivity(intent);
    }
    public void openChapter6(){
        Intent intent = new Intent(this, chapterSixx.class);
        startActivity(intent);
    }
    public void openChapter7(){
        Intent intent = new Intent(this, chapterSevenn.class);
        startActivity(intent);
    }
    public void openChapter8(){
        Intent intent = new Intent(this, chapterEightt.class);
        startActivity(intent);
    }
    public void openChapter9(){
        Intent intent = new Intent(this, chapterNinee.class);
        startActivity(intent);
    }
    public void openChapter10(){
        Intent intent = new Intent(this, chapterTenn.class);
        startActivity(intent);
    }
    public void openChapter11(){
        Intent intent = new Intent(this, chapterEleveen.class);
        startActivity(intent);
    }
    public void openChapter12(){
        Intent intent = new Intent(this, chapterTwelvee.class);
        startActivity(intent);
    }
    public void backtoHome(){
        Intent intent = new Intent(this, HomePage.class);
        startActivity(intent);
    }

}