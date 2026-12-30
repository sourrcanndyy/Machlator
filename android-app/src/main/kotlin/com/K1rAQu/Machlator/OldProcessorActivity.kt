package com.K1rAQu.Machlator

import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView

/**
 * Information page for ARMv8.0 phones ([CpuFeatures]). Since 0.6.63 the launcher no longer blocks these phones: LSE
 * instructions are emulated by LSE-Emu, so the page is not opened automatically and players can still try to run games.
 */
class OldProcessorActivity : Activity() {
    companion object {
        /** Warning only: never blocks the launcher, so ARMv8.0 devices can still try to run games. */
        fun instead(@Suppress("UNUSED_PARAMETER") from: Activity): Boolean = false
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        LauncherTheme.apply(this)
        super.onCreate(savedInstanceState)
        L10n.load(this)
        val ui = UiKit(this, oncePerPress = true)
        ui.fullScreen(window)
        val chip = "${Build.SOC_MANUFACTURER} ${Build.SOC_MODEL}".replace(Build.UNKNOWN, "").trim().ifEmpty { Build.HARDWARE }
        val box = ui.panel()
        box.addView(ui.header("", str(R.string.processor_too_old)))
        box.addView(ui.body(str(R.string.processor_too_old_about, chip), Ui.TEXT, 14.5f))
        box.addView(ui.primary(str(R.string.close)) { finishAndRemoveTask() }, ui.full(box, 16))
        val side = ui.px(16)
        val width = minOf(ui.px(520), resources.displayMetrics.widthPixels - 2 * side)
        setContentView(ScrollView(this).apply {
            setBackgroundColor(Ui.BG)
            isFillViewport = true
            addView(LinearLayout(context).apply {
                gravity = Gravity.CENTER
                setPadding(side, side, side, side)
                addView(box, LinearLayout.LayoutParams(width, ViewGroup.LayoutParams.WRAP_CONTENT))
            }, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        })
    }
}
