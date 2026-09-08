package de.corneliusmay.silkspawners.api;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public interface Bukkit {

    Block getTargetBlock(Player player);

    /**
     * Returns both hands as {@code [mainHand, offHand]}.
     *
     * @deprecated Unsafe for decisions that depend on which hand triggered the
     * action: scanning both hands allows a modded client to place with one hand
     * while the plugin reads from the other. Use {@code BlockPlaceEvent#getItemInHand()},
     * {@code PlayerInteractEvent#getItem()} with {@code getHand()}, or
     * {@code Player#getInventory().getItemInMainHand()} directly.
     */
    @Deprecated
    ItemStack[] getItemsInHand(Player player);

    Material getSpawnerMaterial();

}
