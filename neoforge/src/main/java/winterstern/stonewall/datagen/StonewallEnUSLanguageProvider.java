package winterstern.stonewall.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.SWBiomeTags;
import winterstern.stonewall.init.registry.SWBlockTags;
import winterstern.stonewall.init.registry.SWItemTags;
import winterstern.stonewall.init.registry.SWTabs;
import winterstern.stonewall.services.NeoForgeRegistryHelper;

import java.util.Arrays;

public class StonewallEnUSLanguageProvider extends LanguageProvider {
    public StonewallEnUSLanguageProvider(PackOutput output) {
        super(output, Constants.MOD_ID, "en_us");
    }

    protected Iterable<Block> getKnownBlocks() {
        return NeoForgeRegistryHelper.BLOCKS.getEntries()
                .stream()
                .map(entry ->(Block) entry.value())
                .toList();
    }

    protected Iterable<Item> getKnownItems() {
        return NeoForgeRegistryHelper.ITEMS.getEntries()
                .stream()
                .map(entry ->(Item) entry.value())
                .toList();
    }

    public static String formatString(String input) {
        String replaced = input.replace('_', ' ');
        String reformatted = "";
        String readjusted = "";

        if (replaced.startsWith("tag.worldgen.biome.c.")) {
            reformatted = replaced.replace("tag.worldgen.biome.c.", "");
        } else if (replaced.startsWith("tag.worldgen.biome.stonewall.")) {
            reformatted = replaced.replace("tag.worldgen.biome.stonewall.", "");
        } else if (replaced.startsWith("tag.block.c.")) {
            reformatted = replaced.replace("tag.block.c.", "");
        } else if (replaced.startsWith("tag.block.stonewall.")) {
            reformatted = replaced.replace("tag.block.stonewall.", "");
        } else if (replaced.startsWith("tag.item.c.")) {
            reformatted = replaced.replace("tag.item.c.", "");
        } else if (replaced.startsWith("tag.item.stonewall.")) {
            reformatted = replaced.replace("tag.item.stonewall.", "");
        } else if (replaced.startsWith("item.stonewall.")) {
            reformatted = replaced.replace("item.stonewall.", "");
        } else if (replaced.startsWith("block.stonewall.")) {
            reformatted = replaced.replace("block.stonewall.", "");
        } else {
            reformatted = replaced.replace('.', ' ');
        }

        if (reformatted.contains("/")) {
            if (reformatted.contains("cobblestones/")) {
                readjusted = reformatted.replace("cobblestones/", "") + " cobblestones";
            } else if (reformatted.contains("sandstone/")) {
                if (reformatted.contains("sandstone/soul")) {
                    readjusted = reformatted.replace("sandstone/soul", "soul sandstone");
                } else if (reformatted.contains("sandstone/red")) {
                    readjusted = reformatted.replace("sandstone/red", "red sandstone");
                } else if (reformatted.contains("sandstone_uncolored")) {
                    readjusted = reformatted.replace("sandstone/uncolored", "uncolored sandstone");
                } else {
                    readjusted = reformatted.replace("/", " ");
                }
            } else if (reformatted.contains("ores/")) {
                readjusted = reformatted.replace("ores/", "") + " ores";
            } else if (reformatted.contains("ground/")) {
                readjusted = reformatted.replace("ground/", "");
            } else if (reformatted.contains("gems/")) {
                readjusted = reformatted.replace("gems/", "") + " gems";
            }
        } else if (reformatted.contains("blacklist")) {
            readjusted = "blacklisted for " + reformatted.replace(" blacklist", "");
        } else if (reformatted.contains("whitelist")) {
            readjusted = "whitelisted for " + reformatted.replace(" whitelist", "");
        } else if (reformatted.equals("mossy")) {
            readjusted = "mossy blocks";
        } else if (reformatted.contains("lapis")) {
            readjusted = reformatted.replace("lapis", "lapis lazuli");
        } else if (reformatted.equals("malachite block")) {
            readjusted = "block of malachite";
        } else {
            readjusted = reformatted;
        }

        String[] words = readjusted.split(" ");

        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                if (word.equals("of") || word.equals("with")) {
                    result.append(word).append(" ");
                } else {
                    result.append(Character.toUpperCase(word.charAt(0)))
                            .append(word.substring(1))
                            .append(" ");
                }
            }
        }
        return result.toString().trim();
    }

    private void add (Component component, String value) {
        if (component.getContents() instanceof TranslatableContents translatableContents) {
            add(translatableContents.getKey(), value);
        }
    }


    @Override
    protected void addTranslations() {
        getKnownBlocks().forEach(
                block -> {
                    this.add(block, formatString(block.getDescriptionId()));
                }
        );
        getKnownItems().forEach(
                item -> {
                    this.add(item, formatString(item.getDescriptionId()));
                }
        );
        for (TagKey<Biome> biomeTag : SWBiomeTags.allBiomeTags()) {
            add(biomeTag, formatString(biomeTag.location().getPath()));
        }
        for (TagKey<Block> blockTag : SWBlockTags.allBlockTags()) {
            if (blockTag != SWBlockTags.NS_MIRROR_CHERT_ORE_REPLACEABLE) add(blockTag, formatString(blockTag.location().getPath()));
        }
        for (TagKey<Item> itemTag : SWItemTags.allItemTags()) {
            add(itemTag, formatString(itemTag.location().getPath()));
        }

        add(SWTabs.STONEWALL_TAB.get().getDisplayName(), "Stonewall");

        add("stonewall.biomeStaff.biomeStaffDisabled", "The Biome Staff features are currently disabled");
        add("stonewall.biomeStaff.hoverTextStart", "Saved biome: ");
        add("stonewall.biomestaff.hoverTextRadius", "Current radius:");
        add("stonewall.biomeStaff.topToBottomEnabled", "Works in complete column");
        add("stonewall.biomeStaff.wrongBiome", "The Biome Staff only works in the Overworld");
        add("stonewall.biomeStaff.sameBiome", "Saved biome and current biome are the same!");
        add("stonewall.biomeStaff.noBiomeCatalystFound", "No Biome Catalyst found!");
        add("stonewall.biomeStaffCatalyst.useless", "Useless with current mod config");

        add("trim_material.stonewall.malachite", "Malachite Material");
        add("trim_material.stonewall.citrine", "Citrine Material");
    }
}
