package app.stretchosaur

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.stretchosaur.data.Routines
import app.stretchosaur.session.SessionViewModel
import app.stretchosaur.ui.EndScreen
import app.stretchosaur.ui.RoutineListScreen
import app.stretchosaur.ui.SessionScreen
import app.stretchosaur.ui.theme.StretchosaurTheme

class MainActivity : ComponentActivity() {

    private val viewModel: SessionViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StretchosaurTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Box(modifier = Modifier.fillMaxSize().safeDrawingPadding()) {
                        StretchosaurApp(viewModel)
                    }
                }
            }
        }
    }

    override fun onStop() {
        if (!isChangingConfigurations) viewModel.pause()
        super.onStop()
    }
}

@Composable
private fun StretchosaurApp(viewModel: SessionViewModel) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val routine by viewModel.routine.collectAsStateWithLifecycle()
    val current = state

    if (current == null) {
        RoutineListScreen(routines = Routines.all, onStart = viewModel::start)
    } else if (current.finished) {
        BackHandler { viewModel.end() }
        EndScreen(onBack = viewModel::end)
    } else {
        var confirmEnd by rememberSaveable { mutableStateOf(false) }
        val view = LocalView.current
        val keepOn = !current.paused
        DisposableEffect(view, keepOn) {
            view.keepScreenOn = keepOn
            onDispose { view.keepScreenOn = false }
        }
        val requestEnd = {
            viewModel.pause()
            confirmEnd = true
        }
        BackHandler { requestEnd() }
        SessionScreen(
            routineName = routine?.name.orEmpty(),
            state = current,
            onTogglePause = viewModel::togglePause,
            onNext = viewModel::next,
            onEndRequest = requestEnd
        )
        if (confirmEnd) {
            AlertDialog(
                onDismissRequest = { confirmEnd = false },
                title = { Text("End session?") },
                confirmButton = {
                    TextButton(onClick = {
                        confirmEnd = false
                        viewModel.end()
                    }) { Text("End") }
                },
                dismissButton = {
                    TextButton(onClick = { confirmEnd = false }) { Text("Keep going") }
                }
            )
        }
    }
}
