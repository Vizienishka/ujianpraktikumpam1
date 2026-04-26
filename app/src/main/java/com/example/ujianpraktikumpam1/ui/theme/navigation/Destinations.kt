package com.example.ujianpraktikumpam1.ui.navigation


import kotlinx.serialization.Serializable

@Serializable
object Dashboard
@Serializable
object Home

@Serializable
data class Detail(val taskId: Int)