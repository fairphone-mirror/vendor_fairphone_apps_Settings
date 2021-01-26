/*
 * Copyright 2019-2021 Fairphone B.V.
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
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProviders
import com.fairphone.fp2.settings.R
import com.fairphone.fp2.settings.app.Settings
import kotlinx.android.synthetic.main.main_fragment.*

class FairphoneSettingsFragment : Fragment() {

    private val viewModel: FairphoneSettingViewModel by lazy {
        ViewModelProviders.of(this).get(FairphoneSettingViewModel::class.java)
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
        switch_open_gl_setting.isChecked = viewModel.isOpenGLES30Enabled()
        switch_hw_vdec_setting.isChecked = viewModel.isHwVideoDecEnabled()
        button_apply_reboot.setOnClickListener {
            onRestartPressed()
        }
    }

    private fun onRestartPressed() {
        val enableGLES30 = switch_open_gl_setting.isChecked
        val enableHwVdec = switch_hw_vdec_setting.isChecked
        viewModel.applySettingsAndRestart(enableGLES30, enableHwVdec, requireContext())
    }

    companion object {
        fun newInstance() = FairphoneSettingsFragment()
    }
}
