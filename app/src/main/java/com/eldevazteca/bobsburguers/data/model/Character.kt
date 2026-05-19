package com.eldevazteca.bobsburguers.data.model

import com.google.gson.annotations.SerializedName

data class Character(
    val id: Int,
    val name: String,
    val image: String,
    val gender: String,
    val hair: String? = null,
    val age: String? = null,
    val occupation: String? = null,
    @SerializedName("firstEpisode")
    val firstEpisode: String,
    val voicedBy: String? = null,
    val wikiUrl: String? = null
)
