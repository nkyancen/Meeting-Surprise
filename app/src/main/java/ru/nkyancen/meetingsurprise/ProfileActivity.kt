package ru.nkyancen.meetingsurprise

import android.os.Build
import android.os.Bundle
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
        })

    }
}