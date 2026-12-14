package ssd.curve.xanthiclabs.classes;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public class ClassMenu extends GenericContainerScreenHandler {
    public int page;
    public ClassMenu(ScreenHandlerType<?> type, int syncId, PlayerInventory playerInv, SimpleInventory inv, int rows, int page) {
        super(type, syncId, playerInv, inv, rows);
        this.page = page;

    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true; // Required so the GUI doesn't immediately close without a real chest block
    }

    @Override
    public void onSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) {
        // Check if the click is inside the top chest inventory (slots 0 to 26)
        if (slotIndex >= 0 && slotIndex < 54) {
            if (slotIndex == 53) {
                page++;
                if (page == 4) {
                    page = 1;
                }
                CXPAtt.openClassMenu(player, page);
            }
            if (slotIndex == 52) {
                page--;
                if (page == 0) {
                    page = 3;
                }
                CXPAtt.openClassMenu(player, page);
            }
            // Return early without calling super() to block item pickup/movement
            return;
        }

        // Optional: block shift-clicking items from the player's bottom inventory into the fake chest
        if (actionType == SlotActionType.QUICK_MOVE) {
            return;
        }

        super.onSlotClick(slotIndex, button, actionType, player);
    }
}