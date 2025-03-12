package com.example.test.ui.notifications

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.mob_dev_portfolio.databinding.FragmentNotificationsBinding
import kotlinx.coroutines.launch
import retrofit2.Response
import retrofit2.http.GET

class NotificationsFragment : Fragment() {

    private var _binding: FragmentNotificationsBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val notificationsViewModel =
            ViewModelProvider(this)[NotificationsViewModel::class.java]

        _binding = FragmentNotificationsBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val textView: TextView = binding.textNotifications
        notificationsViewModel.text.observe(viewLifecycleOwner) {
            textView.text = it
        }
        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val userApi = GetRetrofitObject.getInstance().create(UserApiInterface::class.java)

        lifecycleScope.launch {
            val result = userApi.getUserData()

            if (result.isSuccessful && result.body() != null) {
                val broadcastTop: BroadcastTop = result.body()!!
                val activeList = broadcastTop.active

                if (activeList != null) {
                    for (activeItem in activeList) {

                        // Parse like this:
                        val tourName = activeItem.tour.name

                        Toast.makeText(
                            requireContext(),
                            "Tour name loaded: $tourName",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                if (activeList != null) {
                    Toast.makeText(
                        requireContext(),
                        "${activeList.size} events loaded!",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } else {
                Toast.makeText(requireContext(), "Something went wrong!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}