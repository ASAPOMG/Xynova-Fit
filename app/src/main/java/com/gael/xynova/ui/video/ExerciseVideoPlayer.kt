package com.gael.xynova.ui.video

import androidx.annotation.OptIn
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.net.toUri
import com.gael.xynova.utils.VideoResolver
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView

@OptIn(UnstableApi::class)
@Composable
fun ExerciseVideoPlayer(
    videoName: String,
    modifier: Modifier = Modifier
) {

    val context = LocalContext.current

    val videoResId = remember(videoName) {
        VideoResolver.getVideoResId(context, videoName)
    }

    if (videoResId == 0) return

    val player = remember(videoName) {

        ExoPlayer.Builder(context).build().apply {

            val uri =
                "android.resource://${context.packageName}/$videoResId".toUri()

            setMediaItem(MediaItem.fromUri(uri))

            repeatMode = ExoPlayer.REPEAT_MODE_ONE

            playWhenReady = false

            prepare()

        }

    }

    DisposableEffect(player) {

        onDispose {

            player.release()

        }

    }

    AndroidView(

        modifier = modifier
            .fillMaxWidth()
            .height(320.dp),

        factory = {

            PlayerView(it).apply {

                this.player = player

                useController = true

                controllerAutoShow = true

                setShowNextButton(false)

                setShowPreviousButton(false)

                setShowFastForwardButton(false)

                setShowRewindButton(false)

                resizeMode = AspectRatioFrameLayout.RESIZE_MODE_FIT

            }

        },

        update = {

            it.player = player

        }

    )

}