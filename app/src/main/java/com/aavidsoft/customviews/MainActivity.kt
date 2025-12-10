package com.aavidsoft.customviews

import android.os.Bundle
import android.util.Log
import android.widget.CompoundButton
import androidx.appcompat.app.AppCompatActivity
import com.aavidsoft.customviews.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    //private lateinit var btnExit : ExitButton
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        /*btnExit = ExitButton(this)
        btnExit.text = "Exit"
        setContentView(btnExit)*/

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        /*binding.chkEnableExit.setOnCheckedChangeListener(
            object : CompoundButton.OnCheckedChangeListener {
                override fun onCheckedChanged(cBtn: CompoundButton, isChecked: Boolean) {
                    TODO("Not yet implemented")
                }
            }
        )*/
        binding.chkEnableExit.setOnCheckedChangeListener { compoundButton, isChecked ->
                binding.btnExit.exitable = isChecked
                Log.e("tag", "" + isChecked)
        }
    }
}