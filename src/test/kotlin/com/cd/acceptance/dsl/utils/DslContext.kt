package com.cd.acceptance.dsl.utils

class DslContext {
    private val sequenceNumbers = mutableMapOf<String, Int>()
    private val aliases = mutableMapOf<String, String>()

    fun sequenceNumberForName(name: String, start: Int = 1): String {
        return seqForName(name, start, sequenceNumbers)
    }

    fun alias(name: String): String {
        return aliases.getOrPut(name) {
            name + seqForName(name, 1, globalSequenceNumbers)
        }
    }

    private fun seqForName(name: String, start: Int, map: MutableMap<String, Int>): String {
        val value = map.getOrDefault(name, start)
        map[name] = value + 1
        return value.toString()
    }

    companion object {
        private val globalSequenceNumbers = mutableMapOf<String, Int>()
    }
}
