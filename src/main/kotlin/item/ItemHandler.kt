package io.github.grassproject.soldamcore.item

import io.github.grassproject.soldamcore.item.factory.*
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

object ItemHandler {

    fun createItem(id: String): ItemStack {
        val itemType = id.substringBefore(":").lowercase()
        val itemValue = id.substringAfter(":", missingDelimiterValue = id)

        return when (itemType) {
            "hdb" -> HDBFactory.create(itemValue)
            "ia", "itemsadder" -> IAFactory.create(itemValue)
            "nexo" -> NexoFactory.create(itemValue)
            "ce" -> CEFactory.create(itemValue)
            "minecraft" -> Material.matchMaterial(itemValue.uppercase())?.let { ItemStack(it) }
            else -> Material.matchMaterial(id.uppercase())?.let { ItemStack(it) }
        } ?: ItemStack(Material.PAPER)

    }

//    fun createItem(id: String): ItemStack {
//        val itemType = id.substringBefore(":").lowercase()
//        val itemValue = id.substringAfter(":", missingDelimiterValue = id)
//
//        val result = when (itemType) {
//            "hdb" -> HDBFactory.create(itemValue)
//            "ia", "itemsadder" -> IAFactory.create(itemValue)
//            "nexo" -> NexoFactory.create(itemValue)
//            "ce" -> CEFactory.create(itemValue)
//            "minecraft" -> Material.matchMaterial(itemValue.uppercase())?.let { ItemStack(it) }
//            else -> Material.matchMaterial(id.uppercase())?.let { ItemStack(it) }
//        }
//
//        return result ?: run {
//            println("아이템 [$id] 생성 실패! 기본 PAPER 반환.")
//            println("$itemType:$itemValue")
//            ItemStack(Material.PAPER)
//        }
//    }

    interface Factory {
        fun create(id: String): ItemStack?
    }

}