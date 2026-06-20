package com.android.sciencegenius;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

public class askHelp extends AppCompatActivity {


    private ImageButton buttonHelp,buttonHelp2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ask_help);

        buttonHelp = (ImageButton) findViewById(R.id.buttonHelp);
        buttonHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent myLink = new Intent(Intent.ACTION_VIEW);
                myLink.setData(Uri.parse("https://wa.link/juwdng"));
                startActivity(myLink);
            }
        });

        buttonHelp2 = (ImageButton) findViewById(R.id.buttonHelp2);
        buttonHelp2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent myLink = new Intent(Intent.ACTION_VIEW);
                myLink.setData(Uri.parse("https://t.me/mrymmhmd96"));
                startActivity(myLink);
            }
        });
    }
}