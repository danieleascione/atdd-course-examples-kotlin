package com.cd.acceptance.dsl.utils

@Retention(AnnotationRetention.RUNTIME)
annotation class Channel(vararg val value: Channels = [Channels.Unknown])
