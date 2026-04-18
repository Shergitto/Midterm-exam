package com.example.financetracker

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResultListener

class FragmentB : Fragment(R.layout.fragment_b) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val identity = view.findViewById<TextView>(R.id.is_tv_identity)
        val result = view.findViewById<TextView>(R.id.is_tv_result)

        identity.text = "Irakli Shergilashvili | Born: 2002"

        setFragmentResultListener("dataKey") { _, bundle ->
            val model = FinanceModel(bundle.getDouble("salary"), bundle.getDouble("rent"), bundle.getDouble("food"))
            val manager = FinanceManager()

            if (manager.hasDeficit(model)) {
                result.setTextColor(Color.RED)
                result.text = "EXPENSES EXCEED SALARY"
            } else {
                result.setTextColor(Color.GREEN)
                result.text = "Savings (17%): $${String.format("%.2f", manager.calculateTotalSavings(model))}"
            }
        }
    }
}