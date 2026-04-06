package com.blakdragon.oxsreaderpoc.ui

import android.content.res.Resources
import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.drawable.toBitmap
import com.blakdragon.oxsreaderpoc.R

object IconLibrary {

    lateinit var icons: List<ImageBitmap>

    fun initIcons(resources: Resources) {
        icons = listOf(
            R.drawable.circle_2,
        ).map {
            resources.getDrawable(it, null).toBitmap().asImageBitmap()
        }
    }
}