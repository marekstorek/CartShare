package com.example.cartshare.features.auth.data.mapper

import com.example.cartshare.features.auth.data.model.UserDto
import com.example.cartshare.features.auth.domain.model.User

fun UserDto.toUser(): User {
    return User(
        id = id,
        firstName = firstName,
        lastName = lastName,
        photoUrl = photoUrl,
        email = email,
        fcmToken = fcmToken,
        friendsIds = friendsIds,
    )
}

fun User.toUserDto(): UserDto {
    return UserDto(
        id = id,
        firstName = firstName,
        lastName = lastName,
        photoUrl = photoUrl,
        email = email,
        fcmToken = fcmToken,
        friendsIds = friendsIds,
    )
}
