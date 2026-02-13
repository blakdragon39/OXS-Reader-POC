package com.blakdragon.oxsreaderpoc.ui

import com.blakdragon.oxsreaderpoc.reader.models.Palette
import com.blakdragon.oxsreaderpoc.reader.models.Pattern
import com.blakdragon.oxsreaderpoc.reader.models.PatternOverview

val patternPreview = Pattern(
    overview = PatternOverview(
        title = "Title",
        author = "",
        copyright = "",
        instructions = "",
        chartHeight = 10,
        chartWidth = 10,
        stitchesPerInch = 14,
        paletteCount = 0,
        currentColour = 0,
    ),
    palette = Palette(
        items = listOf(),
    ),
    fullStitches = listOf(),
    partialStitches = listOf(),
    backStitches = listOf(),
    ornaments = listOf(),
)