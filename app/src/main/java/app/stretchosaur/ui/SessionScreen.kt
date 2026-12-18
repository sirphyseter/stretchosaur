package app.stretchosaur.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.stretchosaur.figure.Figures
import app.stretchosaur.figure.StickFigure
import app.stretchosaur.model.Pose
import app.stretchosaur.session.Phase
import app.stretchosaur.session.Side
import app.stretchosaur.session.SessionState
import java.util.Locale

private const val END_LABEL = "End"
private const val PAUSE_LABEL = "Pause"
private const val RESUME_LABEL = "Resume"
private const val NEXT_LABEL = "Next"
private const val LAST_POSE = "Last pose"
private const val GET_READY = "Get ready"
private const val SWITCH_SIDES = "Switch sides"
private const val SHOW_DETAILS = "More details"
private const val HIDE_DETAILS = "Hide details"
private const val DESCRIPTION_LABEL = "Description"
private const val GOOD_FOR_LABEL = "Good for"
private const val WATCH_OUT_LABEL = "Watch out"
private const val EASIER_LABEL = "Easier"
private const val SEPARATOR = " · "
private val MaxFigureSize = 280.dp
private val MinFigureSize = 120.dp

@Composable
fun SessionScreen(
    routineName: String,
    state: SessionState,
    onTogglePause: () -> Unit,
    onNext: () -> Unit,
    onEndRequest: () -> Unit
) {
    var detailsOpen by rememberSaveable(state.stepIndex) { mutableStateOf(false) }
    val scroll = rememberScrollState()
    LaunchedEffect(state.stepIndex) { scroll.scrollTo(0) }
    val progress by animateFloatAsState(targetValue = state.progress, label = "progress")
    val pose = state.pose
    val inHold = state.phase == Phase.Hold

    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val figureSize: Dp = minOf(MaxFigureSize, maxWidth - 48.dp, maxHeight * 0.34f).coerceAtLeast(MinFigureSize)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(scroll)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = routineName,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${state.stepIndex + 1} / ${state.stepCount}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                TextButton(onClick = onEndRequest) { Text(END_LABEL) }
            }
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.outlineVariant
            )
            StickFigure(
                figure = Figures.of(pose.id),
                modifier = Modifier
                    .size(figureSize)
                    .semantics { contentDescription = "Figure showing ${pose.name}" }
            )
            Text(
                text = pose.name,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            Text(
                text = statusLine(state),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Text(
                text = formatRemaining(state.remainingMs),
                style = MaterialTheme.typography.displayLarge.copy(fontFeatureSettings = "tnum"),
                color = if (inHold) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = onTogglePause,
                    modifier = Modifier.weight(1f).heightIn(min = 56.dp)
                ) {
                    Text(
                        text = if (state.paused) RESUME_LABEL else PAUSE_LABEL,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                OutlinedButton(
                    onClick = onNext,
                    modifier = Modifier.weight(1f).heightIn(min = 56.dp)
                ) {
                    Text(text = NEXT_LABEL, style = MaterialTheme.typography.titleMedium)
                }
            }
            Text(
                text = state.nextPose?.let { "Next: ${it.name}" } ?: LAST_POSE,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            TextButton(onClick = { detailsOpen = !detailsOpen }) {
                Text(if (detailsOpen) HIDE_DETAILS else SHOW_DETAILS)
            }
            if (detailsOpen) {
                Details(pose)
            }
            Spacer(modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
private fun Details(pose: Pose) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        DetailSection(DESCRIPTION_LABEL, pose.description)
        DetailSection(GOOD_FOR_LABEL, pose.goodFor)
        DetailSection(WATCH_OUT_LABEL, pose.watchOut)
        DetailSection(EASIER_LABEL, pose.easier)
    }
}

@Composable
private fun DetailSection(label: String, text: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

private fun sideLabel(side: Side): String? = when (side) {
    Side.Left -> "left side"
    Side.Right -> "right side"
    Side.None -> null
}

private fun statusLine(state: SessionState): String {
    val side = sideLabel(state.side)
    return when (state.phase) {
        Phase.GetReady -> if (side != null) GET_READY + SEPARATOR + side else GET_READY
        Phase.Hold -> if (side != null) state.pose.cue + SEPARATOR + side else state.pose.cue
        Phase.SwitchSides -> SWITCH_SIDES
    }
}

private fun formatRemaining(remainingMs: Long): String {
    val seconds = ((remainingMs + 999L) / 1000L).toInt()
    return String.format(Locale.ROOT, "%d:%02d", seconds / 60, seconds % 60)
}
