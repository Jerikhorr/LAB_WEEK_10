package com.example.lab_week_10 // Ganti ini jika perlu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.lab_week_10.viewmodels.TotalViewModel

class FirstFragment : Fragment() {

    private val viewModel: TotalViewModel by lazy {
        ViewModelProvider(requireActivity())[TotalViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_first, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prepareViewModel()
    }

    private fun updateText(total: Int) {
        // Ini mencari text_total di fragment_first.xml
        view?.findViewById<TextView>(R.id.text_total)?.text =
            getString(R.string.text_total, total)
    }

    // --- PERBAIKI FUNGSI INI ---
    private fun prepareViewModel(){
        // Gunakan 'viewLifecycleOwner' di Fragment
        viewModel.total.observe(viewLifecycleOwner) { totalValue ->
            // Gunakan 'totalValue ?: 0' untuk keamanan
            updateText(totalValue ?: 0)
        }
    }

    companion object {
        @JvmStatic
        fun newInstance() = FirstFragment()
    }
}