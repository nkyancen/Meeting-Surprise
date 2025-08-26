package ru.nkyancen.meetingsurprise

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

const val PROFILE_TAG = "Profile"

@Parcelize
data class UserProfile(
    val name: String,
    val surname: String,
    val avatar: Int,
    val phrase: String
) : Parcelable {
    fun getFullName() = "${this.name} ${this.surname}"
}
