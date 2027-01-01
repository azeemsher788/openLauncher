package io.github.bonfiglioalessio.openlauncher.data.model

import org.junit.Assert.assertEquals
import org.junit.Test

class AreaIconSizeTest {
    @Test
    fun `icon size is clamped to supported range`() {
        assertEquals(MIN_AREA_ICON_SIZE_DP, clampAreaIconSizeDp(MIN_AREA_ICON_SIZE_DP - 1))
        assertEquals(40, clampAreaIconSizeDp(40))
        assertEquals(MAX_AREA_ICON_SIZE_DP, clampAreaIconSizeDp(MAX_AREA_ICON_SIZE_DP + 1))
    }
}
