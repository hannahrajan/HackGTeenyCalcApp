package com.example.calcdemohackgteeny

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // get our UI elements from Layout using findViewByID<>()
        var firstNum = findViewById<EditText>(R.id.firstNum)
        var secondNum = findViewById<EditText>(R.id.secondNum)
        var answer = findViewById<TextView>(R.id.answer)

        var plus = findViewById<Button>(R.id.plus)
        var minus = findViewById<Button>(R.id.minus)
        var times = findViewById<Button>(R.id.times)
        var divides = findViewById<Button>(R.id.divides)
        var equals = findViewById<Button>(R.id.equals)

        var operation = "" // this is where we're going to store our operation name!

        // for each operation, we create a setOnClickListener{} to execute when clicked.
        // in this case, we want to change the operation name.
        // this allows the user to finalize their operation at "equals" - our code
        // automatically overrides any previous operation pressed.

        plus.setOnClickListener {
            operation = plus.id.toString()
        }

        minus.setOnClickListener {
            operation = minus.id.toString()
        }

        times.setOnClickListener {
            operation = times.id.toString()
        }

        divides.setOnClickListener {
            operation = divides.id.toString()
        }

        // here's our main logic!
        // when the user clicks the equals button, we know we need to produce an answer.
        // so, we go ahead and start our calculation after the equals button is pressed.

        equals.setOnClickListener {

            // only execute if both texts have numbers and an operation has been pressed
            if (firstNum.text != null && secondNum.text != null && operation != "") {

                var firstVal = firstNum.text.toString().toFloat() // get first value typed and cast to int
                var secondVal = secondNum.text.toString().toFloat() // get second value typed and cast to int

                var ans = 0f // the "f" tells Kotlin that we intend to store a float in answer.

                // when statements are like switch cases in Java -
                // fancy if statements that check if a variable is equal to certain values.

                // here, we're checking which operation the user pressed and executing the
                // operation itself.
                when (operation) {
                    plus.id.toString() -> ans = firstVal + secondVal
                    minus.id.toString() -> ans = firstVal - secondVal
                    times.id.toString() -> ans = firstVal * secondVal
                    divides.id.toString() -> ans = firstVal / secondVal
                }

                answer.text = ans.toString() // display the answer in our text view!!

                // reset our values for the next calculation
                operation = "" // reset operation
                firstNum.text.clear() // clear first number
                secondNum.text.clear() // clear second number
            }

        }
    }
}