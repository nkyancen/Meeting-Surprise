package ru.nkyancen.meetingsurprise

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random


class MainActivity : AppCompatActivity() {

    val profilers = listOf<UserProfile>(
        UserProfile(
            "Ксения",
            "Мишукова",
            R.drawable.avatar_image_ksenia,
            "Люблю Android и кофе"
        ),

        UserProfile(
            "Никита",
            "Янцен",
            R.drawable.avatar_image_nik,
            "Science it`s like magic but real"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val kseniaButton = findViewById<Button>(R.id.buttonKsenia)
        val nikitaButton = findViewById<Button>(R.id.buttonNikita)
        val randomButton = findViewById<Button>(R.id.buttonRandom)

        kseniaButton.text = profilers[0].getFullName()
        nikitaButton.text = profilers[1].getFullName()

        kseniaButton.setOnClickListener {
            startProfile(0)
        }

        nikitaButton.setOnClickListener {
            startProfile(1)
        }

        randomButton.setOnClickListener {
            startProfile(Random.nextInt(profilers.size))
        }
    }

    private fun startProfile(index: Int) {
        Toast.makeText(this, "Привет, ${profilers[index].name}", Toast.LENGTH_SHORT).show()
        val intent = Intent(this, ProfileActivity::class.java)
        intent.putExtra(PROFILE_TAG, profilers[index])
        startActivity(intent)
    }
}