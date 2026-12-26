package com.gael.xynova.utils

import android.content.Context

object VideoResolver {

    fun getVideoResId(
        context: Context,
        videoName: String
    ): Int {

        if (videoName.isBlank()) return 0

        return context.resources.getIdentifier(
            videoName,
            "raw",
            context.packageName
        )
    }

}