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
            ViewModelProvider(this).get(NotificationsViewModel::class.java)

        _binding = FragmentNotificationsBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val textView: TextView = binding.textNotifications
        notificationsViewModel.text.observe(viewLifecycleOwner) {
            textView.text = it
        }
        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val userApi = GetRetrofitObject.getInstance().create(UserApiInterface::class.java)
        // launching a new coroutine
        lifecycleScope.launchWhenCreated {
            val result = userApi.getUserData()
            if (result.isSuccessful && result.body() != null) {
                val activelist : List<ActiveItem>? = result.body()!!.active
                val string = result.body()!!.toString()
                Log.e("result", string)
                if (activelist != null) {
                    Toast.makeText(
                        getActivity(),
                        "" + activelist.size + " events loaded!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }else {
                Toast.makeText(getActivity(), "Something went wrong!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}