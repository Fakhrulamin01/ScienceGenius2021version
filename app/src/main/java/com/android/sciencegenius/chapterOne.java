package com.android.sciencegenius;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;



public class chapterOne extends AppCompatActivity {

    ImageView backImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chapter_one);

        backImage = (ImageView) findViewById(R.id.imageView7);
        backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                backtoHome();
            }
        });


    }public void backtoHome(){
        Intent intent = new Intent(this, SecondActivity.class);
        startActivity(intent);
    }

}