package com.example.financetracker

class FinanceManager {
    // Formula: Shergilashvili (14 letters) + March (3) = 17%
    private val savingsPercent: Double = 0.17

    fun calculateTotalSavings(model: FinanceModel): Double {
        val remaining = model.salary - (model.rent + model.food)
        return remaining * savingsPercent
    }

    fun hasDeficit(model: FinanceModel): Boolean {
        return (model.rent + model.food) > model.salary
    }
}