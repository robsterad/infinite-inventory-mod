package com.robsterad.infiniteinv.inventory;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;

/**
 * Decides which container slots may be deposited into the infinite inventory.
 *
 * Shared by the client (to leave the click to vanilla) and the server (which is
 * authoritative and must reject a forged or stale request).
 */
public final class DepositRules {

    private DepositRules() {}

    /**
     * A slot can be deposited from only if the player could both pick its item up
     * and put it back, which is exactly {@link Slot#allowModification(Player)}.
     *
     * This excludes every output slot (crafting/furnace/villager/anvil/smithing/
     * grindstone/stonecutter/loom/cartography/crafter results all refuse
     * {@code mayPlace}). Those slots only pay for their item (consume
     * ingredients, XP, trades) in {@code onTake}, so emptying them directly
     * duplicated the result. It also excludes slots the player cannot take from,
     * such as armor with Curse of Binding.
     */
    public static boolean canDeposit(Slot slot, Player player) {
        return slot != null
                && player != null
                && slot.hasItem()
                && slot.allowModification(player);
    }
}
