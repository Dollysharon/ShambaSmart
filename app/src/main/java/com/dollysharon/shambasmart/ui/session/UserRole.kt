package com.dollysharon.shambasmart.ui.session


enum class UserRole { BUYER, SELLER, BOTH }

fun String?.toUserRole(): UserRole = when (this?.uppercase()) {
    "SELLER" -> UserRole.SELLER
    "BOTH"   -> UserRole.BOTH
    else     -> UserRole.BUYER
}

fun UserRole.canBuyer()  = this == UserRole.BUYER  || this == UserRole.BOTH
fun UserRole.canSeller() = this == UserRole.SELLER || this == UserRole.BOTH
