package com.cd.acceptance.dsl.utils

import org.junit.Test
import java.lang.reflect.Method

object ChannelFinder {
    @JvmStatic
    fun listChannels(): List<String> {
        val channels = mutableListOf<String>()
        val testMethod = findTestMethod()

        if (testMethod != null) {
            val c = testMethod.getAnnotation(Channel::class.java)
            for (channel in c.value) {
                channels.add(channel.name)
            }
        } else {
            channels.add("default")
        }

        return channels
    }

    private fun findTestMethod(): Method? {
        val elements = Throwable().fillInStackTrace().stackTrace

        for (i in 1 until elements.size) {
            val element = elements[i]

            try {
                val clz = Class.forName(element.className)
                val method = clz.getMethod(element.methodName)

                for (annotation in method.annotations) {
                    if (annotation.annotationClass.java == Test::class.java) {
                        return method
                    }
                }
            } catch (ignored: NoSuchMethodException) {
            } catch (ignored: SecurityException) {
            } catch (ignored: ClassNotFoundException) {
            }
        }
        return null
    }
}
