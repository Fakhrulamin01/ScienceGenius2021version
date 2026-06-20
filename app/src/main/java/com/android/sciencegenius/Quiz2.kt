package com.android.sciencegenius

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.android.synthetic.main.activity_quiz2.*
import kotlinx.android.synthetic.main.activity_quiz2.btn_start2


class Quiz2 : AppCompatActivity() {


    /**
     * This function is auto created by Android when the Activity Class is created.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        //This call the parent constructor
        super.onCreate(savedInstanceState)
        // This is used to align the xml view to this class
        setContentView(R.layout.activity_quiz2)


        btn_start2.setOnClickListener {

            if (et_names.text.toString().isEmpty()) {

                Toast.makeText(this@Quiz2, "Please enter your name", Toast.LENGTH_SHORT)
                        .show()
            } else {

                val intent = Intent(this@Quiz2, QuizQuestionsActivity2::class.java)
                // TODO (STEP 2: Pass the name through intent using the constant variable which we have created.)
                // START
                intent.putExtra(Constants.USER_NAME, et_names.text.toString())
                // END
                startActivity(intent)
                finish()
            }
        }
    }
}