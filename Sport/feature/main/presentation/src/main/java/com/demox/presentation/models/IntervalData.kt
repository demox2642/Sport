package com.demox.presentation.models

import kotlinx.serialization.Serializable

@Serializable
data class IntervalData (
    val time: Int,
    val title: String
)