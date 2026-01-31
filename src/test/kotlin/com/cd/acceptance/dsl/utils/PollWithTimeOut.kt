package com.cd.acceptance.dsl.utils

import org.openqa.selenium.WebElement
import java.util.function.IntConsumer
import java.util.function.Supplier

class PollWithTimeOut {
    private var duration: Long = 0
    private var waitDuration: Long = 10L
    private var start: Long = 0

    fun atMost(millis: Long): PollWithTimeOut {
        duration = millis
        return this
    }

    fun until(supplier: Supplier<List<WebElement>>, consumer: IntConsumer) {
        var found: List<WebElement>
        start = System.currentTimeMillis()

        do {
            found = supplier.get()
        } while (found.isEmpty() && !timedOut())

        consumer.accept(found.size)
    }

    private fun timedOut(): Boolean {
        val now = System.currentTimeMillis()
        val isTimedOut = now - start >= duration

        if (!isTimedOut) {
            try {
                Thread.sleep(waitDuration)
            } catch (e: InterruptedException) {
                // Intentionally Ignored
            }
        }

        return isTimedOut
    }

    companion object {
        @JvmStatic
        fun await(): PollWithTimeOut {
            return PollWithTimeOut()
        }
    }
}
