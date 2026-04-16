package com.xlabs.dailyease.bmicalculator.utils

// CM → Meter
fun cmToMeters(cm: Double) = cm / 100.0

// Inches → Meter
fun inchesToMeters(inches: Double) = inches * 0.0254

// Pounds → KG
fun lbsToKg(lbs: Double) = lbs * 0.453592

// Feet + Inches → Meter (BEST & CORRECT)
fun feetInchesToMeters(feet: Int, inches: Int): Double {
    val safeInches = inches.coerceIn(0, 11)   // ✅ prevent wrong input
    val totalInches = (feet * 12) + safeInches
    return totalInches * 0.0254
}