package com.darder.worldcup.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import androidx.viewbinding.ViewBinding

abstract class BaseActivity<VB : ViewBinding>: AppCompatActivity() {
    abstract val LOG_TAG: String
    abstract val bindingInflater : (LayoutInflater)-> VB
    private var _binding : ViewBinding ?=null

    protected var binding = _binding as VB?

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding =bindingInflater(layoutInflater)
        setContentView(requireNotNull(binding).root)
        adCallBacks()
        setUp()


    }

    abstract fun adCallBacks()

    abstract fun setUp()

    protected fun log(value: Any){
        Log.v(LOG_TAG,value.toString())
    }
}