package io.github.grassproject.soldamcore.item

import org.bukkit.configuration.ConfigurationSection

abstract class AbstractItemParser(val key: String) {
    abstract fun apply(section: ConfigurationSection, item: ItemBuilder)
}

object ParserRegistry {
    private val parsers = mutableMapOf<String, AbstractItemParser>()

    val allParsers get() = parsers.values

    fun register(parser: AbstractItemParser) {
        parsers[parser.key] = parser
    }
}