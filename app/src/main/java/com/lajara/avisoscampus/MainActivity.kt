package com.lajara.avisoscampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.lajara.avisoscampus.data.AvisosRepositoryMemoria
import com.lajara.avisoscampus.ui.PantallaAvisos
import com.lajara.avisoscampus.ui.theme.AvisosCampusTheme
import com.lajara.avisoscampus.viewmodel.AvisosViewModel
import com.lajara.avisoscampus.viewmodel.AvisosViewModelFactory

class MainActivity : ComponentActivity() {
    private val vm: AvisosViewModel by viewModels {
        AvisosViewModelFactory(AvisosRepositoryMemoria())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AvisosCampusTheme {
                PantallaAvisos(vm)
            }
        }
    }
}