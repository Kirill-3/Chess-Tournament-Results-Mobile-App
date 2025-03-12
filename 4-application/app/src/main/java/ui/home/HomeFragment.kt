package com.example.test.ui.home

import MyAdapter
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.databinding.FragmentHomeBinding
import com.example.test.ui.notifications.BroadcastTop
import com.example.test.ui.notifications.GetRetrofitObject
import com.example.test.ui.notifications.UserApiInterface
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private lateinit var recyclerView: RecyclerView
    private lateinit var viewAdapter: MyAdapter // Use your custom MyAdapter
    private lateinit var viewManager: RecyclerView.LayoutManager

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        viewManager = LinearLayoutManager(requireContext())
        viewAdapter = MyAdapter(emptyList()) // Initialize with an empty list

        recyclerView = binding.myRecyclerView.apply {
            layoutManager = viewManager
            adapter = viewAdapter
        }

        loadTournaments()
        return root
    }

    private fun loadTournaments() {
        val userApi = GetRetrofitObject.getInstance().create(UserApiInterface::class.java)

        lifecycleScope.launch {
            try {
                val result = userApi.getUserData()
                if (result.isSuccessful && result.body() != null) {
                    val broadcastTop: BroadcastTop = result.body()!!
                    val activeList = broadcastTop.active


                    val tourNames = activeList?.map { it.tour.name }

                    if (tourNames != null) {
                        viewAdapter.updateData(tourNames)
                    }

                } else {
                    Log.e("API_ERROR", "Something went wrong! Code: ${result.code()}")
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", "Exception: ${e.message}")
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}