package com.ourpath.learn.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.ourpath.learn.navigation.SetupNavigation
import com.ourpath.learn.ui.theme.LearnTheme
import com.ourpath.learn.ui.viewmodels.SharedViewmodel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private lateinit var navHostController: NavHostController
    private val sharedViewmodel : SharedViewmodel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearnTheme {

                navHostController = rememberNavController()
                SetupNavigation(navHostController, sharedViewmodel)
            }
        }
    }
}