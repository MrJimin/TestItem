package io.github.grassproject.soldamcore.item.factory

import io.github.grassproject.soldamcore.item.ItemHandler
import net.momirealms.craftengine.bukkit.api.CraftEngineItems
import net.momirealms.craftengine.core.util.Key
import org.bukkit.inventory.ItemStack
import kotlin.collections.component1
import kotlin.collections.component2
import kotlin.text.split

object CEFactory : ItemHandler.Factory {
    override fun create(id: String): ItemStack? {
        val (namespace, key) = id.split(":").takeIf { it.size == 2 } ?: return null
        return CraftEngineItems.byId(Key(namespace, key))?.buildItemStack()
    }
}