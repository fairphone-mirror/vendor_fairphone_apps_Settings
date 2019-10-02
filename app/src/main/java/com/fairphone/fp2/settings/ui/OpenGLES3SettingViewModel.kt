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
import android.util.Log
import androidx.lifecycle.ViewModel
import java.io.File
import java.io.IOException

class OpenGLES3SettingViewModel : ViewModel() {

    private val openGLES3PropertyFile: File
        get() = File(EXPERIMENTAL_GLES3_PROPERTY_FILE)

    fun isOpenGLEnabled(): Boolean {
        return try {
            val openGLFlag = openGLES3PropertyFile.readText()
            openGLFlag == "1"
        } catch (e: Exception) {
            Log.e(TAG, ERROR_READING_GLES3_SETTING, e)
            false
        }
    }

    fun enableOpenGLES3AndRestart(enable: Boolean, context: Context) {
        if (enableOpenGL(enable)) {
            restartPhone(context)
        }
    }

    private fun enableOpenGL(enable: Boolean): Boolean {
        val openGLFlag = if (enable) "1" else "0"
        return try {
            openGLES3PropertyFile.writeText(openGLFlag)
            true
        } catch (e: IOException) {
            Log.e(TAG, ERROR_WRITING_GLES3_SETTING, e)
            false
        }
    }

    private fun restartPhone(context: Context) {
        val pm = context.getSystemService(Context.POWER_SERVICE) as PowerManager
        pm.reboot(null)
    }

    companion object {
        const val EXPERIMENTAL_GLES3_PROPERTY_FILE = "/data/misc/fairphone/experimental_gles3"
        const val ERROR_READING_GLES3_SETTING =
            "No choice stored regarding experimental OpenGL ES 3.0. Falling back to default (off)."
        const val ERROR_WRITING_GLES3_SETTING = "Error while writing ExperimentalGLES3 file."
        const val TAG = "OpenGLSetting"
    }
}
