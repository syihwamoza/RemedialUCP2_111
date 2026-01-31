package com.univ.booksys.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.univ.booksys.R

class DashboardFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Handle Button Click
        view.findViewById<android.widget.Button>(R.id.btnManageCategories).setOnClickListener {
            androidx.navigation.Navigation.findNavController(view).navigate(R.id.action_dashboardFragment_to_categoryListFragment)
        }
    }
}
