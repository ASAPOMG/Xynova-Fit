package com.gael.xynova.ui.exercise

import androidx.annotation.OptIn
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.media3.common.util.UnstableApi
import com.gael.xynova.ui.video.ExerciseVideoPlayer

@OptIn(UnstableApi::class)
@Composable
fun ExerciseVideoCard(
    videoName: String
) {

    if (videoName.isBlank()) return

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        ExerciseVideoPlayer(
            videoName = videoName
        )

    }

}