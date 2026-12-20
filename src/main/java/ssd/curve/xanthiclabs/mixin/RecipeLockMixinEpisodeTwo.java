package ssd.curve.xanthiclabs.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.AbstractCraftingScreenHandler;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ssd.curve.xanthiclabs.classes.RecipeLockData;

@Mixin(CraftingScreenHandler.class)
public abstract class RecipeLockMixinEpisodeTwo extends AbstractCraftingScreenHandler {
    public RecipeLockMixinEpisodeTwo(ScreenHandlerType<?> type, int syncId, int width, int height) {
        super(type, syncId, width, height);
    }

    @Inject(method = "quickMove", at = @At(value = "HEAD"), cancellable = true)
    private void dontQuickmoveIfUnderleveled(PlayerEntity player, int slot, CallbackInfoReturnable<ItemStack> cir) {
        if (slot == 0) {
            // do the thing yeah


            if (RecipeLockData.canICraftThis(player, craftingResultInventory.getStack(0).getItem())) {

            } else {
                cir.setReturnValue(ItemStack.EMPTY);
                cir.cancel();
            }

        }

    }
}
