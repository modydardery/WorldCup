package com.darder.worldcup.data.domain

data class  Match(
    val year: Int,
    val stadium : String,
    val city: String,
    val homeTeamName : String,
    val awayTeamName : String,
    var homeTeamGoals: Int,
    var awayTeamGoals: Int,
    val refreeName : String
)