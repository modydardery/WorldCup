package com.darder.worldcup.util

import com.darder.worldcup.data.domain.Match

class Parser {
    fun parse (line : String) : Match{
        val tokens = line.split(',') // list of strings
        return Match(
            year = tokens[Constants.ColumnIndex.YEAR].toInt(),
            stadium = tokens[Constants.ColumnIndex.STADIUM],
            city = tokens[Constants.ColumnIndex.CITY],
            homeTeamName = tokens[Constants.ColumnIndex.HOME_TEAM_NAME],
            awayTeamName = tokens[Constants.ColumnIndex.AWAY_TEAM_NAME],
            homeTeamGoals = tokens[Constants.ColumnIndex.HOME_TEAM_GOALS].toInt(),
            awayTeamGoals = tokens[Constants.ColumnIndex.AWAY_TEAM_GOALS].toInt(),
            refreeName = tokens[Constants.ColumnIndex.REFEREE_NAME],
        )

    }
}