package com.example.ujianpraktikumpam1.model

import kotlinx.serialization.Serializable

@Serializable
data class TodoItem(
    val id: Int,
    val title: String,
    val description: String,
    var isCompleted: Boolean = false
)