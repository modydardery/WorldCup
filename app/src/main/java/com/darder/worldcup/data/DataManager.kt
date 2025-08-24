package com.darder.worldcup.data

import com.darder.worldcup.data.domain.Match

object DataManager {
    private val matchesList = mutableListOf<Match>()
    private var matchIndex=0

    fun addMatch(match: Match){
        matchesList.add(match)
    }

    fun CurrentMatch(): Match = matchesList[matchIndex]
    fun getNextMatch() : Match{
        matchIndex++
        return matchesList[matchIndex]
    }
    fun getPrevMatch() : Match{
        matchIndex--
        return matchesList[matchIndex]
    }
}