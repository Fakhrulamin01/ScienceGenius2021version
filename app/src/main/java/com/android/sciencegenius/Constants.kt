package com.android.sciencegenius;


// TODO (STEP 5: Create a Constants Object.)
// START
object Constants {

    const val USER_NAME: String = "user_name"
    const val TOTAL_QUESTIONS: String = "total_question"
    const val CORRECT_ANSWERS: String = "correct_answers"

    // TODO (STEP 6: Create a list of questions using the Question data model class. And add all the flag images to the drawable folder to add it in the list.)
    // START
    fun getQuestions(): ArrayList<Question> {
        val questionsList = ArrayList<Question>()

        // 1
        val que1 = Question(
            1, "Which of the things on the list are microorganisms?",
            R.drawable.microorganism,
            "Bacteria", "Mosquito",
            "Seaweed", "yeast",1
        )

        questionsList.add(que1)

        // 2
        val que2 = Question(
            2, "Microorganisms can help make food. Which of these foods do they help to make?",
            R.drawable.icecream,
            "Cheese", "Yogurt",
            "Chocolate", "Bread", 2
        )

        questionsList.add(que2)

        // 3
        val que3 = Question(
            3, "What is the force that pulls us down to Earth and stops us floating into space?",
            R.drawable.earth,
            "Friction", "Air resistance",
            "Gravity", "Upthrust", 3
        )

        questionsList.add(que3)

        // 4
        val que4 = Question(
            4, "What do you need to be able to see a microorganism?",
            R.drawable.mata,
            "Telescope", "Binoculars",
            "Microscope", "none of the above", 3
        )

        questionsList.add(que4)

        // 5
        val que5 = Question(
            5, "what would happen if we regularly ate chocolate during dinner",
            R.drawable.coklat,
            "we will be healthier", "Our teeth will rot",
            "stomachache", "weight gain faster", 2
        )

        questionsList.add(que5)

        // 6
        val que6 = Question(
            6, "What is the force that slows down a man falling out of plane with a parachute?",
            R.drawable.six,
            "Friction", "Air resistance",
            "Gravity", "Upthrust", 2
        )

        questionsList.add(que6)

        // 7
        val que7 = Question(
            7, "which of the following does not cause competition between plants?",
            R.drawable.plant,
            "Water", "Space",
            "Air", "Sun", 3
        )

        questionsList.add(que7)

        // 8
        val que8 = Question(
            8, "Found a piece of bread left for two weeks had moldy. Which condition causes the growth of the fungus?",
            R.drawable.roti,
            "cold and damp", "dry and hot",
            "dry and cold", "hot and humid", 4
        )

        questionsList.add(que8)

        // 9
        val que9 = Question(
            9, "What is the effect of dumping waste into the river?",
            R.drawable.sungai,
            "soil erosion", "air pollution",
            "flash flood", "haze", 3
        )

        questionsList.add(que9)

        // 10
        val que10 = Question(
            10, "What are the types of microorganisms shown below?",
            R.drawable.fungi,
            "Virus", "Bacteria",
            "Fungi", "Protozoa", 3
        )

        questionsList.add(que10)

        return questionsList
    }
    // END
}
// END