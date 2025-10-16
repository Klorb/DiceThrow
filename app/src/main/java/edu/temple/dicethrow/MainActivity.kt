package edu.temple.dicethrow

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {

    private val dieViewModel: DieViewModel by lazy{
        ViewModelProvider(this)[DieViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //dieViewModel = ViewModelProvider(this)[DieViewModel::class.java]

        val rollButton = findViewById<Button>(R.id.rollDiceButton)

        //dieViewModel.dieSides = 20
        //when manually attaching a fragment like this, you can just put rollDie() in
        //the rollButton.setOnClickListener
        //val fragment1 = DieFragment()



        rollButton.setOnClickListener {
            dieViewModel.rollDie()
//            (supportFragmentManager
//                .findFragmentById(R.id.fragmentContainerView) as DieFragment)
//                .rollDie()
        }


    }
}