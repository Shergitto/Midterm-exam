package com.example.financetracker

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResult

class FragmentA : Fragment(R.layout.fragment_a) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<Button>(R.id.is_btn_calculate).setOnClickListener {
            val salary = view.findViewById<EditText>(R.id.is_edit_salary).text.toString().toDoubleOrNull() ?: 0.0
            val rent = view.findViewById<EditText>(R.id.is_edit_rent).text.toString().toDoubleOrNull() ?: 0.0
            val food = view.findViewById<EditText>(R.id.is_edit_food).text.toString().toDoubleOrNull() ?: 0.0

            val bundle = Bundle().apply {
                putDouble("salary", salary)
                putDouble("rent", rent)
                putDouble("food", food)
            }
            setFragmentResult("dataKey", bundle)

            parentFragmentManager.beginTransaction()
                .replace(R.id.is_fragment_container, FragmentB())
                .addToBackStack(null).commit()
        }
    }
}