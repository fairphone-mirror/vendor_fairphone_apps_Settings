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

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CompoundButton
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProviders
import com.fairphone.fp2.settings.R
import com.fairphone.fp2.settings.app.Settings
import kotlinx.android.synthetic.main.main_fragment.*

class OpenGLES3SettingFragment : Fragment() {

    private val viewModel: OpenGLES3SettingViewModel by lazy {
        ViewModelProviders.of(this).get(OpenGLES3SettingViewModel::class.java)
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        Settings.setHasShownNotification(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.main_fragment, container, false)

    override fun onResume() {
        super.onResume()
        initButtons()
    }

    private fun initButtons() {
        switch_open_gl_setting.isChecked = viewModel.isOpenGLEnabled()
        switch_open_gl_setting.setOnCheckedChangeListener(enableOpenGlListener)
    }

    private val enableOpenGlListener = { _: CompoundButton, isChecked: Boolean ->
        showConfirmRestartDialog(isChecked)
    }

    private fun showConfirmRestartDialog(enableOpenGLES3: Boolean) {
        AlertDialog.Builder(requireContext())
            .setCancelable(false)
            .setMessage(R.string.restart_phone_dialog_message)
            .setNegativeButton(R.string.cancel) { _, _ -> onCancelPressed() }
            .setPositiveButton(R.string.restart) { _, _ -> onRestartPressed(enableOpenGLES3) }
            .show()
    }

    private fun onCancelPressed() {
        switch_open_gl_setting.setOnCheckedChangeListener(null)
        switch_open_gl_setting.toggle()
        switch_open_gl_setting.setOnCheckedChangeListener(enableOpenGlListener)
    }

    private fun onRestartPressed(enableOpenGLES3: Boolean) {
        viewModel.enableOpenGLES3AndRestart(enableOpenGLES3, requireContext())
    }

    companion object {
        fun newInstance() = OpenGLES3SettingFragment()
    }
}
