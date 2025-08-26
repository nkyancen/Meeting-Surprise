package ru.nkyancen.meetingsurprise

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val model = (if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(PROFILE_TAG, UserProfile::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(PROFILE_TAG)
        })!!

        val profileTitle = findViewById<TextView>(R.id.profileTitleText)
        val profileImage = findViewById<ImageView>(R.id.profileImage)
        val profileInfo = findViewById<TextView>(R.id.profileInfoText)
        val helloButton = findViewById<Button>(R.id.profileSayHelloButton)

        profileTitle.text = model.getFullName()
        profileImage.setImageResource(model.avatar)
        profileInfo.text = model.phrase

        helloButton.setOnClickListener {
            Toast.makeText(this, "Привет тебе ${model.name}!!!", Toast.LENGTH_SHORT).show()
        }
    }
}