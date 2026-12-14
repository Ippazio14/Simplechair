package app.lawnchair.ui.popup

import android.view.View
import app.lawnchair.preferences2.PreferenceManager2
import com.android.launcher3.BuildConfigs
import com.android.launcher3.Launcher
import com.android.launcher3.R
import com.android.launcher3.Utilities
import com.android.launcher3.logging.StatsLogManager.LauncherEvent
import com.android.launcher3.views.OptionsPopupView.OptionItem
import com.patrykmichalik.opto.core.firstBlocking

object LauncherOptionsPopup {

    @Suppress("UNUSED_PARAMETER")
    fun getLauncherOptions(
        launcher: Launcher?,
        onLockToggle: (View) -> Boolean,
        onStartSystemSettings: (View) -> Boolean,
        onStartEditMode: (View) -> Boolean,
        onStartWallpaperPicker: (View) -> Boolean,
        onStartWidgetsMenu: (View) -> Boolean,
        onStartHomeSettings: (View) -> Boolean,
    ): ArrayList<OptionItem> {
        val target = launcher ?: return arrayListOf()
        val lockHomeScreen = PreferenceManager2.getInstance(target).lockHomeScreen.firstBlocking()

        val wallpaperResString =
            if (Utilities.existsStyleWallpapers(target)) R.string.styles_wallpaper_button_text else R.string.wallpapers
        val wallpaperResDrawable =
            if (Utilities.existsStyleWallpapers(target)) R.drawable.ic_palette else R.drawable.ic_wallpaper

        return arrayListOf(
            OptionItem(
                target,
                wallpaperResString,
                wallpaperResDrawable,
                LauncherEvent.IGNORE,
                onStartWallpaperPicker,
            ),
            OptionItem(
                target,
                R.string.settings_button_text,
                R.drawable.ic_home_screen,
                LauncherEvent.LAUNCHER_SETTINGS_BUTTON_TAP_OR_LONGPRESS,
                onStartHomeSettings,
            ),
        ).apply {
            if (BuildConfigs.WIDGETS_ENABLED) {
                add(
                    1,
                    OptionItem(
                        target,
                        R.string.widget_button_text,
                        R.drawable.ic_widget,
                        LauncherEvent.LAUNCHER_WIDGETSTRAY_BUTTON_TAP_OR_LONGPRESS,
                        onStartWidgetsMenu,
                    ),
                )
            }
            if (lockHomeScreen && BuildConfigs.WIDGETS_ENABLED) removeAt(1)
        }
    }
}
