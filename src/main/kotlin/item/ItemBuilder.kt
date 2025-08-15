package io.github.grassproject.soldamcore.item

import com.Zrips.CMI.commands.list.itemname
import io.github.grassproject.soldamcore.util.pdc.get
import io.github.grassproject.soldamcore.util.pdc.remove
import io.github.grassproject.soldamcore.util.pdc.set
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.TextDecoration
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.enchantments.Enchantment
import org.bukkit.inventory.ItemFlag
import org.bukkit.inventory.ItemRarity
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.ItemMeta
import org.bukkit.persistence.PersistentDataType
import kotlin.collections.addAll
import kotlin.collections.forEach
import kotlin.collections.map

class ItemBuilder(private var itemStack: ItemStack) {

    var itemMeta: ItemMeta = itemStack.itemMeta

    constructor(material: Material) : this(ItemStack(material))

    constructor(id: String) : this(ItemHandler.createItem(id))

    fun <T : Any, Z : Any> setPDC(
        namespacedKey: NamespacedKey,
        persistentDataType: PersistentDataType<T, Z>,
        value: Z
    ): ItemBuilder {
        itemMeta[namespacedKey, persistentDataType] = value
        return this
    }

    fun <T : Any, Z : Any> getPDC(
        namespacedKey: NamespacedKey,
        persistentDataType: PersistentDataType<T, Z>
    ): Z? = itemMeta[namespacedKey, persistentDataType]

    fun hasPDC(): Boolean {
        return !itemMeta.persistentDataContainer.isEmpty
    }

    fun removePDC(namespacedKey: NamespacedKey): ItemBuilder {
        itemMeta.remove(namespacedKey)
        return this
    }

    fun type(type: Material): ItemBuilder {
        itemStack = ItemStack(type).clone()
        itemMeta = itemStack.itemMeta
        return this
    }

    fun type(type: ItemStack): ItemBuilder {
        itemStack = type.clone()
        itemMeta = itemStack.itemMeta
        return this
    }

    fun amount(amount: Int): ItemBuilder {
        itemStack.amount = amount
        return this
    }

    fun itemName(itemName: Component?): ItemBuilder {
        val styledName = itemName?.decorationIfAbsent(
            TextDecoration.ITALIC,
            TextDecoration.State.FALSE
        )?.colorIfAbsent(NamedTextColor.WHITE)
        itemMeta.itemName(styledName)
        // itemMeta.customName(styledName)
        return this
    }

    fun customName(customName: Component): ItemBuilder {
        val styledName = customName.decorationIfAbsent(
            TextDecoration.ITALIC,
            TextDecoration.State.FALSE
        ).colorIfAbsent(NamedTextColor.WHITE)
        itemMeta.customName(styledName)
        return this
    }

    fun lore(lore: List<Component>?): ItemBuilder {
        val styledLore = lore?.map { it.decorationIfAbsent(
            TextDecoration.ITALIC, TextDecoration.State.FALSE
        ) }
        itemMeta.lore(styledLore)
        return this
    }

    fun unbreakable(unbreakable: Boolean): ItemBuilder {
        itemMeta.isUnbreakable = unbreakable
        return this
    }

    fun addItemFlags(vararg itemFlags: ItemFlag): ItemBuilder {
        itemMeta.itemFlags.addAll(itemFlags)
        return this
    }

    fun addEnchantments(enchantments: Map<Enchantment?, Int?>): ItemBuilder {
        enchantments.forEach { (enchant, level) ->
            if (enchant != null) {
                itemMeta.addEnchant(enchant, level ?: 1, true)
            }
        }
        return this
    }

    fun rarity(rarity: ItemRarity): ItemBuilder {
        itemMeta.setRarity(rarity)
        return this
    }

    //
    fun hideTooltip(hideTooltip: Boolean): ItemBuilder {
        itemMeta.isHideTooltip = hideTooltip
        return this
    }

    fun unstackable(unstackable: Boolean): ItemBuilder {
        if (unstackable) maxStackSize(1)
        return this
    }

    fun maxStackSize(size: Int?): ItemBuilder {
        itemMeta.setMaxStackSize(size ?: itemStack.type.maxStackSize)
        return this
    }

    //

    fun tooltipStyle(tooltipStyle: NamespacedKey): ItemBuilder {
        itemMeta.tooltipStyle = tooltipStyle
        return this
    }

    fun itemModel(itemModel: NamespacedKey): ItemBuilder {
        itemMeta.itemModel = itemModel
        return this
    }

    fun enchantable(enchantable: Int): ItemBuilder {
        itemMeta.setEnchantable(enchantable)
        return this
    }

    fun glider(glider: Boolean): ItemBuilder {
        itemMeta.isGlider = glider
        return this
    }

    fun build(): ItemStack {
        val result = itemStack.clone()
        result.itemMeta = itemMeta
        return result
    }

}