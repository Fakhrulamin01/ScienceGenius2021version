package com.android.sciencegenius;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class chapterTwo extends AppCompatActivity {



    ImageView backImage;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chapter_two);

        backImage = (ImageView) findViewById(R.id.imageView7);
        backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                backtoHome();
            }
        });
    }

    public void backtoHome(){
        Intent intent = new Intent(this, SecondActivity.class);
        startActivity(intent);
    }


}