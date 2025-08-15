package io.github.grassproject.soldamcore.item

import io.github.grassproject.soldamcore.api.SoldamItems
import io.github.grassproject.soldamcore.util.toMiniMessage
import io.papermc.paper.registry.RegistryAccess
import io.papermc.paper.registry.RegistryKey
import org.bukkit.NamespacedKey
import org.bukkit.configuration.ConfigurationSection
import org.bukkit.inventory.ItemFlag
import org.bukkit.inventory.ItemRarity
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType

class ItemParser(private val section: ConfigurationSection) {

    fun buildItem(id: String? = null): ItemBuilder {
        println(section.getString("material")!!)
        println(section.getString("material")!!)
        println(section.getString("material")!!)
        println(section.getString("material")!!)
        println(section.getString("material")!!)
        println(ItemHandler.createItem(section.getString("material")!!))
        val builder = ItemBuilder(section.getString("material")!!)

        applyBasicConfig(builder)

        applyVanillaConfig(builder)

        applyComponents(builder)

        applyCustomParsers(builder)

        id?.let { builder.setPDC(SoldamItems.ITEM_ID, PersistentDataType.STRING, it) }

        return builder
    }

    private fun applyBasicConfig(item: ItemBuilder) {
        section.getString("item_name")?.takeIf { it.isNotBlank() }?.let { item.itemName(it.toMiniMessage()) }
        section.getString("custom_name")?.takeIf { it.isNotBlank() }?.let { item.customName(it.toMiniMessage()) }
        section.getStringList("lore").takeIf { it.isNotEmpty() }?.map { it.toMiniMessage() }?.let(item::lore)
        item.unbreakable(section.getBoolean("unbreakable", false))
        item.unstackable(section.getBoolean("unstackable", false))
    }

    private fun applyVanillaConfig(item: ItemBuilder) {
        section.getStringList("ItemFlags")
            .mapNotNull { runCatching { ItemFlag.valueOf(it.uppercase()) }.getOrNull() }
            .takeIf { it.isNotEmpty() }?.let { item.addItemFlags(*it.toTypedArray()) }

        section.getConfigurationSection("Enchantments")?.let { enchSection ->
            val enchantments = enchSection.getKeys(false).associate { enchName ->
                val enchant = RegistryAccess.registryAccess()
                    .getRegistry(RegistryKey.ENCHANTMENT)
                    .get(NamespacedKey.minecraft(enchName.lowercase()))
                enchant to enchSection.getInt(enchName, 1)
            }
            if (enchantments.isNotEmpty()) item.addEnchantments(enchantments)
        }

        section.getString("rarity")?.uppercase()?.let { runCatching { ItemRarity.valueOf(it) }.getOrNull() }?.let(item::rarity)
        item.glider(section.getBoolean("Glider", false))
        item.maxStackSize(section.get("max_stack_size") as? Int)
    }

    private fun applyComponents(item: ItemBuilder) {
        section.getConfigurationSection("Components")?.let { components ->
            components.getBoolean("hide_tooltip", false).let { item.hideTooltip(it) }
            components.getString("tooltip_style")?.let(NamespacedKey::fromString)?.let(item::tooltipStyle)
            components.getString("item_model")?.let(NamespacedKey::fromString)?.let(item::itemModel)
            components.getInt("enchantable").takeIf { it > 0 }?.let(item::enchantable)
        }
    }

    private fun applyCustomParsers(item: ItemBuilder) {
        ParserRegistry.allParsers
            .filter { section.contains(it.key) }
            .forEach { it.apply(section, item) }
    }

//    fun buildItem(id: String?): ItemBuilder {
//        val materialName = section.getString("material")!!
//        val item = ItemBuilder(materialName)
//        return applyConfig(item, id)
//    }

//
//    fun applyConfig(item: ItemBuilder, id: String? = null): ItemBuilder {
//
//        section.getString("item_name")
//            ?.takeIf { it.isNotBlank() }
//            ?.let { item.itemName(it.toMiniMessage()) }
//
//        section.getStringList("lore")
//            .takeIf { it.isNotEmpty() }
//            ?.map { it.toMiniMessage() }
//            ?.let(item::lore)
//
//        item.unbreakable(section.getBoolean("unbreakable", false))
//        item.unstackable(section.getBoolean("unstackable", false))
//
//        parseDataComponents(item)
//        parseVanillaSections(item)
//
//        ParserRegistry.allParsers
//            .filter { section.contains(it.key) }
//            .forEach { it.apply(section, item) }
//
//        id?.let { item.setPDC(SoldamItems.ITEM_ID, PersistentDataType.STRING, it) }
//
//        return item
//    }
//
//    private fun parseVanillaSections(item: ItemBuilder) {
//        section.getStringList("ItemFlags")
//            .mapNotNull { runCatching { ItemFlag.valueOf(it.uppercase()) }.getOrNull() }
//            .takeIf { it.isNotEmpty() }
//            ?.let { item.addItemFlags(*it.toTypedArray()) }
//
//        section.getConfigurationSection("Enchantments")?.let { enchSection ->
//            val enchantments = enchSection.getKeys(false).associate { enchName ->
//                val enchant = RegistryAccess.registryAccess()
//                    .getRegistry(RegistryKey.ENCHANTMENT)
//                    .get(NamespacedKey.minecraft(enchName.lowercase()))
//                enchant to enchSection.getInt(enchName, 1)
//            }
//
//            if (enchantments.isNotEmpty()) {
//                item.addEnchantments(enchantments)
//            }
//        }
//
//        section.getString("rarity")
//            ?.uppercase()
//            ?.let { runCatching { ItemRarity.valueOf(it) }.getOrNull() }
//            ?.let(item::rarity)
//
//        item.glider(section.getBoolean("Glider", false))
//        item.maxStackSize(section.get("max_stack_size") as? Int)
//
//    }
//
//    private fun parseDataComponents(item: ItemBuilder) {
//        section.getConfigurationSection("Components")
//            ?.let { handleLegacyComponents(item, it) }
//    }
//
//    fun handleLegacyComponents(item: ItemBuilder, components: ConfigurationSection) {
//        components.getBoolean("hide_tooltip", false).let { item.hideTooltip(it) }
//
//        components.getString("tooltip_style")
//            ?.let(NamespacedKey::fromString)
//            ?.let(item::tooltipStyle)
//
//        components.getString("item_model")
//            ?.let(NamespacedKey::fromString)
//            ?.let(item::itemModel)
//
//        components.getInt("enchantable")
//            .takeIf { it > 0 }
//            ?.let(item::enchantable)
//
//    }

}