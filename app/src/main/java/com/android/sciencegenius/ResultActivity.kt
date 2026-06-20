package com.android.sciencegenius

import android.content.Intent
import android.media.MediaPlayer

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

import kotlinx.android.synthetic.main.activity_result.*

class ResultActivity : AppCompatActivity() {


    private lateinit var mediaPlayer: MediaPlayer
    private var pause:Boolean = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)


        if(pause){
            mediaPlayer.seekTo(mediaPlayer.currentPosition)
            mediaPlayer.start()
            pause = false
        }else {

            mediaPlayer = MediaPlayer.create(applicationContext, R.raw.epic)
            mediaPlayer.start()

        }

            val userName = intent.getStringExtra(Constants.USER_NAME)
        tv_name.text = userName

        val totalQuestions = intent.getIntExtra(Constants.TOTAL_QUESTIONS, 0)
        val correctAnswers = intent.getIntExtra(Constants.CORRECT_ANSWERS, 0)

        tv_score.text = "Your Score is $correctAnswers out of $totalQuestions."

        btn_finish.setOnClickListener {
            startActivity(Intent(this@ResultActivity, HomePage::class.java))
        }
        // END
    }
}