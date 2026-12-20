package ssd.curve.xanthiclabs.classes;

import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class RecipeLockData {
    public static List<RecipeLockData> recipes = new ArrayList<>();

    private Item i;
    private AttachmentType<Integer> cxp;
    private int level;
    public RecipeLockData(Item i, AttachmentType<Integer> cxp, int level) {
        this.i = i;
        this.cxp = cxp;
        this.level = level;
    }
    public static RecipeLockData lockRecipe(Item i, AttachmentType<Integer> cxp, int level) {
        RecipeLockData r = new RecipeLockData(i, cxp, level);
        recipes.add(r);
        return r;
    }

    public static RecipeLockData getFromItem(Item i) {
        for (RecipeLockData r : recipes) {
            if (r.i == i) {
                return r;
            }
        }
        return null;
    }

    public static boolean canICraftThis(PlayerEntity plr, Item i) {
        RecipeLockData r = getFromItem(i);
        if (r != null) {
            if (CXPAtt.getActualLevel(r.cxp, plr) < r.level) {
                plr.sendMessage(Text.literal("This craft requires " + CXPAtt.names.get(r.cxp) + " level " + r.level), false);
                return false; // nuh uh
            }
        }

        return true;
    }
}
