package com.example.baselineprofile

import androidx.benchmark.macro.BaselineProfileMode
import androidx.benchmark.macro.CompilationMode
import androidx.benchmark.macro.FrameTimingMetric
import androidx.benchmark.macro.MacrobenchmarkScope
import androidx.benchmark.macro.StartupMode
import androidx.benchmark.macro.StartupTimingMetric
import androidx.benchmark.macro.junit4.MacrobenchmarkRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Direction
import androidx.test.uiautomator.Until
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * This test class benchmarks the speed of app startup.
 * Run this benchmark to verify how effective a Baseline Profile is.
 * It does this by comparing [CompilationMode.None], which represents the app with no Baseline
 * Profiles optimizations, and [CompilationMode.Partial], which uses Baseline Profiles.
 *
 * Run this benchmark to see startup measurements and captured system traces for verifying
 * the effectiveness of your Baseline Profiles. You can run it directly from Android
 * Studio as an instrumentation test, or run all benchmarks for a variant, for example benchmarkRelease,
 * with this Gradle task:
 * ```
 * ./gradlew :baselineprofile:connectedBenchmarkReleaseAndroidTest
 * ```
 *
 * You should run the benchmarks on a physical device, not an Android emulator, because the
 * emulator doesn't represent real world performance and shares system resources with its host.
 *
 * For more information, see the [Macrobenchmark documentation](https://d.android.com/macrobenchmark#create-macrobenchmark)
 * and the [instrumentation arguments documentation](https://d.android.com/topic/performance/benchmarking/macrobenchmark-instrumentation-args).
 **/
@RunWith(AndroidJUnit4::class)
@LargeTest
class StartupBenchmarks {

    @get:Rule
    val rule = MacrobenchmarkRule()

    @Test
    fun startupCompilationNone() =
        benchmark(CompilationMode.None())

    @Test
    fun startupCompilationBaselineProfiles() =
        benchmark(CompilationMode.Partial(BaselineProfileMode.Require))

    private fun benchmark(compilationMode: CompilationMode) {
        // The application id for the running build variant is read from the instrumentation arguments.
        rule.measureRepeated(
            packageName = InstrumentationRegistry.getArguments().getString("targetAppId")
                ?: throw Exception("targetAppId not passed as instrumentation runner arg"),
            metrics = listOf(StartupTimingMetric()),
            compilationMode = compilationMode,
            startupMode = StartupMode.COLD,
            iterations = 2,
            setupBlock = {
                pressHome()
            },
            measureBlock = {
                startActivityAndWait()

            }
        )
    }

    @Test
    fun scrollAndNavigate() = rule.measureRepeated(
        packageName = InstrumentationRegistry.getArguments().getString("targetAppId")
            ?: throw Exception("targetAppId not passed as instrumentation runner arg"),
        metrics = listOf(FrameTimingMetric()),
        iterations = 2,
        startupMode = StartupMode.WARM
    ) {
//        pressHome()
        startActivityAndWait()
        addElementsAndScrollDown()
    }

    @Test
    fun inputValue() = rule.measureRepeated(
        packageName = InstrumentationRegistry.getArguments().getString("targetAppId")
            ?: throw Exception("targetAppId not passed as instrumentation runner arg"),
        metrics = listOf(FrameTimingMetric()),
        iterations = 2,
        startupMode = StartupMode.WARM
    ) {
//        pressHome()
        startActivityAndWait()
        inputValueTest()
    }
}

fun MacrobenchmarkScope.addElementsAndScrollDown() {
    val button = device.wait(
        Until.findObject(By.text("Click to add elements")),
        5_000
    )
    requireNotNull(button) { "Add elements button not found" }

    val list = device.wait(
        Until.findObject(By.res("item_list")),
        5_000
    )
    requireNotNull(list) { "Item list not found" }

    repeat(30) {
        button.click()
    }

    device.waitForIdle()
    list.setGestureMargin(device.displayWidth / 5)
    list.fling(Direction.DOWN)
    val element30 = device.wait(
        Until.findObject(By.text("Element 30")),
        5_000
    )
    requireNotNull(element30) { "Element 30 not found" }
    element30.click()


    device.waitForIdle()


}

fun MacrobenchmarkScope.inputValueTest() {
    device.waitForIdle()

    val button = device.wait(
        Until.findObject(By.text("Click to add elements")),
        5_000
    )
    requireNotNull(button)

    repeat(3) {
        button.click()
    }

    device.waitForIdle()

    val element1 = device.wait(
        Until.findObject(By.text("Element 1")),
        5_000
    )
    requireNotNull(element1)
    element1.click()

    device.waitForIdle()

    val inputField = device.wait(
        Until.findObject(By.res("OutlinedTextField")),
        5_000
    )
    requireNotNull(inputField) { "Input field not found" }

    inputField.click()

    // wait for keyboard
    device.wait(
        Until.hasObject(By.pkg("com.google.android.inputmethod.latin")),
        5_000
    )

    inputField.text = "Ashutosh"

    device.wait(
        Until.hasObject(By.text("Ashutosh")),
        5_000
    )

    device.pressBack() // close keyboard
    device.waitForIdle()
}
