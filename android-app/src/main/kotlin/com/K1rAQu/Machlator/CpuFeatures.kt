package com.K1rAQu.Machlator

import java.io.File

/**
 * Whether the phone's processor knows ARMv8.1's atomic commands (LSE). Mac games for Apple Silicon use them throughout, and
 * ARMv8.0 phones (Cortex-A53 / A73: Snapdragon 680 and 685) close with SIGILL on them (issues 146, 162 and 242).
 * The runtime is now built for ARMv8.0 and LSE-Emu emulates the games' LSE instructions, so this is kept for information
 * only: [OldProcessorActivity.instead] no longer blocks ARMv8.0 phones.
 */
object CpuFeatures {
    /** The kernel's word for LSE in the "Features" lines of /proc/cpuinfo. */
    private const val ATOMICS = "atomics"

    /** True only when [cpuinfo] lists features and the atomic commands are not among them: no list is no answer. */
    fun tooOld(cpuinfo: String): Boolean {
        val lists = cpuinfo.lineSequence().filter { it.startsWith("Features") && ':' in it }
            .map { it.substringAfter(':').trim().split(' ', '\t') }.filter { it.first().isNotEmpty() }.toList()
        return lists.isNotEmpty() && lists.any { ATOMICS !in it }
    }

    val tooOld: Boolean by lazy { runCatching { tooOld(File("/proc/cpuinfo").readText()) }.getOrDefault(false) }
}
