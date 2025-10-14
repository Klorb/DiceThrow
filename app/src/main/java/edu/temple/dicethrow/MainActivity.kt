package edu.temple.dicethrow

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rollButton = findViewById<Button>(R.id.rollDiceButton)
        //when manually attaching a fragment like this, you can just put rollDie() in
        //the rollButton.setOnClickListener
        //val fragment1 = DieFragment()
        supportFragmentManager
            .beginTransaction()
            .add(R.id.fragmentContainerView, DieFragment.newInstance(20))
            .commit()


        rollButton.setOnClickListener {
            (supportFragmentManager
                .findFragmentById(R.id.fragmentContainerView) as DieFragment)
                .rollDie()
        }


    }
}