package ssd.curve.xanthiclabs.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.CraftingResultSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ssd.curve.xanthiclabs.classes.RecipeLockData;

@Mixin(CraftingResultSlot.class)
public abstract class RecipeLockMixin extends Slot {
    @Shadow @Final private PlayerEntity player;

    public RecipeLockMixin(Inventory inventory, int index, int x, int y) {
        super(inventory, index, x, y);
    }

    @Inject(method = "takeStack", at = @At(value = "HEAD"), cancellable = true)
    private void dontTakeIfUnderleveld(int amount, CallbackInfoReturnable<ItemStack> cir) {
        if (RecipeLockData.canICraftThis(this.player, this.inventory.getStack(this.id).getItem())) {

        } else {
            cir.setReturnValue(ItemStack.EMPTY);
            cir.cancel();
        }


    }


}
