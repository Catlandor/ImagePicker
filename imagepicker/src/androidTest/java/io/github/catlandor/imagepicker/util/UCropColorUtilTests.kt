package io.github.catlandor.imagepicker.util

import android.graphics.Color
import androidx.core.content.ContextCompat
import androidx.test.platform.app.InstrumentationRegistry
import com.yalantis.ucrop.UCrop
import io.github.catlandor.imagepicker.R
import org.junit.Assert.assertEquals
import org.junit.Test

class UCropColorUtilTests {
    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun applyColorResources_NoColorsSet_ColorResourcesApplied() {
        val options = UCrop.Options()

        UCropColorUtil.applyColorResources(context, options)

        val bundle = options.optionBundle
        assertEquals(
            ContextCompat.getColor(context, R.color.ucrop_color_toolbar),
            bundle.getInt(UCrop.Options.EXTRA_TOOL_BAR_COLOR)
        )
        assertEquals(
            ContextCompat.getColor(context, R.color.ucrop_color_active_controls_color),
            bundle.getInt(UCrop.Options.EXTRA_UCROP_COLOR_CONTROLS_WIDGET_ACTIVE)
        )
        assertEquals(
            ContextCompat.getColor(context, R.color.ucrop_color_widget_background),
            bundle.getInt(UCrop.Options.EXTRA_UCROP_TAB_BAR_COLOR)
        )
    }

    @Test
    fun applyColorResources_ColorSetViaOptions_OptionKept() {
        val options = UCrop.Options().apply { setToolbarColor(Color.MAGENTA) }

        UCropColorUtil.applyColorResources(context, options)

        assertEquals(
            Color.MAGENTA,
            options.optionBundle.getInt(UCrop.Options.EXTRA_TOOL_BAR_COLOR)
        )
    }
}
