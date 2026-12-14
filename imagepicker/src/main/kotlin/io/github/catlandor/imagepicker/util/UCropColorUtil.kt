package io.github.catlandor.imagepicker.util

import android.content.Context
import androidx.core.content.ContextCompat
import com.yalantis.ucrop.UCrop
import io.github.catlandor.imagepicker.R

/**
 * Applies the `ucrop_color_*` color resources to the uCrop options.
 *
 * Since uCrop-n-Edit 5 the crop screen is built with Jetpack Compose and no longer reads its
 * colors from resources, only from [UCrop.Options]. To keep the crop screen customizable via
 * `colors.xml`, ImagePicker defines these color resources itself and passes them on here.
 *
 * Colors that were already set on the options (e.g. via `withUCropOptions`) take precedence.
 */
internal object UCropColorUtil {
    private val colorOptions =
        listOf(
            UCrop.Options.EXTRA_TOOL_BAR_COLOR to R.color.ucrop_color_toolbar,
            UCrop.Options.EXTRA_STATUS_BAR_COLOR to R.color.ucrop_color_statusbar,
            UCrop.Options.EXTRA_UCROP_WIDGET_COLOR_TOOLBAR to R.color.ucrop_color_toolbar_widget,
            UCrop.Options.EXTRA_UCROP_ROOT_VIEW_BACKGROUND_COLOR to
                R.color.ucrop_color_crop_background,
            UCrop.Options.EXTRA_UCROP_WRAPPER_CONTROLS_COLOR to R.color.ucrop_color_wrapper_controls,
            UCrop.Options.EXTRA_UCROP_TAB_BAR_COLOR to R.color.ucrop_color_widget_background,
            UCrop.Options.EXTRA_UCROP_TAB_ICON_COLOR to R.color.ucrop_color_inactive_controls_color,
            UCrop.Options.EXTRA_UCROP_COLOR_CONTROLS_WIDGET_ACTIVE to
                R.color.ucrop_color_active_controls_color
        )

    fun applyColorResources(context: Context, options: UCrop.Options) {
        val bundle = options.optionBundle
        colorOptions.forEach { (key, colorRes) ->
            if (!bundle.containsKey(key)) {
                bundle.putInt(key, ContextCompat.getColor(context, colorRes))
            }
        }
    }
}
