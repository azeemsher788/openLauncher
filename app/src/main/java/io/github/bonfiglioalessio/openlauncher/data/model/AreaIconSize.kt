package io.github.bonfiglioalessio.openlauncher.data.model

const val APP_ICON_BASE_DP = 32
const val MIN_AREA_ICON_SIZE_DP = 16
const val MAX_AREA_ICON_SIZE_DP = 64

fun clampAreaIconSizeDp(sizeDp: Int): Int =
    sizeDp.coerceIn(MIN_AREA_ICON_SIZE_DP, MAX_AREA_ICON_SIZE_DP)
