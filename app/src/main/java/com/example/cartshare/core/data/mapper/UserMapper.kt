package com.example.cartshare.core.data.mapper

import com.example.cartshare.core.data.model.UserDto
import com.example.cartshare.core.domain.model.User

fun UserDto.toUser(): User {
    return User(
        id = id,
        name = name,
        photoUrl = photoUrl,
        email = email,
        fcmToken = fcmToken,
        friendsIds = friendsIds,
    )
}

fun User.toUserDto(): UserDto {
    return UserDto(
        id = id,
        name = name,
        photoUrl = photoUrl,
        email = email,
        fcmToken = fcmToken,
        friendsIds = friendsIds,
    )
}
