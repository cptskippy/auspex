package com.toyrobotworkshop.auspex.ui.main

import android.view.Surface
import android.view.SurfaceHolder
import android.view.SurfaceView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

/**
 * SurfaceView-based camera preview.
 *
 * Replaces the previous TextureView implementation. SurfaceView writes directly to its own
 * native surface, bypassing the texture composition step that adds latency and CPU overhead.
 * This is significantly more efficient for high-resolution (4K) camera previews.
 */
@Composable
fun PreviewView(
    modifier: Modifier = Modifier,
    onSurfaceReady: (Surface) -> Unit,
    onSurfaceDestroyed: () -> Unit,
) {
    val callback = remember {
        object : SurfaceHolder.Callback {
            override fun surfaceCreated(holder: SurfaceHolder) {
                holder.surface?.let { onSurfaceReady(it) }
            }

            override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
                // Surface size changed — the native side handles this
            }

            override fun surfaceDestroyed(holder: SurfaceHolder) {
                onSurfaceDestroyed()
            }
        }
    }

    AndroidView(
        factory = { context ->
            SurfaceView(context).apply {
                holder.addCallback(callback)
            }
        },
        update = {},
        modifier = modifier,
    )
}
