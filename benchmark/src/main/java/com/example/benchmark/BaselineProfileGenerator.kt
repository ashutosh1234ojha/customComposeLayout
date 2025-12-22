package com.example.benchmark

import androidx.benchmark.macro.FrameTimingMetric
import androidx.benchmark.macro.StartupMode
import androidx.benchmark.macro.junit4.BaselineProfileRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BaselineProfileGenerator {

    @get:Rule
    val baselineRule= BaselineProfileRule()

    @Test
    fun generateBaselineProfile() = baselineRule.collect(
        packageName = "com.example.customComposeLayout")
    {
        pressHome()
        startActivityAndWait()
        addElementsAndScrollDown()

    }

    @Test
    fun scrollAndNavigate() = baselineRule.collect(
        packageName = "com.example.customComposeLayout",
    ) {
        pressHome()
        startActivityAndWait()
        addElementsAndScrollDown()
    }
}