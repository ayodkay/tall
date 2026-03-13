package com.example.tall.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.example.tall.R

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val displayName = arguments?.getString(ARG_DISPLAY_NAME) ?: ""
        view.findViewById<TextView>(R.id.tv_welcome).text =
            getString(R.string.welcome, displayName)
    }

    companion object {
        private const val ARG_DISPLAY_NAME = "display_name"

        fun newInstance(displayName: String) = HomeFragment().apply {
            arguments = Bundle().apply {
                putString(ARG_DISPLAY_NAME, displayName)
            }
        }
    }
}
