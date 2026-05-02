package gbcorp.c00.frameforge.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import gbcorp.c00.frameforge.app.ui.composable.approot.AppRoot
import gbcorp.c00.frameforge.app.ui.theme.EmeraldDeep
import gbcorp.c00.frameforge.app.ui.theme.ServiceFRFGTheme

class FRFGMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(EmeraldDeep.toArgb()))
        setContent {
            ServiceFRFGTheme {
                AppRoot()
            }
        }
    }
}