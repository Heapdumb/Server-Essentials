package net.heapdumb.essentials.core.item;

import net.heapdumb.essentials.core.text.TextUtil;
import net.heapdumb.essentials.core.util.Log;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class ItemBuilder {

    private String name;
    private List<String> lore;
    private Material material;

    public static ItemBuilder buildItem() {
        return new ItemBuilder();
    }

    public ItemBuilder setItem(Material material) {
        this.material = material;
        return this;
    }

    public ItemBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public ItemBuilder setLore(List<String> lore) {
        this.lore = lore;
        return this;
    }

    public ItemStack build() {
        if (material == null) {
            Log.error("Material wurde nicht gesetzt!");
            throw new IllegalStateException();
        }

        ItemStack item = new ItemStack(material);

        ItemMeta itemMeta = item.getItemMeta();

        if (name != null) itemMeta.displayName(toComponent(name));
        if (lore != null) itemMeta.lore(lore.stream().map(this::toComponent).toList());

        item.setItemMeta(itemMeta);

        return item;
    }

    private Component toComponent(String text) {
        return TextUtil.toComponent(text)
                .decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE);
    }
}
