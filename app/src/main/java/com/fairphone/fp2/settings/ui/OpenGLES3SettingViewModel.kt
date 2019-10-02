/*
 * Copyright 2019 Fairphone B.V.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * 		http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.fairphone.fp2.settings.ui

import android.content.Context
import android.os.PowerManager
import androidx.lifecycle.ViewModel
import com.fairphone.fp2.settings.app.Settings

class OpenGLES3SettingViewModel : ViewModel() {

    fun isOpenGLEnabled(): Boolean = Settings.isOpenGLEnabled()

    fun enableOpenGLES3AndRestart(enable: Boolean, context: Context) {
        if (enableOpenGL(enable)) {
            restartPhone(context)
        }
    }

    private fun enableOpenGL(enable: Boolean): Boolean = Settings.enableOpenGL(enable)

    private fun restartPhone(context: Context) {
        val pm = context.getSystemService(Context.POWER_SERVICE) as PowerManager
        pm.reboot(null)
    }
}
