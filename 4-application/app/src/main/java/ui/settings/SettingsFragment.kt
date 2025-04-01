package com.example.test.ui.settings

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.work.WorkManager
import com.example.mob_dev_portfolio.databinding.FragmentSettingsBinding
import com.google.android.material.switchmaterial.SwitchMaterial
import com.example.test.MainActivity

/**
 * Fragment that handles user settings, including notification preferences such as enabling/disabling
 * notifications, sound, and vibration settings.
 **/
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private lateinit var sharedPreferences: SharedPreferences

    private val NOTIFICATIONS_ENABLED_KEY = "notifications_enabled"
    private val TOURNAMENT_CHECK_WORK_NAME = "tournament_check_work"


    private val SOUND_KEY = "notification_sound_enabled"
    private val VIBRATION_KEY = "notification_vibration_enabled"


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        sharedPreferences = requireContext().getSharedPreferences("SettingsPrefs", Context.MODE_PRIVATE)

        val notificationsSwitch: SwitchMaterial = binding.notificationsSwitch
        notificationsSwitch.isChecked = areNotificationsEnabled()
        notificationsSwitch.setOnCheckedChangeListener { _, isChecked ->
            setNotificationsEnabled(isChecked)
            updateNotificationScheduling(isChecked)
        }

        val soundSwitch: SwitchMaterial = binding.notificationSoundSwitch
        soundSwitch.isChecked = getSoundPreference()
        soundSwitch.setOnCheckedChangeListener { _, isChecked -> setSoundPreference(isChecked) }

        val vibrationSwitch: SwitchMaterial = binding.notificationVibrationSwitch
        vibrationSwitch.isChecked = getVibrationPreference()
        vibrationSwitch.setOnCheckedChangeListener { _, isChecked -> setVibrationPreference(isChecked) }


        return binding.root
    }

    private fun areNotificationsEnabled(): Boolean {
        return sharedPreferences.getBoolean(NOTIFICATIONS_ENABLED_KEY, false)
    }

    private fun setNotificationsEnabled(enabled: Boolean) {
        sharedPreferences.edit().putBoolean(NOTIFICATIONS_ENABLED_KEY, enabled).apply()
        Log.d("SettingsFragment", "Notifications enabled: $enabled")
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

    private fun getSoundPreference(): Boolean = sharedPreferences.getBoolean(SOUND_KEY, true)
    private fun setSoundPreference(enabled: Boolean) = sharedPreferences.edit().putBoolean(SOUND_KEY, enabled).apply()

    private fun getVibrationPreference(): Boolean = sharedPreferences.getBoolean(VIBRATION_KEY, true)
    private fun setVibrationPreference(enabled: Boolean) = sharedPreferences.edit().putBoolean(VIBRATION_KEY, enabled).apply()


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}