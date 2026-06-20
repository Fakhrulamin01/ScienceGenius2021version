package com.android.sciencegenius;

// TODO (STEP 5: Create a Constants Object.)
// START
object Constants2 {

    const val USER_NAME: String = "user_name"
    const val TOTAL_QUESTIONS: String = "total_question"
    const val CORRECT_ANSWERS: String = "correct_answers"

    // TODO (STEP 6: Create a list of questions using the Question data model class. And add all the flag images to the drawable folder to add it in the list.)
    // START
    fun getQuestions(): ArrayList<Question> {
        val questionsList = ArrayList<Question>()

        // 1
        val que1 = Question(
            1, "What is the most important function of the blood?",
            R.drawable.blood,
            "Collects food nutrients and oxygen from the body.", "Carries food nutrients and oxygen to all parts of the body.",
            "Regulates the rise of the body temperature.", "Carries impurities to the cells.",2
        )

        questionsList.add(que1)

        // 2
        val que2 = Question(
            2, "The picture shows the three layers of the Earth. Where is it hottest?",
            R.drawable.earth,
            "Layer A", " Layer B ",
            "Layer C", "All 3 layers are the same temp.", 2
        )

        questionsList.add(que2)

        // 3
        val que3 = Question(
            3, "What layer of the earth is inferred to be liquid in form?",
            R.drawable.earth2,
            "crust", "mantle",
            "outer core", "inner core", 3
        )

        questionsList.add(que3)

        // 4
        val que4 = Question(
            4, "Why does boiling of water in a kettle overflow and spill? ",
            R.drawable.water,
            "Water increases its volume when heated.", "Water forms bubbles when heated.",
            "Water expands when heated", "Water overflow when heated.", 3
        )

        questionsList.add(que4)

        // 5
        val que5 = Question(
            5, "What can I use to measure forces?",
            R.drawable.forcemeter,
            "Telescope", "Microscope",
            "Forcemeter", "None of the above", 3
        )

        questionsList.add(que5)

        // 6
        val que6 = Question(
            6, "Who figured out the Sun was the center of the Solar System?",
            R.drawable.copernicus,
            "Galileo", "Copernicus",
            "Dalton", "Bohr", 2
        )

        questionsList.add(que6)

        // 7
        val que7 = Question(
            7, "What is the breaking of white light into all the colors of the visible spectrum?",
            R.drawable.light,
            "Diffraction", "Refraction",
            "Reflection", "Spectrum", 1
        )

        questionsList.add(que7)

        // 8
        val que8 = Question(
            8, "What is the hot, molten rock under the surface of the earth called?",
            R.drawable.earth,
            "Sedimentary rock", "Lava",
            "Plate tectonics", "Magma", 4
        )

        questionsList.add(que8)

        // 9
        val que9 = Question(
            9, "An empty bowl of noodles resting on a corner of the table has which type of energy?",
            R.drawable.bowl,
            "Potential energy", "Kinetic energy",
            "Chemical energy", "None of the above", 1
        )

        questionsList.add(que9)

        // 10
        val que10 = Question(
            10, "What is the center of an atom called?",
            R.drawable.atom,
            "Electron", "Proton",
            "Neutron", "Nucleus", 4
        )

        questionsList.add(que10)

        return questionsList
    }
    // END
}
// END