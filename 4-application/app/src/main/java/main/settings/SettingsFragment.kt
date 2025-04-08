package com.example.test.main.settings

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.work.WorkManager
import com.example.mob_dev_portfolio.databinding.FragmentSettingsBinding
import com.google.android.material.switchmaterial.SwitchMaterial
import com.example.test.MainActivity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

/**
 * Fragment that handles user settings, including notification preferences such as enabling/disabling
 * notifications, sound, and vibration settings.
 *
 * https://developer.android.com/develop/ui/views/components/settings
 *
 **/
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private val TOURNAMENT_CHECK_WORK_NAME = "tournament_check_work"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        val context = requireContext()

        val notificationsSwitch: SwitchMaterial = binding.notificationsSwitch
        val soundSwitch: SwitchMaterial = binding.notificationSoundSwitch
        val vibrationSwitch: SwitchMaterial = binding.notificationVibrationSwitch

        lifecycleScope.launch {
            SettingsDataStore.getNotificationsEnabled(context).collectLatest {
                notificationsSwitch.isChecked = it
            }
        }

        lifecycleScope.launch {
            SettingsDataStore.getSoundPreference(context).collectLatest {
                soundSwitch.isChecked = it
            }
        }

        lifecycleScope.launch {
            SettingsDataStore.getVibrationPreference(context).collectLatest {
                vibrationSwitch.isChecked = it
            }
        }

        notificationsSwitch.setOnCheckedChangeListener { _, isChecked ->
            lifecycleScope.launch {
                SettingsDataStore.setNotificationsEnabled(context, isChecked)
            }
            updateNotificationScheduling(isChecked)
        }

        soundSwitch.setOnCheckedChangeListener { _, isChecked ->
            lifecycleScope.launch {
                SettingsDataStore.setSoundPreference(context, isChecked)
            }
        }

        vibrationSwitch.setOnCheckedChangeListener { _, isChecked ->
            lifecycleScope.launch {
                SettingsDataStore.setVibrationPreference(context, isChecked)
            }
        }

        return binding.root
    }

    private fun updateNotificationScheduling(enabled: Boolean) {
        val workManager = WorkManager.getInstance(requireContext())
        if (enabled) {
            (activity as? MainActivity)?.startTournamentCheckWork() ?: run {
                Log.e("SettingsFragment", "Could not access MainActivity to start TournamentCheckWork.")
            }
        } else {
            workManager.cancelUniqueWork(TOURNAMENT_CHECK_WORK_NAME)
            Log.d("SettingsFragment", "Cancelled TournamentCheckWorker")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}