/*
 * Copyright (C) 2026 The Edith AOSP Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 */

package com.android.settings.edith.preference

import android.content.Context
import androidx.preference.CheckBoxPreference
import com.android.settings.edith.R

/**
 * A [CheckBoxPreference] whose checkbox widget is a Material 3 [com.google.android.material.checkbox.MaterialCheckBox].
 * The expressive row layout still comes from the host Settings theme.
 */
open class EdithCheckBoxPreference(context: Context) : CheckBoxPreference(context) {
    init {
        setWidgetLayoutResource(R.layout.edith_m3_checkbox_widget)
        setIconSpaceReserved(true)
    }
}
