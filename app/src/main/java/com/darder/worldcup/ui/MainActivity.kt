package com.darder.worldcup.ui


import android.view.LayoutInflater
import com.darder.worldcup.data.DataManager
import com.darder.worldcup.data.domain.Match
import com.darder.worldcup.databinding.ActivityMainBinding
import com.darder.worldcup.util.Parser
import java.io.BufferedReader
import java.io.InputStreamReader

class MainActivity : BaseActivity<ActivityMainBinding>() {
    override val LOG_TAG: String = "MAIN_ACTIVITY"


    override val bindingInflater: (LayoutInflater) -> ActivityMainBinding = ActivityMainBinding::inflate




    override fun setUp() {
       openFile()
    }
    override fun adCallBacks() {
        binding?.apply {
            leftButton.setOnClickListener {
               bindMatch(DataManager.getPrevMatch())
            }
            rightButton.setOnClickListener {
                bindMatch(DataManager.getNextMatch())
            }
        }
    }
    private fun openFile() {
        val inputStream = assets.open("worldcup.csv")
        val buffer = BufferedReader(InputStreamReader(inputStream))
        val parse = Parser()
        buffer.forEachLine {
           val currentMatch = parse.parse(it)
            DataManager.addMatch(currentMatch)
            //log(it)
        }
        bindMatch(DataManager.CurrentMatch())
    }

    private fun bindMatch(match :Match){
        binding?.apply {
            textYear.text =match.year.toString()
            textHomeName.text =match.homeTeamName
            awayTeamName.text = match.awayTeamName
            homeTeamScore.text = match.homeTeamGoals.toString()
            awayTeamScore.text =match.awayTeamGoals.toString()
            stadium.text =match.city
        }
    }

}