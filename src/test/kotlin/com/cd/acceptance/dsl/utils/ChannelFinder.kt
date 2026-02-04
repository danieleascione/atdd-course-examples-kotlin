package com.cd.acceptance.dsl.utils

import org.junit.Test
import kotlin.reflect.KFunction
import kotlin.reflect.full.findAnnotation
import kotlin.reflect.full.functions

object ChannelFinder {
    @JvmStatic
    fun listChannels(): List<String> {
        val testMethod = findTestMethod()

        return if (testMethod != null) {
            val channelAnnotation = testMethod.findAnnotation<Channel>()
            channelAnnotation?.value?.map { it.name } ?: listOf("default")
        } else {
            listOf("default")
        }
    }

    private fun findTestMethod(): KFunction<*>? {
        val stackTrace = Throwable().fillInStackTrace().stackTrace

        return stackTrace.drop(1).firstNotNullOfOrNull { element ->
            runCatching {
                val kClass = Class.forName(element.className).kotlin
                kClass.functions.find { function ->
                    function.name == element.methodName &&
                        function.findAnnotation<Test>() != null
                }
            }.getOrNull()
        }
    }
}
