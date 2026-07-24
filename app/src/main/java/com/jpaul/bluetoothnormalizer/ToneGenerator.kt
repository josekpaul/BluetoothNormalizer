package com.jpaul.bluetoothnormalizer

import kotlin.math.PI
import kotlin.math.sin

object ToneGenerator {
    const val SAMPLE_RATE = 48_000
    const val FREQUENCY_HZ = 20.0

    // ~-54 dBFS: non-silent to the A2DP encoder and the headset's silence
    // detector, but inaudible at 20 Hz. If a headset still sleeps, raise
    // this to 0.005-0.01.
    const val AMPLITUDE = 0.002

    private const val PERIODS = 10

    // Whole number of periods so the looped buffer is click-free.
    fun generate(): ShortArray {
        val samplesPerPeriod = (SAMPLE_RATE / FREQUENCY_HZ).toInt()
        val total = samplesPerPeriod * PERIODS
        return ShortArray(total) { i ->
            (sin(2.0 * PI * FREQUENCY_HZ * i / SAMPLE_RATE) * AMPLITUDE * Short.MAX_VALUE)
                .toInt().toShort()
        }
    }
}
