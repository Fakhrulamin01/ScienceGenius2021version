package com.android.sciencegenius;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AbsoluteLayout;
import android.widget.ImageView;
import android.widget.ScrollView;

import com.google.android.gms.auth.api.signin.GoogleSignInClient;

public class HomePage extends AppCompatActivity {

    private Toolbar toolbar;
    private CardView ChapterListView;
    private ImageView feedback,videoScience,askHelp,introView,quizGenius;
    Animation rotateAnimation;
    ImageView imageView;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_page);

        ScrollView scrollView = findViewById(R.id.scrollhome);
        AnimationDrawable animationDrawable = (AnimationDrawable) scrollView.getBackground();
        animationDrawable.setEnterFadeDuration(2500);
        animationDrawable.setExitFadeDuration(5000);
        animationDrawable.start();

        toolbar=findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);

        imageView=(ImageView)findViewById(R.id.imageViewHome);

        rotateAnimation();

        ChapterListView = (CardView) findViewById(R.id.ChapterListView);
        ChapterListView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                openChapterList();
            }
        });


        introView = (ImageView) findViewById(R.id.introView);
        introView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                openIntroPage();
            }
        });

        videoScience= (ImageView) findViewById(R.id.videoScience);
        videoScience.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                openVideoPage();
            }
        });

        askHelp= (ImageView) findViewById(R.id.askHelp);
        askHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                openHelpPage();
            }
        });

        quizGenius= (ImageView) findViewById(R.id.quizGenius);
        quizGenius.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                openQuizGenius();
            }
        });

        feedback = (ImageView) findViewById(R.id.feedbackView);
        feedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent myLink = new Intent(Intent.ACTION_VIEW);
                myLink.setData(Uri.parse("https://docs.google.com/forms/d/e/1FAIpQLScGWyRzR0YNA1tAjPDWqp83yO-U1HAuthTFWYBAxIjVpP9Rnw/viewform?usp=sf_link"));
                startActivity(myLink);
            }
        });

        mediaPlayer = MediaPlayer.create(HomePage.this,R.raw.calmer);
        mediaPlayer.setLooping(true);
        mediaPlayer.start();


    }


    @Override
    protected void onResume(){

        super.onResume();
        mediaPlayer.start();
    }

    @Override
    protected void onPause(){

        super.onPause();
        mediaPlayer.pause();
    }
    @Override
    protected void onDestroy(){

        super.onDestroy();
        mediaPlayer.stop();
        mediaPlayer.release();

    }



    public void openChapterList(){
        Intent intent = new Intent(this, SecondActivity.class);
        startActivity(intent);
    }


    public void openVideoPage(){
        Intent intent = new Intent(this, allCategories.class);
        startActivity(intent);
    }

    public void openHelpPage(){
        Intent intent = new Intent(this, askHelp.class);
        startActivity(intent);
    }

    public void  openQuizGenius(){
        Intent intent = new Intent(this, Quiz.class);
        startActivity(intent);
    }
    public void openIntroPage(){
        Intent intent = new Intent(this, introPage.class);
        startActivity(intent);
    }
    private void rotateAnimation() {

        rotateAnimation= AnimationUtils.loadAnimation(this,R.anim.fade);
        imageView.startAnimation(rotateAnimation);

    }


}
