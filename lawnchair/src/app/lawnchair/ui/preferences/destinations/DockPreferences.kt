/*
 * Copyright 2022, Lawnchair
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package app.lawnchair.ui.preferences.destinations

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import app.lawnchair.preferences.PreferenceManager
import app.lawnchair.preferences.getAdapter
import app.lawnchair.preferences.preferenceManager
import app.lawnchair.preferences2.PreferenceManager2
import app.lawnchair.preferences2.preferenceManager2
import app.lawnchair.ui.preferences.LocalIsExpandedScreen
import app.lawnchair.ui.preferences.components.colorpreference.ColorPreference
import app.lawnchair.ui.preferences.components.controls.MainSwitchPreference
import app.lawnchair.ui.preferences.components.controls.SliderPreference
import app.lawnchair.ui.preferences.components.controls.SwitchPreference
import app.lawnchair.ui.preferences.components.layout.ExpandAndShrink
import app.lawnchair.ui.preferences.components.layout.PreferenceGroup
import app.lawnchair.ui.preferences.components.layout.PreferenceLayout
import com.android.launcher3.R

@Composable
fun DockPreferences(modifier: Modifier = Modifier) {
    val prefs = preferenceManager()
    val prefs2 = preferenceManager2()

    PreferenceLayout(
        label = stringResource(id = R.string.dock_label),
        backArrowVisible = !LocalIsExpandedScreen.current,
        modifier = modifier,
    ) {
        MainSwitchPreference(adapter = prefs2.isHotseatEnabled.getAdapter(), label = stringResource(id = R.string.show_hotseat_title)) {
            PreferenceGroup(heading = stringResource(id = R.string.grid)) {
                GridSettings(prefs, prefs2)
            }
            PreferenceGroup(heading = stringResource(id = R.string.icons)) {
                SwitchPreference(
                    adapter = prefs2.enableLabelInDock.getAdapter(),
                    label = stringResource(id = R.string.show_labels),
                )
            }
        }
    }
}

@Composable
fun GridSettings(prefs: PreferenceManager, prefs2: PreferenceManager2) {
    SliderPreference(
        label = stringResource(id = R.string.dock_icons),
        adapter = prefs.hotseatColumns.getAdapter(),
        step = 1,
        valueRange = 3..10,
    )
    SliderPreference(
        adapter = prefs2.hotseatBottomFactor.getAdapter(),
        label = stringResource(id = R.string.hotseat_bottom_space_label),
        valueRange = 0.0F..1.7F,
        step = 0.1F,
        showAsPercentage = true,
    )
    SliderPreference(
        adapter = prefs2.pageIndicatorHeightFactor.getAdapter(),
        label = stringResource(id = R.string.page_indicator_height),
        valueRange = 0.0F..1.0F,
        step = 0.1F,
        showAsPercentage = true,
    )
}
