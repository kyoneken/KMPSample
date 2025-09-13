package com.example.shared

data class UserData(
    val name: String,
    val userId: Long,
    val gender: Gender,
    val isVerified: Boolean,
    var status: UserStatus
)

enum class Gender(val value: Int) {
    MAN(0),
    WOMAN(1);

    companion object {
        fun fromInt(value: Int): Gender? {
            return Gender.entries.find { it.value == value }
        }
    }
}

// ユーザーの状態をSealed Classで表現
sealed class UserStatus {
    object Active : UserStatus()
    object Inactive : UserStatus()
    data class Suspended(val reason: String, val until: Long?) : UserStatus()
    data class Premium(val tier: String, val expiresAt: Long) : UserStatus()
    data class Trial(val daysRemaining: Int) : UserStatus()
}