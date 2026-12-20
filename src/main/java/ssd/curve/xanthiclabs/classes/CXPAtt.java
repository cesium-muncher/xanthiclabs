package ssd.curve.xanthiclabs.classes;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import ssd.curve.xanthiclabs.Xanthiclabs;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class CXPAtt {


    public static final int[] cxp_level_values = {
            100, 500, 1000, 2000, 3000,
            5000, 7500, 10000, 15000, 20000,
            25000, 30000, 40000, 50000, 75000};
    public static final double[] cxp_level_share_values = {
            0.1, 0.15, 0.2, 0.3, 0.4,
            0.5, 0.7, 0.8, 0.8, 0.8,
            0.9, 0.9, 0.9 ,0.9 ,0.9};




    public static HashMap<AttachmentType, String> names = new HashMap<>();
    public static HashMap<AttachmentType, Item> item_represent = new HashMap<>();

    public static HashMap<AttachmentType, Integer> pageofclass = new HashMap<>();
    private static AttachmentType<Integer> quickcxpreg(String name, String propername, Item rep, int page) {
        final AttachmentType<Integer> a = AttachmentRegistry.create(
                Identifier.of(Xanthiclabs.MOD_ID, "cxp_" + name),
                builder -> builder
                        .initializer(() -> 0)
                        .persistent(Codec.INT)
                        .copyOnDeath());

        names.put(a, propername);
        item_represent.put(a, rep);
        pageofclass.put(a, page);

        return a;
    }

    private static AttachmentType<Integer> quickcxpreg(String name, String propername) {
        return quickcxpreg(name, propername, Items.BARRIER, 3);
    }
    private static AttachmentType<Integer> quickcxpreg(String name) {
        return quickcxpreg(name, "unnamed class", Items.BARRIER, 3);
    }

    public static final AttachmentType<Integer> cxp_farmer = quickcxpreg("farmer", "Farmer", Items.IRON_HOE, 1);
    public static final AttachmentType<Integer> cxp_builder = quickcxpreg("builder", "Builder", Items.BRICKS, 1);
    public static final AttachmentType<Integer> cxp_miner = quickcxpreg("miner", "Miner", Items.IRON_PICKAXE, 1);
    public static final AttachmentType<Integer> cxp_blacksmith = quickcxpreg("blacksmith", "Blacksmith", Items.ANVIL, 1);
    public static final AttachmentType<Integer> cxp_warrior = quickcxpreg("warrior", "Warrior", Items.IRON_SWORD, 1);

    public static final AttachmentType<Integer> cxp_engineer = quickcxpreg("engineer", "Engineer", Items.IRON_INGOT, 2);
    public static final AttachmentType<Integer> cxp_chemist = quickcxpreg("chemist", "Chemist", Items.EXPERIENCE_BOTTLE, 2);
    public static final AttachmentType<Integer> cxp_tinkerer = quickcxpreg("tinkerer", "Tinkerer", Items.COMPASS, 2);
    public static final AttachmentType<Integer> cxp_doctor = quickcxpreg("doctor", "Doctor", Items.RED_BED, 2);
    public static final AttachmentType<Integer> cxp_cook = quickcxpreg("cook", "Cook", Items.COOKED_CHICKEN, 2);

    public static final AttachmentType<Integer> cxp_artist = quickcxpreg("artist", "Artist", Items.PAINTING, 3);
    public static final AttachmentType<Integer> cxp_rogue = quickcxpreg("rogue", "Rogue", Items.BOW, 3);
    public static final AttachmentType<Integer> cxp_scholar = quickcxpreg("scholar", "Scholar", Items.ENCHANTED_BOOK, 3);
    public static final AttachmentType<Integer> cxp_larper = quickcxpreg("larper", "Larper", Items.BLUE_BANNER, 3);
    public static final AttachmentType<Integer> cxp_cultist = quickcxpreg("cultist", "???", Items.OMINOUS_BOTTLE, 3);
    /*
    CLASS IDEAS YAYAYAY

    medieval:
    farmer
    builder
    miner
    blacksmith
    warrior

    advanced:
    engineer - make advanced machines
    chemist - make new materials, probably mostly nonmetal, also does some bio stuff
    tinkerer - make advanced gadgets/items for location finding and geological survey etc
    doctor - healer rebrand
    cook - does alot of food shit. can make pre-packaged meals that last ages.

    secret/magic:

    artist - useless for first few levels, can later create runes or motivational imagery that gives effects
    rouge - speed, silent chest opening, invis at far distance? ridiculous bow skills
    scholar - can give cxp you have to people nearby like a teacher, later you unlock enchanting
    larper - you can do elections and card tricks and shit, mostly useless
    cultist - you slowly become one with the fog. the fog is coming. the end is nigh.





     */

    public static void init() {
        Xanthiclabs.LOGGER.info("waking up the cxp");
    }



    public static void addCxp(PlayerEntity plr, AttachmentType<Integer> cxp, int amt) {
        if (plr.hasAttached(cxp)) {
            plr.setAttached(cxp, plr.getAttachedOrCreate(cxp) + amt);
        } else {
            plr.setAttached(cxp, amt);
        }


        plr.sendMessage(Text.literal("+" + amt + " " + names.get(cxp) + " CXP. (" + plr.getAttachedOrCreate(cxp) + ")"), true);
    }


    public static void openClassMenu(@Nullable PlayerEntity player, int page) {
        if (player != null) {
            SimpleInventory classinv = new SimpleInventory(54);

            for (int i=1; i<= 5; i++) {
                AttachmentType<Integer> cxp = getCXPfromPageandIndex(page, i);
                int level = getActualLevel(cxp, player);

                classinv.setStack(i-1, makeClassLevelBarThingy(5, level));
                classinv.setStack(i+9-1, makeClassLevelBarThingy(4, level));
                classinv.setStack(i+18-1, makeClassLevelBarThingy(3, level));
                classinv.setStack(i+27-1, makeClassLevelBarThingy(2, level));
                classinv.setStack(i+36-1, makeClassLevelBarThingy(1, level));
                classinv.setStack(17+27+i, make_class_represent(cxp, player));
            }
            ItemStack nextpage = new ItemStack(Items.ARROW);
            ItemStack prevpage = new ItemStack(Items.ARROW);
            nextpage.set(DataComponentTypes.ITEM_NAME, Text.literal("Next Page"));
            prevpage.set(DataComponentTypes.ITEM_NAME, Text.literal("Previous Page"));
            classinv.setStack(53, nextpage);
            classinv.setStack(52, prevpage);

            player.openHandledScreen(new SimpleNamedScreenHandlerFactory(
                    (syncId, playerInventory, player1) -> new ClassMenu(
                            ScreenHandlerType.GENERIC_9X6, syncId, playerInventory, classinv, 6, page
                    ),
                    Text.literal("Class Menu Page " + page))
            );
        }
    }
    public static int getLevelFromCXP(int cxp) {
        int ret = 0;

        for (int n : cxp_level_values) {
            if (n <= cxp) {
                ret++;
            }
        }


        return ret;
    }

    public static int getNextLevelCxpReq(int cxp) {
        int ret = 0;

        for (int n : cxp_level_values) {
            if (n <= cxp) {
                ret++;
            }
        }

        if (ret <= 14) {
            return cxp_level_values[ret];
        } else {
            return 2147483647;
        }

    }

    public static ItemStack make_class_represent(AttachmentType<Integer> cxp, PlayerEntity plr) {
        Item base = item_represent.get(cxp);
        int icxp = plr.getAttachedOrCreate(cxp);
        int lev = getActualLevel(cxp, plr);
        String name = names.get(cxp);

        List<Text> lore = new java.util.ArrayList<>(List.of(
                Text.literal("Level " + lev),
                Text.literal("CXP: " + icxp + "/" + getNextLevelCxpReq(icxp)),
                Text.literal(getNextLevelCxpReq(icxp) - icxp + " more xp required for next level")
        ));
        if (lev != getLevelFromCXP(icxp)) {
            lore.add(Text.literal("!! This class does not have enough percent share! it is being limited from " + getLevelFromCXP(icxp) + " to " + lev));
            lore.add(Text.literal("Needed share:" + ((int) (cxp_level_share_values[getLevelFromCXP(icxp) - 1] * 100)) + "%, Actual share: " + ((int) (100 * getCxpSharePercent(cxp, plr))) + "%"));
        }


        ItemStack rep = new ItemStack(base);
        rep.set(DataComponentTypes.ITEM_NAME, Text.literal(name));
        rep.set(DataComponentTypes.LORE, new LoreComponent(lore));

        return rep;
    }

    public static AttachmentType<Integer> getCXPfromPageandIndex(int page, int i) {
        if (page == 1) {
            switch (i) {
                case 1:
                    return cxp_farmer;
                case 2:
                    return cxp_miner;
                case 3:
                    return cxp_builder;
                case 4:
                    return cxp_blacksmith;
                case 5:
                    return cxp_warrior;
            }
        }
        if (page == 2) {
            switch (i) {
                case 1:
                    return cxp_cook;
                case 2:
                    return cxp_doctor;
                case 3:
                    return cxp_chemist;
                case 4:
                    return cxp_tinkerer;
                case 5:
                    return cxp_engineer;
            }
        }
        if (page == 3) {
            switch (i) {
                case 1:
                    return cxp_larper;
                case 2:
                    return cxp_artist;
                case 3:
                    return cxp_rogue;
                case 4:
                    return cxp_scholar;
                case 5:
                    return cxp_cultist;
            }
        }






        return cxp_larper; // fallback
    }

    public static ItemStack makeClassLevelBarThingy(int height, int level) {
        ItemStack zero = new ItemStack(Items.BLACK_DYE);
        ItemStack one = new ItemStack(Items.RED_DYE);
        ItemStack two = new ItemStack(Items.ORANGE_DYE);
        ItemStack three = new ItemStack(Items.YELLOW_DYE);
        zero.set(DataComponentTypes.ITEM_NAME, Text.literal("Level " + level));
        one.set(DataComponentTypes.ITEM_NAME, Text.literal("Level " + level));
        two.set(DataComponentTypes.ITEM_NAME, Text.literal("Level " + level));
        three.set(DataComponentTypes.ITEM_NAME, Text.literal("Level " + level));
        switch (height) {
            case(1):
                if (level <= 0) {
                    return zero;
                } else if (level >= 3) {
                    return three;
                } else {
                    switch (level) {
                        case (1):
                            return one;
                        case (2):
                            return two;
                    }
                }
            case(2):
                if (level <= 3) {
                    return zero;
                } else if (level >= 6) {
                    return three;
                } else {
                    switch (level) {
                        case (4):
                            return one;
                        case (5):
                            return two;
                    }
                }
            case(3):
                if (level <= 6) {
                    return zero;
                } else if (level >= 9) {
                    return three;
                } else {
                    switch (level) {
                        case (7):
                            return one;
                        case (8):
                            return two;
                    }
                }
            case(4):
                if (level <= 9) {
                    return zero;
                } else if (level >= 12) {
                    return three;
                } else {
                    switch (level) {
                        case (10):
                            return one;
                        case (11):
                            return two;
                    }
                }
            case(5):
                if (level <= 12) {
                    return zero;
                } else if (level >= 15) {
                    return three;
                } else {
                    switch (level) {
                        case (13):
                            return one;
                        case (14):
                            return two;
                    }
                }


            }



        return zero;
    }


    public static AttachmentType<Integer>[] getClassesInPack(int page) {
        switch (page) {
            case(1):
                return new AttachmentType[]{cxp_farmer, cxp_miner, cxp_builder, cxp_blacksmith, cxp_warrior};
            case(2):
                return new AttachmentType[]{cxp_cook, cxp_doctor, cxp_chemist, cxp_tinkerer, cxp_engineer};
            case(3):
                return new AttachmentType[]{cxp_larper, cxp_artist, cxp_rogue, cxp_scholar, cxp_cultist};
        }
        return new AttachmentType[]{cxp_farmer, cxp_miner, cxp_builder, cxp_blacksmith, cxp_warrior};
    }
    public static double getCxpSharePercent(AttachmentType<Integer> chosen, PlayerEntity plr) {
        AttachmentType<Integer>[] classestoshare = getClassesInPack(pageofclass.get(chosen));

        int chosencxpshare = plr.getAttachedOrCreate(chosen);
        int totalcxpshare = 0;
        for (int i=0; i<= 4; i++) {
            totalcxpshare += plr.getAttachedOrCreate(classestoshare[i]);
        }
        if (totalcxpshare == 0) {
            return 1.0;
        }

        return ((double) chosencxpshare)/totalcxpshare;

    }
    public static int getHighestPossibleLevelFromPercent(double percent) {
        int ret = 0;
        for (double n : cxp_level_share_values) {
            if (n <= percent) {
                ret++;
            }
        }
        return ret;
    }
    public static int getActualLevel(AttachmentType<Integer> chosen, PlayerEntity plr) {
        double percent = getCxpSharePercent(chosen, plr);
        int highestpossiblelevel = getHighestPossibleLevelFromPercent(percent);
        int cxplevel = getLevelFromCXP(plr.getAttachedOrCreate(chosen));
        return Math.min(cxplevel, highestpossiblelevel); // i think this is right but im not sure
    }


    public static AttachmentType getCxpFromName(String inpname) {
        AtomicReference<AttachmentType> ret = new AtomicReference<>(); // ?? ok intellij
        names.forEach((cxp, name) -> {
            if (name.toLowerCase().equals(inpname.toLowerCase())) {
                ret.set(cxp);
            }
        });


        return ret.get();
    }


}
